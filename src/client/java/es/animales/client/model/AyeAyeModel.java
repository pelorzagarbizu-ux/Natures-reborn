package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Aye-aye: orejas de murciélago y un dedo de alambre. Sus movimientos están en tools/gen/movimientos.py. */
public class AyeAyeModel extends AnimadoModel {
	public AyeAyeModel(final ModelPart root) {
		super(root, "aye_aye");
		cria = 1.35F; miraArriba = 30F; miraLado = 60F;
	}
}
