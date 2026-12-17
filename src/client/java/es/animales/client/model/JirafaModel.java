package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Jirafa;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class JirafaModel extends AnimalModel {
	private final ModelPart body, neck, neckUp, head, jaw, tail, rEar, lEar, rf, lf, rh, lh;

	public JirafaModel(final ModelPart root) {
		super(root); this.ataqueComun = 3;
		this.body = p("body");
		this.neck = p("body", "neck");
		this.neckUp = p("body", "neck", "neck_upper");
		this.head = p("body", "neck", "neck_upper", "head");
		this.jaw = p("body", "neck", "neck_upper", "head", "jaw");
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
	}
}
