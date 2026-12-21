package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Morsa;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Morsa: avanza a empujones apoyada en las aletas, duerme tumbada de lado y nada ondulando la parte trasera. */
public class MorsaModel extends AnimalModel {
	private final ModelPart body, rear, back, rhf, lhf, head, rf, lf, rTusk, lTusk;

	public MorsaModel(final ModelPart root) {
		super(root);
		body = p("body"); rear = p("body", "rear"); rhf = p("body", "rear", "right_hind_flipper"); lhf = p("body", "rear", "left_hind_flipper");
		head = p("head"); rf = p("right_front_leg"); lf = p("left_front_leg");
		back = rear; rTusk = p("head", "right_tusk"); lTusk = p("head", "left_tusk");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float nado = s.valor[2];
		cabezaCria(head, s, 1.3F);
		float emp = Mth.sin(pos * 0.6F) * vel;
		rf.xRot += emp * 0.6F; lf.xRot += emp * 0.6F;
		body.y += Mth.abs(emp) * 1.2F; head.y += Mth.abs(emp) * 1.2F;
		rear.xRot += Mth.sin(pos * 0.6F + 1) * 0.15F * vel;
		mirar(head, s, 20, 35);
		if (nado > 0) {
			rear.xRot += Mth.sin(t * 0.3F) * 0.3F * nado;
			rhf.xRot += Mth.sin(t * 0.3F) * 0.5F * nado; lhf.xRot += Mth.sin(t * 0.3F) * 0.5F * nado;
			rf.xRot += 1.0F * nado; lf.xRot += 1.0F * nado;
		}
		float si = progreso(s.especial[es.animales.entity.Morsa.ESP_SIESTA], t, 600);
		if (si >= 0) {   // de lado, respirando hondo
			float k = Mth.clamp(Math.min(si, 1 - si) * 30F, 0F, 1F);
			body.zRot += 1.2F * k; head.zRot += 1.0F * k; head.y += 3F * k; body.y += 3F * k;
			rf.zRot -= 1.0F * k; lf.zRot += 0.4F * k;
			body.yScale = 1F + Mth.sin(t * 0.08F) * 0.03F * k;
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {   // colmillazo hacia abajo
			float c = campana(a);
			head.xRot += 0.8F * c; head.y -= 1F * c;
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
			case Morsa.BRAMAR -> {
				body.xRot += (-0.2F) * e;
				head.xRot += (-0.45F + 0.15F * Mth.sin(t * 2.2F)) * e;
				rf.xRot += (-0.3F) * e;
				lf.xRot += (-0.3F) * e;
			}
			case Morsa.RASCARSE -> {
				back.zRot += (0.35F) * e;
				rhf.zRot += (0.3F * Mth.sin(t * 2F)) * e;
				rhf.xRot += (-0.2F) * e;
				head.zRot += (0.1F) * e;
			}
			case Morsa.SACUDIR_CABEZA -> {
				head.yRot += (0.4F * Mth.sin(t * 2.5F)) * e;
				head.zRot += (0.12F * Mth.sin(t * 2.5F + 1F)) * e;
				rTusk.xRot += (0.1F * Mth.sin(t * 2.5F)) * e;
				lTusk.xRot += (0.1F * Mth.sin(t * 2.5F)) * e;
			}
			case Morsa.LIMPIARSE -> {
				rf.xRot += (-1.5F + 0.3F * Mth.sin(t * 2F)) * e;
				head.xRot += (0.2F) * e;
				head.zRot += (-0.15F) * e;
				body.xRot += (-0.1F) * e;
			}
			case Morsa.BOSTEZAR -> {
				head.xRot += (-0.5F + 0.05F * Mth.sin(t * 1.5F)) * e;
				body.xRot += (-0.12F) * e;
				rTusk.xRot += (-0.2F) * e;
				lTusk.xRot += (-0.2F) * e;
			}
			case Morsa.ABANICAR -> {
				rf.zRot += (0.45F * Mth.sin(t * 1.2F)) * e;
				lf.zRot += (-0.45F * Mth.sin(t * 1.2F)) * e;
				rhf.yRot += (0.3F * Mth.sin(t * 1.2F)) * e;
				lhf.yRot += (-0.3F * Mth.sin(t * 1.2F)) * e;
			}
			default -> {}
		}
	}
}
