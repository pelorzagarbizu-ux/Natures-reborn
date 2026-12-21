package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.PinguinoMacaroni;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pingüino macaroni: salta a brincos, se pavonea agitando cabeza y aletas, y nada tumbado. */
public class PinguinoMacaroniModel extends AnimalModel {
	private final ModelPart body, head, rc, lc, rw, lw, rl, ll;

	public PinguinoMacaroniModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("body", "head"); rc = p("body", "head", "right_crest"); lc = p("body", "head", "left_crest");
		rw = p("body", "right_wing"); lw = p("body", "left_wing"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float nado = s.valor[2];
		cabezaCria(head, s, 1.45F);
		body.zRot += Mth.sin(pos * 1.2F) * 0.2F * vel;
		rl.xRot += Mth.cos(pos * 1.2F) * 0.7F * vel; ll.xRot -= Mth.cos(pos * 1.2F) * 0.7F * vel;
		rw.zRot += 0.25F; lw.zRot -= 0.25F;
		mirar(head, s, 30, 50);
		rc.yRot += Mth.sin(t * 0.2F) * 0.1F; lc.yRot -= Mth.sin(t * 0.2F) * 0.1F;   // plumas sueltas
		float pv = progreso(s.especial[es.animales.entity.PinguinoMacaroni.ESP_PAVONEO], t, 40);
		if (pv >= 0) {   // cabeza arriba sacudiéndose, aletas abiertas
			float k = entrada(pv);
			head.xRot -= 0.8F * k; head.zRot += Mth.sin(t * 1.8F) * 0.35F * k;
			rw.zRot += (0.8F + Mth.sin(t * 1.5F) * 0.3F) * k; lw.zRot -= (0.8F + Mth.sin(t * 1.5F) * 0.3F) * k;
		}
		if (nado > 0) {
			body.xRot -= 1.57F * nado; head.xRot += 1.3F * nado;
			rw.xRot += (0.6F + Mth.sin(t * 0.9F) * 0.6F) * nado; lw.xRot += (0.6F + Mth.sin(t * 0.9F) * 0.6F) * nado;
			rl.xRot += 1.4F * nado; ll.xRot += 1.4F * nado; rl.z += 3F * nado; ll.z += 3F * nado;
		}
		if (s.sentado) {
			body.y += 1F;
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
			case PinguinoMacaroni.ALISARSE -> {
				head.xRot += (0.7F + 0.1F * Mth.sin(t * 3F)) * e;
				head.zRot += (0.5F + 0.2F * Mth.sin(t * 1.5F)) * e;
				rw.zRot += (0.35F + 0.1F * Mth.sin(t * 3F)) * e;
			}
			case PinguinoMacaroni.SACUDIR_ALETAS -> {
				rw.zRot += (0.9F + 0.45F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.9F + -0.45F * Mth.sin(t * 6F)) * e;
				body.xRot += (-0.05F) * e;
			}
			case PinguinoMacaroni.MIRAR_AL_LADO -> {
				head.yRot += (0.8F * Mth.sin(t * 0.8F)) * e;
				head.zRot += (0.15F * Mth.sin(t * 1.6F)) * e;
			}
			case PinguinoMacaroni.RASCARSE -> {
				rl.xRot += (-1F + 0.45F * Mth.sin(t * 4F)) * e;
				body.zRot += (0.12F) * e;
				head.zRot += (0.3F + 0.1F * Mth.sin(t * 4F)) * e;
			}
			case PinguinoMacaroni.ESTIRAR_ALETAS -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.2F + -0.08F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.55F) * e;
				body.xRot += (-0.1F) * e;
			}
			case PinguinoMacaroni.AGITAR_PENACHOS -> {
				rc.yRot += (0.45F * Mth.sin(t * 5F)) * e;
				lc.yRot += (-0.45F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 2.5F)) * e;
			}
			default -> {}
		}
	}
}
