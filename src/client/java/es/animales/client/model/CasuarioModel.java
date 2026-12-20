package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Casuario;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Casuario: cuello azul erguido y patada tremenda hacia delante con la uña de daga. */
public class CasuarioModel extends Ave4Model {

	public CasuarioModel(final ModelPart root) {
		super(root);
		ritmo = 0.9F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			head.xRot -= 0.7F * c; rw.zRot -= 0.7F * c; lw.zRot += 0.7F * c;   // deshace el picotazo de la base
			rl.xRot -= 1.8F * c; body.xRot -= 0.3F * c;
		}
		float g = progreso(s.especial[2], t, 40);
		if (g >= 0) { neck.xRot += Mth.sin(t * 0.6F) * 0.3F * entrada(g); body.y += 1F * entrada(g); }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Casuario.BUSCAR_FRUTA -> {
				neck.xRot += (1F + 0.15F * Mth.sin(t * 4F)) * e;
				head.xRot += (0.3F) * e;
				body.xRot += (0.08F) * e;
			}
			case Casuario.ALERTA -> {
				neck.xRot += (-0.35F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.1F)) * e;
				body.xRot += (-0.06F) * e;
			}
			case Casuario.SACUDIR_PLUMAS -> {
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				rw.zRot += (0.3F + 0.2F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.3F + -0.2F * Mth.sin(t * 6F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Casuario.RASCARSE -> {
				rl.xRot += (-1F + 0.45F * Mth.sin(t * 4F)) * e;
				body.zRot += (0.1F) * e;
				head.zRot += (0.15F) * e;
			}
			case Casuario.ALISARSE -> {
				neck.xRot += (0.45F) * e;
				neck.yRot += (1F) * e;
				head.xRot += (0.5F + 0.15F * Mth.sin(t * 3F)) * e;
				body.zRot += (0.06F) * e;
			}
			case Casuario.MIRAR_AL_LADO -> {
				head.yRot += (1F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.1F * Mth.sin(t * 0.7F)) * e;
				neck.xRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
