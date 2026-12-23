package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Pangolín: anda con cuidado y se hace una bola acorazada. Sus movimientos están en tools/gen/movimientos.py. */
public class PangolinModel extends AnimadoModel {
	public PangolinModel(final ModelPart root) {
		super(root, "pangolin");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}
