package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Avestruz;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Avestruz: zancadas largas, cuello que oscila hacia delante y atrás, alas abiertas al correr, y picotear el suelo. */
public class AvestruzModel extends AnimalModel {
	private final ModelPart body, neck, head, rw, lw, tail, rl, ll;

	public AvestruzModel(final ModelPart root) {
		super(root);
		body = p("body"); neck = p("neck"); head = p("neck", "head"); rw = p("body", "right_wing"); lw = p("body", "left_wing");
		tail = p("body", "tail"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, carrera = s.valor[1], montada = s.valor[2];
		cabezaCria(neck, s, 1.3F);
		neck.yRot += Mth.clamp(s.yRot, -45, 45) * Mth.DEG_TO_RAD;
		head.xRot += Mth.clamp(s.xRot, -25, 25) * Mth.DEG_TO_RAD;
		float paso = Mth.cos(pos * 0.7F) * 1.1F * vel;
		rl.xRot += paso; ll.xRot -= paso;
		neck.xRot += Mth.sin(pos * 1.4F) * 0.12F * vel;
		body.y += Math.abs(Mth.sin(pos * 0.7F)) * -1.0F * vel;
		tail.xRot += Mth.sin(t * 0.15F) * 0.08F;
		if (carrera > 0) {   // corriendo: cuello hacia delante, alas abiertas para equilibrarse
			neck.xRot += 0.5F * carrera; head.xRot -= 0.4F * carrera;
			rw.zRot += 0.7F * carrera; lw.zRot -= 0.7F * carrera;
		}
		if (montada > 0) {
			neck.xRot += 0.2F * montada;
		}
		float g = progreso(s.ataque, t, 10);
		if (g >= 0) {   // patada hacia delante
			float c = campana(g);
			rl.xRot -= 1.6F * c; body.xRot -= 0.2F * c;
		}
		if (s.sentado) {   // echada en el suelo
			body.y += 7F; neck.y += 7F; rl.y += 7F; ll.y += 7F; rl.xRot += 1.5F; ll.xRot += 1.5F;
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
			case Avestruz.PICOTEAR -> {
				neck.xRot += (2.3F + 0.12F * Mth.sin(t * 0.9F)) * e;
				head.xRot += (0.4F + 0.2F * Mth.sin(t * 0.9F + 0.5F)) * e;
				body.xRot += (0.06F) * e;
			}
			case Avestruz.ALETEAR -> {
				rw.zRot += (0.9F + 0.5F * Mth.sin(t * 1.6F)) * e;
				lw.zRot += (-0.9F + -0.5F * Mth.sin(t * 1.6F)) * e;
				body.xRot += (0.04F * Mth.sin(t * 1.6F)) * e;
				neck.xRot += (-0.1F) * e;
			}
			case Avestruz.CORTEJO -> {
				rw.zRot += (1.2F + 0.1F * Mth.sin(t * 0.8F)) * e;
				lw.zRot += (-1.2F + -0.1F * Mth.sin(t * 0.8F)) * e;
				neck.yRot += (0.7F * Mth.sin(t * 0.9F)) * e;
				neck.xRot += (-0.25F) * e;
				tail.xRot += (0.3F) * e;
			}
			case Avestruz.ESTIRAR -> {
				neck.xRot += (-0.5F + 0.05F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (-0.3F) * e;
				ll.xRot += (0.7F) * e;
				lw.zRot += (-0.9F) * e;
				body.xRot += (0.1F) * e;
			}
			case Avestruz.SACUDIRSE -> {
				body.zRot += (0.1F * Mth.sin(t * 2.6F)) * e;
				rw.zRot += (0.3F + 0.2F * Mth.sin(t * 2.6F)) * e;
				lw.zRot += (-0.3F + -0.2F * Mth.sin(t * 2.6F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 2.6F)) * e;
				neck.zRot += (0.12F * Mth.sin(t * 2.6F + 1F)) * e;
			}
			default -> {}
		}
	}
}
