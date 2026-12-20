package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ballena;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ballena jorobada: ondula despacio, mueve sus aletas larguísimas y salta fuera del agua. */
public class BallenaModel extends Cetaceo4Model {
	private final ModelPart jaw, rfin, lfin;

	public BallenaModel(final ModelPart root) {
		super(root);
		frec = 0.08F;
		jaw = p("body", "head", "jaw"); rfin = rf; lfin = lf;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		rf.zRot += Mth.sin(t * 0.05F) * 0.3F; lf.zRot -= Mth.sin(t * 0.05F) * 0.3F;
		float g = progreso(s.especial[2], t, 60);
		if (g >= 0) {   // coletazo: cabeza abajo, cola arriba y golpe al agua
			float e = entrada(g);
			body.xRot += 0.9F * e; tail.xRot -= (0.6F + Mth.sin(g * Mth.PI * 3) * 0.6F) * e; fin.xRot -= 0.5F * e;
		}
		float al = progreso(s.especial[0], t, 40);
		if (al < 0 && Mth.sin(t * 0.01F) > 0.95F) {   // de vez en cuando se pone de lado y saluda con la aleta
			body.zRot += 1.2F; rf.zRot -= 1.0F + Mth.sin(t * 0.15F) * 0.5F;
		}
		float c = progreso(s.especial[1], t, 100);
		if (c >= 0) { head.xRot += Mth.sin(t * 0.1F) * 0.05F * entrada(c); tail.xRot -= 0.3F * entrada(c); }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Ballena.PLANEAR -> {
				rfin.zRot += (0.35F) * e;
				lfin.zRot += (-0.35F) * e;
				body.xRot += (-0.05F) * e;
				head.xRot += (-0.05F) * e;
			}
			case Ballena.ALETA_AL_AGUA -> {
				rfin.zRot += (1F + 0.45F * Mth.sin(t * 2.5F)) * e;
				body.zRot += (0.2F) * e;
				head.yRot += (0.15F) * e;
			}
			case Ballena.GIRAR_LENTO -> {
				body.zRot += (0.55F * Mth.sin(t * 0.8F)) * e;
				rfin.zRot += (0.25F + 0.2F * Mth.sin(t * 0.8F)) * e;
				lfin.zRot += (-0.25F + -0.2F * Mth.sin(t * 0.8F)) * e;
			}
			case Ballena.ESTIRARSE -> {
				body.xRot += (-0.12F) * e;
				tail.xRot += (-0.35F) * e;
				head.xRot += (-0.15F) * e;
				rfin.zRot += (0.5F) * e;
				lfin.zRot += (-0.5F) * e;
			}
			case Ballena.CABECEO -> {
				head.xRot += (0.25F * Mth.sin(t * 1F)) * e;
				body.xRot += (0.07F * Mth.sin(t * 1F + 0.5F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 1F + 1F)) * e;
			}
			case Ballena.ABRIR_BOCA -> {
				jaw.xRot += (0.5F + 0.06F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.12F) * e;
			}
			default -> {}
		}
	}
}
