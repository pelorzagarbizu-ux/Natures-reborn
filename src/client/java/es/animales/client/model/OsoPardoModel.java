package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso pardo: pesado, se alza, pesca y se sienta. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class OsoPardoModel extends AnimadoModel {
	public OsoPardoModel(final ModelPart root) {
		super(root, "oso_pardo");
		cria = 1.35F; miraArriba = 20F; miraLado = 35F;
	}
}
