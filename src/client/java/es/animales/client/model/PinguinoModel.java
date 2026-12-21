package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Pinguino;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pingüino emperador: anda a pasitos balanceándose de un lado a otro, se desliza sobre la tripa y nada como un torpedo. */
public class PinguinoModel extends AnimalModel {
	private final ModelPart body, head, rw, lw, rl, ll;

	public PinguinoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("body", "head"); rw = p("body", "right_wing"); lw = p("body", "left_wing");
		rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float desliz = s.valor[1], nado = s.valor[2];
		cabezaCria(head, s, 1.45F);
		body.zRot += Mth.sin(pos * 1.0F) * 0.18F * vel;   // contoneo
		rl.xRot += Mth.cos(pos * 1.0F) * 0.6F * vel; ll.xRot -= Mth.cos(pos * 1.0F) * 0.6F * vel;
		rw.zRot += 0.15F + Mth.sin(pos * 1.0F) * 0.1F * vel; lw.zRot -= 0.15F + Mth.sin(pos * 1.0F) * 0.1F * vel;
		mirar(head, s, 30, 45);
		float tumbado = Math.max(desliz, nado);
		if (tumbado > 0) {   // panza abajo, aletas atrás
			body.xRot -= 1.57F * tumbado;
			head.xRot += 1.3F * tumbado;
			rw.zRot += 0.5F * tumbado; lw.zRot -= 0.5F * tumbado;
			rw.xRot += (0.6F + nado * Mth.sin(t * 0.8F) * 0.6F) * tumbado; lw.xRot += (0.6F + nado * Mth.sin(t * 0.8F) * 0.6F) * tumbado;
			rl.xRot += 1.4F * tumbado; ll.xRot += 1.4F * tumbado; rl.z += 3F * tumbado; ll.z += 3F * tumbado;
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
			case Pinguino.ASEARSE -> {
				head.xRot += (0.5F + 0.1F * Mth.sin(t * 1.3F)) * e;
				head.zRot += (0.6F + 0.15F * Mth.sin(t * 1.3F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 1.3F)) * e;
				rw.zRot += (0.5F + 0.08F * Mth.sin(t * 1.3F)) * e;
			}
			case Pinguino.ESTIRAR -> {
				rw.zRot += (1.2F + 0.1F * Mth.sin(t * 0.6F)) * e;
				lw.zRot += (-1.2F + -0.1F * Mth.sin(t * 0.6F)) * e;
				head.xRot += (-0.55F) * e;
				body.xRot += (-0.1F) * e;
			}
			case Pinguino.TROMPETEAR -> {
				head.xRot += (-0.9F + 0.1F * Mth.sin(t * 2F)) * e;
				body.xRot += (-0.18F) * e;
				rw.zRot += (0.5F) * e;
				lw.zRot += (-0.5F) * e;
			}
			case Pinguino.SACUDIRSE -> {
				body.zRot += (0.14F * Mth.sin(t * 2.6F)) * e;
				rw.zRot += (0.3F + 0.25F * Mth.sin(t * 2.6F)) * e;
				lw.zRot += (-0.3F + -0.25F * Mth.sin(t * 2.6F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 2.6F + 1F)) * e;
			}
			case Pinguino.REVERENCIA -> {
				head.xRot += (0.8F + 0.12F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.3F + 0.05F * Mth.sin(t * 0.8F)) * e;
				rw.zRot += (0.3F) * e;
				lw.zRot += (-0.3F) * e;
			}
			default -> {}
		}
	}
}
