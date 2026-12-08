package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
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
	}
}
