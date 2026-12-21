package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Tucan;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tucán: brincos en el suelo, cabeceos con el gran pico, aleteo rápido al volar y posado tranquilo en el hombro. */
public class TucanModel extends AnimalModel {
	private final ModelPart body, tail, rw, lw, head, beak, rl, ll;

	public TucanModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); rw = p("body", "right_wing"); lw = p("body", "left_wing");
		head = p("head"); beak = p("head", "beak"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float vuelo = s.valor[1];
		cabezaCria(head, s, 1.3F);
		mirar(head, s, 30, 70);
		head.xRot += Mth.sin(t * 0.1F) > 0.9F ? 0.25F : 0;   // cabeceo
		rl.xRot += Mth.cos(pos * 1.2F) * 0.8F * vel; ll.xRot -= Mth.cos(pos * 1.2F) * 0.8F * vel;
		tail.xRot += Mth.sin(t * 0.12F) * 0.08F;
		volar(s, vuelo, body, head, rw, lw, tail, rl, ll, 0.75F, 1.5F);
		if (s.subido || s.sentado) {   // posado: patas recogidas
			rl.y += 1.5F; ll.y += 1.5F; body.y += 1.0F; head.y += 1.0F;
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
			case Tucan.PICOTEAR -> {
				head.xRot += (0.6F + 0.3F * Mth.sin(t * 1.1F)) * e;
				body.xRot += (0.18F + 0.05F * Mth.sin(t * 1.1F)) * e;
				tail.xRot += (-0.2F) * e;
			}
			case Tucan.ACICALARSE -> {
				head.yRot += (1.9F + 0.1F * Mth.sin(t * 0.8F)) * e;
				head.zRot += (0.7F + 0.2F * Mth.sin(t * 1.6F)) * e;
				head.xRot += (0.3F) * e;
				rw.zRot += (0.35F) * e;
			}
			case Tucan.LANZAR_FRUTA -> {
				head.xRot += (-0.3F + 0.7F * Mth.sin(t * 2.2F)) * e;
				body.xRot += (0.1F * Mth.sin(t * 2.2F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 2.2F)) * e;
			}
			case Tucan.ESTIRAR_ALA -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 0.6F)) * e;
				rw.xRot += (-0.15F) * e;
				rl.xRot += (-0.4F) * e;
				body.zRot += (0.1F) * e;
				head.zRot += (-0.15F) * e;
			}
			case Tucan.DORMITAR -> {
				head.yRot += (2.9F + 0.02F * Mth.sin(t * 0.4F)) * e;
				head.xRot += (0.3F) * e;
				head.y += (1F) * e;
				body.y += (1F) * e;
				tail.xRot += (0.3F) * e;
				rw.zRot += (0.1F) * e;
				lw.zRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
