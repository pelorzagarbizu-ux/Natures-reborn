package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Flamenco;
import es.animales.entity.Flamenco;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class FlamencoModel extends AnimalModel {
	private final ModelPart body, neck, neckUp, head, rWing, lWing, rLeg, lLeg;

	public FlamencoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.neck = p("body", "neck");
		this.neckUp = p("body", "neck", "neck_upper");
		this.head = p("body", "neck", "neck_upper", "head");
		this.rWing = p("body", "right_wing");
		this.lWing = p("body", "left_wing");
		this.rLeg = p("right_leg");
		this.lLeg = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float unaPata = s.valor[1];
		cabezaCria(this.head, s, 1.3F);

		// zancadas largas y pausadas; el cuello acompaña el paso como una paloma
		this.rLeg.xRot += Mth.cos(pos * 0.6F) * 0.7F * vel;
		this.lLeg.xRot -= Mth.cos(pos * 0.6F) * 0.7F * vel;
		this.neck.xRot += Mth.sin(pos * 1.2F) * 0.12F * vel;
		this.head.yRot += Mth.clamp(s.yRot, -50, 50) * Mth.DEG_TO_RAD;
		this.neck.xRot += Mth.sin(t * 0.05F) * 0.04F;

		// descansando sobre una pata: la otra recogida y el cuello encogido
		if (unaPata > 0) {
			// la pata se dobla hacia atrás y queda recogida bajo el plumaje
			this.lLeg.yScale = 1.0F - 0.6F * unaPata;
			this.lLeg.xRot += 0.9F * unaPata;
			this.lLeg.y -= 1.0F * unaPata;
			this.neck.xRot -= 0.35F * unaPata;
			this.neckUp.xRot += 0.4F * unaPata;
			this.body.y += 0.5F * unaPata;
		}

		// las alas se recolocan de vez en cuando
		float sacude = Mth.sin(t * 0.04F) > 0.97F ? Mth.abs(Mth.sin(t * 1.5F)) * 0.6F : 0;
		this.rWing.zRot += sacude;
		this.lWing.zRot -= sacude;

		// filtrar: la cabeza bajo el agua, boca abajo, removiendo a los lados
		float f = progreso(s.especial[Flamenco.ESP_FILTRAR], t, 60);
		if (f >= 0) {
			float e = entrada(f);
			this.neck.xRot += 1.4F * e;
			this.neckUp.xRot += 0.9F * e;
			this.head.xRot += 0.9F * e;
			this.head.yRot += Mth.sin(t * 0.5F) * 0.4F * e;
			this.body.xRot += 0.15F * e;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Flamenco.ASEARSE -> {
				neck.xRot += (0.8F + 0.08F * Mth.sin(t * 0.8F)) * e;
				neckUp.xRot += (0.7F + 0.1F * Mth.sin(t * 0.8F)) * e;
				head.xRot += (0.9F + 0.15F * Mth.sin(t * 1.3F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 1.3F)) * e;
			}
			case Flamenco.ESTIRAR -> {
				lLeg.xRot += (0.9F) * e;
				lWing.zRot += (-1.1F + -0.08F * Mth.sin(t * 0.5F)) * e;
				neck.xRot += (-0.35F) * e;
				head.xRot += (-0.2F) * e;
				body.xRot += (0.1F) * e;
			}
			case Flamenco.SACUDIRSE -> {
				body.zRot += (0.1F * Mth.sin(t * 2.6F)) * e;
				rWing.zRot += (0.2F + 0.2F * Mth.sin(t * 2.6F)) * e;
				lWing.zRot += (-0.2F + -0.2F * Mth.sin(t * 2.6F)) * e;
				neck.zRot += (0.15F * Mth.sin(t * 2.6F + 1F)) * e;
			}
			case Flamenco.CABECEAR -> {
				neck.xRot += (-0.4F) * e;
				neckUp.xRot += (-0.3F) * e;
				head.yRot += (0.9F * Mth.sin(t * 2F)) * e;
				neck.yRot += (0.3F * Mth.sin(t * 2F + 1F)) * e;
			}
			case Flamenco.GRAZNAR -> {
				neck.xRot += (-0.5F + 0.06F * Mth.sin(t * 2.4F)) * e;
				neckUp.xRot += (-0.4F + 0.1F * Mth.sin(t * 2.4F)) * e;
				head.xRot += (-0.5F + 0.25F * Mth.sin(t * 2.4F)) * e;
				body.xRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
