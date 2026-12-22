package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Buho;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Búho: gira la cabeza casi del todo, penachos que se mueven, aleteo amplio y silencioso, y duerme de día. */
public class BuhoModel extends AnimalModel {
	private final ModelPart body, head, rt, lt, rw, lw, tail, rl, ll;

	public BuhoModel(final ModelPart root) {
		super(root); this.cuerpoVertical = true; this.ataqueComun = 1;
		body = p("body"); head = p("head"); rt = p("head", "right_tuft"); lt = p("head", "left_tuft");
		rw = p("body", "right_wing"); lw = p("body", "left_wing"); tail = p("body", "tail"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, vuelo = s.valor[1], dormido = s.valor[2];
		cabezaCria(head, s, 1.2F);
		head.xRot += Mth.clamp(s.xRot, -30, 30) * Mth.DEG_TO_RAD;
		head.yRot += Mth.clamp(s.yRot, -80, 80) * Mth.DEG_TO_RAD;
		// de vez en cuando gira la cabeza muy hacia atrás
		float giro = Mth.sin(t * 0.03F);
		if (giro > 0.8F && dormido < 0.5F) {
			head.yRot += (giro - 0.8F) * 12F;
		}
		rt.zRot -= Mth.sin(t * 0.05F) * 0.1F; lt.zRot += Mth.sin(t * 0.05F) * 0.1F;
		rl.xRot += Mth.cos(pos * 1.2F) * 0.8F * vel; ll.xRot -= Mth.cos(pos * 1.2F) * 0.8F * vel;
		volar(s, vuelo, body, head, rw, lw, tail, rl, ll, 0.42F, 1.7F);
		if (dormido > 0) {   // hundido y esponjado
			head.y += 1.2F * dormido; head.xRot += 0.2F * dormido;
			body.xScale = 1.0F + 0.1F * dormido; body.zScale = 1.0F + 0.1F * dormido;
			rt.zRot += 0.4F * dormido; lt.zRot -= 0.4F * dormido;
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
			case Buho.GIRAR_CABEZA -> {
				head.yRot += (2.3F * Mth.sin(t * 0.1F)) * e;
				head.zRot += (0.12F * Mth.sin(t * 0.2F)) * e;
				rt.zRot += (0.15F * Mth.sin(t * 0.3F)) * e;
				lt.zRot += (-0.15F * Mth.sin(t * 0.3F)) * e;
			}
			case Buho.ASEARSE -> {
				head.xRot += (0.85F + 0.12F * Mth.sin(t * 1.3F)) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.3F)) * e;
				head.y += (1F) * e;
				rw.zRot += (0.5F + 0.12F * Mth.sin(t * 0.6F)) * e;
				body.zRot += (0.04F * Mth.sin(t * 0.3F)) * e;
			}
			case Buho.ESTIRAR_ALAS -> {
				rw.zRot += (1.3F + 0.12F * Mth.sin(t * 0.5F)) * e;
				lw.zRot += (-1.3F + -0.12F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (-0.3F) * e;
				body.xRot += (0.1F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case Buho.SACUDIRSE -> {
				body.zRot += (0.14F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 2.4F + 1F)) * e;
				rw.zRot += (0.25F + 0.2F * Mth.sin(t * 2.4F)) * e;
				lw.zRot += (-0.25F + -0.2F * Mth.sin(t * 2.4F)) * e;
				rt.zRot += (0.3F * Mth.sin(t * 2.4F)) * e;
				lt.zRot += (-0.3F * Mth.sin(t * 2.4F)) * e;
			}
			case Buho.EGAGROPILA -> {
				head.xRot += (0.7F + 0.3F * Mth.sin(t * 0.55F)) * e;
				head.y += (1F) * e;
				body.xRot += (0.1F + 0.06F * Mth.sin(t * 0.55F)) * e;
				rt.zRot += (0.3F) * e;
				lt.zRot += (-0.3F) * e;
			}
			default -> {}
		}
	}
}
