package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Koala: se abraza a los troncos y duerme casi todo el día. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class KoalaModel extends AnimadoModel {
	public KoalaModel(final ModelPart root) {
		super(root, "koala");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float d = s.valor[1] * s.valor[2];   // dormido y abrazado: la cabeza se le cae contra el tronco
		head.xRot += 0.55F * d;
		head.zRot += 0.15F * d;
	}
}
