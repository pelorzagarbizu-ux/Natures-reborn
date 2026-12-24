package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Dragón volador: en el tronco se pone vertical. Sus movimientos están en tools/gen/movimientos.py. */
public class DragonVoladorModel extends ReptilModel {
	public DragonVoladorModel(final ModelPart root) {
		super(root, "dragon_volador");
		cria = 1.3F; miraArriba = 20F; miraLado = 40F;
	}

	/** Subiendo, morro arriba; bajando, morro abajo. */
	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float g = Paso.suave(s.valor[3]) - Paso.suave(s.valor[2]);
		if (Math.abs(g) > 0.01F) {
			girar(g * Mth.HALF_PI, 0F, this.body.getInitialPose().y(), this.body.getInitialPose().z());
		}
	}
}
