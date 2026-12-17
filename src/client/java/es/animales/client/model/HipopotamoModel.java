package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Hipopotamo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class HipopotamoModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public HipopotamoModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.head = p("head");
		this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear");
		this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);

		// trote corto y pesado; la barriga se bambolea
		andar(pos, vel, 0.7F, 0.7F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.7F) * 0.05F * vel;
		this.body.yScale = 1.0F + Mth.sin(t * 0.06F) * 0.012F;
		mirar(this.head, s, 15, 30);
		// las orejas giran como molinillos (para quitarse el agua)
		float molinillo = Mth.sin(t * 0.03F) > 0.9F ? Mth.sin(t * 2.5F) * 0.6F : 0;
		this.rEar.zRot -= molinillo;
		this.lEar.zRot += molinillo;
		this.tail.zRot = Mth.sin(t * 0.6F) * 0.4F;

		// bostezo amenazador: la boca se abre casi en ángulo recto
		float b = progreso(s.especial[Hipopotamo.ESP_BOSTEZO], t, 40);
		if (b >= 0) {
			float e = entrada(b);
			this.head.xRot -= 0.55F * e;
			this.jaw.xRot += 1.25F * e;
			this.head.y -= 0.5F * e;
		}
		// mordisco
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.jaw.xRot += 0.9F * c;
			this.head.xRot -= 0.3F * c;
			this.head.z -= 1.5F * c;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		this.head.xRot *= 1 - e * 0.6F;
		this.head.yRot *= 1 - e;
		switch (s.accion) {
			case Hipopotamo.PASTAR -> {   // el morro a ras de suelo, segando la hierba de lado a lado
				this.head.y += 5.0F * e;
				this.head.xRot += 0.35F * e;
				this.head.yRot += Mth.sin(t * 0.1F) * 0.4F * e;
				this.jaw.xRot += (0.12F + Mth.sin(t * 0.8F) * 0.12F) * e;
			}
			case Hipopotamo.COLA -> {   // marca territorio haciendo girar la cola como un ventilador
				this.tail.xRot += 0.5F * e;
				this.tail.zRot += Mth.sin(t * 1.8F) * 1.4F * e;
				this.body.yRot += Mth.sin(t * 0.9F) * 0.06F * e;
				this.head.xRot += 0.1F * e;
			}
			case Hipopotamo.SIESTA -> {   // tumbado sobre la panza, con la barbilla en el suelo
				this.body.y += 5.0F * e;
				this.body.yScale *= 1.0F + Mth.sin(t * 0.07F) * 0.035F * e;
				this.head.y += 8.0F * e;
				rf.y += 4.5F * e; lf.y += 4.5F * e; rh.y += 4.5F * e; lh.y += 4.5F * e;
				rf.xRot -= 1.57F * e; lf.xRot -= 1.57F * e;
				rh.xRot += 1.57F * e; lh.xRot += 1.57F * e;
			}
			case Hipopotamo.CHAPOTEO -> {   // sacude la cabeza en el agua y hace molinillos con las orejas
				this.head.zRot += Mth.sin(t * 0.9F) * 0.3F * e;
				this.head.xRot += Mth.sin(t * 0.45F) * 0.2F * e;
				this.jaw.xRot += 0.45F * e;
				this.rEar.zRot -= Mth.sin(t * 2.5F) * 0.7F * e;
				this.lEar.zRot += Mth.sin(t * 2.5F) * 0.7F * e;
			}
			default -> {}
		}
	}
}
