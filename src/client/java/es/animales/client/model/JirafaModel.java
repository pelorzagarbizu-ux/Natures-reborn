package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Jirafa;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class JirafaModel extends AnimalModel {
	private final ModelPart body, neck, neckUp, head, jaw, tongue, tail, rEar, lEar, rf, lf, rh, lh;

	public JirafaModel(final ModelPart root) {
		super(root); this.ataqueComun = 3;
		this.body = p("body");
		this.neck = p("body", "neck");
		this.neckUp = p("body", "neck", "neck_upper");
		this.head = p("body", "neck", "neck_upper", "head");
		this.jaw = p("body", "neck", "neck_upper", "head", "jaw");
		this.tongue = p("body", "neck", "neck_upper", "head", "jaw", "tongue");
		this.tail = p("body", "tail");
		this.rEar = p("body", "neck", "neck_upper", "head", "right_ear");
		this.lEar = p("body", "neck", "neck_upper", "head", "left_ear");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.4F);
		this.tongue.visible = false;

		// paso de ambladura: las dos patas de un mismo lado a la vez (como las jirafas de verdad)
		float a = Mth.cos(pos * 0.5F) * 0.5F * vel;
		this.rf.xRot += a; this.rh.xRot += a;
		this.lf.xRot -= a; this.lh.xRot -= a;
		// el cuello hace de péndulo al andar
		this.neck.xRot += Mth.sin(pos * 0.5F) * 0.1F * vel + Mth.sin(t * 0.03F) * 0.03F;
		this.neckUp.xRot += Mth.sin(pos * 0.5F + 0.6F) * 0.05F * vel;
		this.head.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD;
		this.neck.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD * 0.3F;
		this.head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;

		// cola espantamoscas y orejas que se sacuden
		this.tail.zRot = Mth.sin(t * 0.25F) * 0.35F;
		float oreja = Mth.sin(t * 0.04F) > 0.95F ? Mth.sin(t * 2.5F) * 0.4F : 0;
		this.rEar.zRot -= oreja;
		this.lEar.zRot += oreja;

		// comiendo de la copa: cuello vertical, cabeza alzada, mandíbula rumiando
		float c = progreso(s.especial[Jirafa.ESP_COMER], t, 70);
		if (c >= 0) {
			float e = entrada(c);
			this.neck.xRot -= 0.25F * e;
			this.neckUp.xRot -= 0.15F * e;
			this.head.xRot -= 0.6F * e;
			this.jaw.xRot += Mth.abs(Mth.sin(t * 0.6F)) * 0.3F * e;
			this.head.yRot += Mth.sin(t * 0.15F) * 0.2F * e;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		this.head.yRot *= 1 - e;
		this.neck.yRot *= 1 - e;
		switch (s.accion) {
			case Jirafa.BEBER -> {   // abre las patas delanteras y baja el cuello hasta el agua
				rf.zRot += 0.38F * e; lf.zRot -= 0.38F * e;
				rf.y += 1.0F * e; lf.y += 1.0F * e;
				this.body.xRot += 0.2F * e;
				this.neck.xRot += 1.9F * e;
				this.neckUp.xRot += 0.45F * e;
				this.head.xRot -= 1.2F * e;
				this.jaw.xRot += Mth.abs(Mth.sin(t * 0.4F)) * 0.15F * e;
			}
			case Jirafa.DORMIR -> {   // tumbada, con el cuello doblado hacia atrás y la cabeza sobre la grupa
				this.body.y += 14.5F * e;
				this.body.yScale *= 1.0F + Mth.sin(t * 0.07F) * 0.03F * e;
				rf.y += 15.0F * e; lf.y += 15.0F * e; rh.y += 14.0F * e; lh.y += 14.0F * e;
				rf.yScale = lf.yScale = 1.0F - 0.45F * e;
				rh.yScale = lh.yScale = 1.0F - 0.4F * e;
				rf.xRot -= 1.57F * e; lf.xRot -= 1.57F * e;
				rh.xRot += 1.5F * e; lh.xRot += 1.5F * e;
				this.neck.xRot -= 0.7F * e; this.neck.zRot += 0.15F * e;
				this.neckUp.xRot -= 1.65F * e;
				this.head.xRot -= 1.35F * e;
				this.tail.xRot += 1.1F * e;
			}
			case Jirafa.CUELLO -> {   // "necking": balancea el cuello de lado a lado, como en sus peleas
				float v = Mth.sin(t * 0.18F);
				this.neck.zRot += v * 0.55F * e;
				this.neckUp.zRot += Mth.sin(t * 0.18F - 0.7F) * 0.4F * e;
				this.neck.xRot += 0.15F * e;
				this.body.zRot += v * 0.04F * e;
				this.head.zRot += v * 0.2F * e;
			}
			case Jirafa.LENGUA -> {   // saca su larguísima lengua morada y se relame el morro
				this.tongue.visible = true;
				this.tongue.z -= 3.5F * e;
				this.tongue.xRot -= (0.5F + Mth.sin(t * 0.3F) * 0.4F) * e;
				this.tongue.yRot += Mth.sin(t * 0.17F) * 0.6F * e;
				this.jaw.xRot += 0.3F * e;
				this.head.xRot -= 0.3F * e;
			}
			default -> {}
		}
	}
}
