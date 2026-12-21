package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Perezoso;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Perezoso: se mueve a cámara lenta, gira la cabeza despacio y cuelga boca abajo de las ramas. */
public class PerezosoModel extends AnimalModel {
	private final ModelPart body, head, rf, lf, rh, lh;

	public PerezosoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("head"); rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float colgado = s.valor[1];
		cabezaCria(head, s, 1.35F);
		// patas abiertas a los lados, avance lentísimo
		rf.zRot += 0.5F; lf.zRot -= 0.5F; rh.zRot += 0.5F; lh.zRot -= 0.5F;
		andar(pos, Math.min(1, vel * 3), 0.8F, 1.0F, rf, lf, rh, lh);
		mirar(head, s, 20, 70);
		head.yRot += Mth.sin(t * 0.02F) * 0.4F;
		if (colgado > 0.5F) {   // boca abajo con las garras enganchadas a las hojas
			this.raiz.zRot = Mth.PI;
			this.raiz.y = 39.0F;
			rf.zRot = 0; lf.zRot = 0; rh.zRot = 0; lh.zRot = 0;
			rf.xRot = Mth.sin(t * 0.03F) * 0.1F; lf.xRot = -Mth.sin(t * 0.03F) * 0.1F;
			body.zRot += Mth.sin(t * 0.04F) * 0.06F;
			head.xRot -= 0.6F;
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
			case Perezoso.MIRAR_ARRIBA -> {
				head.xRot += (-0.5F + 0.05F * Mth.sin(t * 1.5F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Perezoso.ESTIRAR_BRAZO -> {
				rf.xRot += (-1.1F + 0.1F * Mth.sin(t * 1.5F)) * e;
				body.zRot += (0.1F) * e;
				head.zRot += (-0.15F) * e;
				head.yRot += (0.4F) * e;
			}
			case Perezoso.RASCARSE -> {
				lf.xRot += (-1.8F + 0.35F * Mth.sin(t * 2F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.04F * Mth.sin(t * 2F)) * e;
			}
			case Perezoso.BOSTEZAR -> {
				head.xRot += (-0.7F + 0.1F * Mth.sin(t * 1F)) * e;
				body.xRot += (-0.05F) * e;
			}
			case Perezoso.OLFATEAR -> {
				head.xRot += (0.1F + 0.1F * Mth.sin(t * 2F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.7F)) * e;
			}
			case Perezoso.SACUDIR_CABEZA -> {
				head.zRot += (0.25F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.2F * Mth.sin(t * 4F + 1F)) * e;
			}
			default -> {}
		}
	}
}
