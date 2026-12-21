package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Capibara;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Capibara: paso tranquilo, orejitas que se agitan, sentada como una estatua y nadando con la cabeza fuera. */
public class CapibaraModel extends AnimalModel {
	private final ModelPart body, head, re, le, rf, lf, rh, lh;

	public CapibaraModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("head"); re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 0.8F, 0.8F, rf, lf, rh, lh);
		mirar(head, s, 15, 30);
		float sacude = Mth.sin(t * 0.07F) > 0.95F ? Mth.sin(t * 3F) * 0.4F : 0;   // sacudida de orejas
		re.zRot += sacude; le.zRot -= sacude;
		head.y += Mth.sin(t * 0.04F) * 0.2F;
		if (s.sentado) {
			body.xRot -= 0.35F; body.y += 2.5F; head.y += 0.5F;
			rh.xRot -= 1.4F; lh.xRot -= 1.4F; rh.y += 3F; lh.y += 3F; rh.z -= 2F; lh.z -= 2F;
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
			case Capibara.OLFATEAR -> {
				head.xRot += (0.3F + 0.12F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case Capibara.PASTAR -> {
				head.xRot += (0.6F + 0.08F * Mth.sin(t * 5F)) * e;
				head.y += (2F) * e;
				re.zRot += (0.15F * Mth.sin(t * 5F)) * e;
				le.zRot += (-0.15F * Mth.sin(t * 5F)) * e;
			}
			case Capibara.MOVER_OREJAS -> {
				re.zRot += (0.5F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.5F * Mth.sin(t * 4F + 1.5F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Capibara.RASCARSE -> {
				body.zRot += (0.1F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Capibara.SACUDIRSE -> {
				body.zRot += (0.1F * Mth.sin(t * 7F)) * e;
				head.zRot += (-0.14F * Mth.sin(t * 7F)) * e;
			}
			case Capibara.ESTIRARSE -> {
				rf.xRot += (-0.6F) * e;
				lf.xRot += (-0.6F) * e;
				head.xRot += (0.25F) * e;
				body.xRot += (0.02F * Mth.sin(t * 1F)) * e;
				rh.xRot += (0.2F) * e;
				lh.xRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
