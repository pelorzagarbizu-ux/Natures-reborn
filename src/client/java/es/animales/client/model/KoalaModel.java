package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Koala;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class KoalaModel extends AnimalModel {
	private final ModelPart body, head, rEar, lEar, re, le, rf, lf, rh, lh;

	public KoalaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.head = p("head");
		this.rEar = p("head", "right_ear");
		this.lEar = p("head", "left_ear");
		this.re = this.rEar; this.le = this.lEar;
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float duerme = s.valor[1], abrazado = s.valor[2];
		cabezaCria(this.head, s, 1.3F);

		// pasitos torpes y lentos, balanceándose
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.7F) * 0.06F * vel;
		mirar(this.head, s, 20, 35);
		float oreja = Mth.sin(t * 0.03F) > 0.98F ? Mth.sin(t * 2F) * 0.25F : 0;
		this.rEar.zRot -= oreja;
		this.lEar.zRot += oreja;

		// abrazado al tronco: de pie, pegado de frente, con brazos y piernas rodeándolo
		if (abrazado > 0) {
			float e = abrazado;
			for (ModelPart m : new ModelPart[] { body, head, rf, lf, rh, lh }) {
				m.xRot -= 1.45F * e;
			}
			this.body.y -= 3.0F * e; this.body.z -= 1.0F * e;
			this.head.y -= 6.0F * e; this.head.z += 2.5F * e;
			this.rf.y -= 6.5F * e; this.lf.y -= 6.5F * e;
			this.rf.z -= 4.5F * e; this.lf.z -= 4.5F * e;
			this.rf.zRot += 0.5F * e; this.lf.zRot -= 0.5F * e;
			this.rh.y -= 1.0F * e; this.lh.y -= 1.0F * e;
			this.rh.z -= 4.0F * e; this.lh.z -= 4.0F * e;
			this.rh.zRot += 0.4F * e; this.lh.zRot -= 0.4F * e;
		}

		// durmiendo: cabeza caída, respiración lenta y profunda
		if (duerme > 0) {
			this.head.xRot += 0.55F * duerme;
			this.head.y += 1.5F * duerme * (1 - abrazado);
			this.body.yScale = 1.0F + Mth.sin(t * 0.05F) * 0.03F * duerme;
			this.rEar.zRot += 0.25F * duerme;
			this.lEar.zRot -= 0.25F * duerme;
			if (abrazado < 0.5F) {
				// tumbado en el suelo hecho un ovillo
				this.body.y += 2.5F * duerme;
				this.head.y += 2.0F * duerme;
				for (ModelPart m : new ModelPart[] { rf, lf, rh, lh }) {
					m.y += 1.5F * duerme;
				}
				this.rf.xRot -= 1.3F * duerme; this.lf.xRot -= 1.3F * duerme;
				this.rh.xRot += 1.3F * duerme; this.lh.xRot += 1.3F * duerme;
			}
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
			case Koala.MASTICAR -> {
				head.xRot += (0.15F + 0.07F * Mth.sin(t * 6F)) * e;
				head.yRot += (0.1F * Mth.sin(t * 3F)) * e;
			}
			case Koala.OLFATEAR -> {
				head.xRot += (-0.2F + 0.1F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.8F)) * e;
			}
			case Koala.RASCARSE -> {
				body.zRot += (0.1F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Koala.MOVER_OREJAS -> {
				re.zRot += (0.3F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.3F * Mth.sin(t * 4F + 1.5F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Koala.BOSTEZAR -> {
				head.xRot += (-0.6F + 0.08F * Mth.sin(t * 1.2F)) * e;
				body.xRot += (-0.05F) * e;
			}
			case Koala.ESTIRARSE -> {
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				head.xRot += (0.25F) * e;
				body.xRot += (0.1F) * e;
				rh.xRot += (0.2F) * e;
				lh.xRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
