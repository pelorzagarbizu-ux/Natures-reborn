package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Reno;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Reno: trote alto, cabeza que se balancea con las astas, orejas, colita, y escarbar la nieve con la pezuña. */
public class RenoModel extends AnimalModel {
	private final ModelPart body, tail, neck, head, re, le, rf, lf, rh, lh;

	public RenoModel(final ModelPart root) {
		super(root); this.ataqueComun = 3;
		body = p("body"); tail = p("body", "tail"); neck = p("neck"); head = p("neck", "head");
		re = p("neck", "head", "right_ear"); le = p("neck", "head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(neck, s, 1.3F);
		neck.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD;
		head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;
		andar(pos, vel, 1.1F, 0.7F, rf, lf, rh, lh);
		neck.xRot += Mth.cos(pos * 1.4F) * 0.06F * vel;
		tail.xRot += Mth.sin(t * 0.3F) * 0.2F;
		re.zRot -= Mth.sin(t * 0.1F) * 0.15F; le.zRot += Mth.sin(t * 0.1F + 1) * 0.15F;
		float a = progreso(s.especial[0], t, 60);
		if (a >= 0) {   // escarba: cabeza abajo, pezuña delantera rascando
			float e = entrada(a);
			neck.xRot += 0.9F * e; head.xRot += 0.4F * e;
			rf.xRot += (-0.6F + Mth.sin(t * 0.9F) * 0.6F) * e;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		if (neck != null) neck.yRot *= 1 - e;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Reno.TUMBARSE -> {
				body.y += (7F) * e;
				neck.y += (6.5F) * e;
				rf.y += (7.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.xRot += (-0.3F) * e;
				head.yRot += (0.4F * Mth.sin(t * 0.035F)) * e;
				head.z += (0.2F * Mth.sin(t * 0.55F)) * e;
				re.zRot += (0.3F * Mth.sin(t * 0.15F)) * e;
			}
			case Reno.SACUDIRSE -> {
				body.zRot += (0.22F * Mth.sin(t * 1.7F)) * e;
				neck.zRot += (0.2F * Mth.sin(t * 1.7F + 0.9F)) * e;
				head.zRot += (0.4F * Mth.sin(t * 1.7F + 1.8F)) * e;
				tail.zRot += (0.8F * Mth.sin(t * 1.7F + 2.5F)) * e;
				neck.xRot += (0.3F) * e;
			}
			case Reno.RETOZAR -> {
				body.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				neck.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				rf.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				lf.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				rh.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				lh.y += (-3F + 3F * Mth.sin(t * 0.6F)) * e;
				rf.xRot += (-0.6F + 0.4F * Mth.sin(t * 0.6F)) * e;
				lf.xRot += (-0.6F + 0.4F * Mth.sin(t * 0.6F + 0.6F)) * e;
				rh.xRot += (0.5F + 0.4F * Mth.sin(t * 0.6F + 3.1F)) * e;
				lh.xRot += (0.5F + 0.4F * Mth.sin(t * 0.6F + 3.7F)) * e;
				neck.xRot += (-0.2F + 0.2F * Mth.sin(t * 0.6F)) * e;
				tail.xRot += (1.1F) * e;
			}
			case Reno.RASCARSE -> {
				rh.xRot += (-1.15F + 0.28F * Mth.sin(t * 1.3F)) * e;
				rh.x += (-1.2F) * e;
				rh.zRot += (-0.15F) * e;
				neck.yRot += (-1.1F) * e;
				neck.xRot += (0.45F) * e;
				head.zRot += (-0.35F + 0.1F * Mth.sin(t * 1.3F)) * e;
				body.zRot += (0.07F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			case Reno.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				neck.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Reno.ALZAR_CABEZA -> {
				neck.xRot += (-0.5F + 0.04F * Mth.sin(t * 0.4F)) * e;
				head.xRot += (-0.15F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
				tail.xRot += (0.3F) * e;
			}
			default -> {}
		}
	}
}
