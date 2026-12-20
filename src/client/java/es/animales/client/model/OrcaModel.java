package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Orca;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Orca: nada potente y asoma la cabeza para espiar (spy-hop). */
public class OrcaModel extends Cetaceo4Model {
	private final ModelPart boca, jaw, rfin, lfin;

	public OrcaModel(final ModelPart root) {
		super(root);
		boca = p("body", "head", "jaw"); jaw = boca; rfin = rf; lfin = lf;

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = progreso(s.especial[1], t, 60);
		if (e >= 0) { body.xRot -= 1.3F * entrada(e); boca.xRot += 0.2F * entrada(e); }   // asoma la cabeza a espiar
		float c = progreso(s.especial[2], t, 30);
		if (c >= 0) {   // coletazo en la superficie
			float k = campana(c);
			body.xRot += 0.4F * k; tail.xRot -= 1.0F * k * Mth.cos(c * Mth.PI * 2); fin.xRot -= 0.8F * k;
		}
		float caza = s.valor[1];
		if (caza > 0) {   // persiguiendo: nada más rápido y abre la boca
			tail.xRot += Mth.sin(t * 0.4F) * 0.2F * caza; boca.xRot += (0.15F + Math.max(0, Mth.sin(t * 0.3F)) * 0.25F) * caza;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) { boca.xRot += 0.7F * campana(a); }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Orca.PLANEAR -> {
				rfin.zRot += (0.3F) * e;
				lfin.zRot += (-0.3F) * e;
				body.xRot += (-0.06F) * e;
				head.xRot += (-0.05F) * e;
			}
			case Orca.BARRIDO -> {
				head.yRot += (0.45F * Mth.sin(t * 1.2F)) * e;
				tail.yRot += (0.2F * Mth.sin(t * 1.2F + 1F)) * e;
				body.yRot += (0.07F * Mth.sin(t * 1.2F + 0.5F)) * e;
			}
			case Orca.ECOLOCALIZAR -> {
				jaw.xRot += (0.15F + 0.08F * Mth.sin(t * 8F)) * e;
				head.xRot += (0.05F * Mth.sin(t * 8F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 1F)) * e;
			}
			case Orca.GOLPEAR_AGUA -> {
				rfin.zRot += (0.9F + 0.5F * Mth.sin(t * 3F)) * e;
				body.zRot += (0.15F) * e;
				head.yRot += (0.2F) * e;
			}
			case Orca.BALANCEO -> {
				body.zRot += (0.5F * Mth.sin(t * 1F)) * e;
				rfin.zRot += (0.2F + 0.2F * Mth.sin(t * 1F)) * e;
				lfin.zRot += (-0.2F + -0.2F * Mth.sin(t * 1F)) * e;
			}
			case Orca.ESTIRARSE -> {
				body.xRot += (-0.15F) * e;
				tail.xRot += (-0.5F) * e;
				head.xRot += (-0.2F) * e;
				jaw.xRot += (0.25F) * e;
			}
			default -> {}
		}
	}
}
