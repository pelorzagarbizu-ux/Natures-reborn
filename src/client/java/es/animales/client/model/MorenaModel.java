package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Morena: una cadena que ondula entera. Sus movimientos están en tools/gen/movimientos.py. */
public class MorenaModel extends AnimadoModel {
	public MorenaModel(final ModelPart root) {
		super(root, "morena");
		cria = 1.2F; miraArriba = 15F; miraLado = 25F;
	}

	/** Apunta hacia donde nada. */
	@Override
	protected void extra(final AnimalRenderState s) {
		if (s.nadando && s.valor[1] < 0.1F) {
			girar(Mth.clamp(s.xRot, -45F, 45F) * Mth.DEG_TO_RAD * 1F, s.ladeo * 0.6F, this.body.getInitialPose().y(), this.body.getInitialPose().z());
		}
	}
}
