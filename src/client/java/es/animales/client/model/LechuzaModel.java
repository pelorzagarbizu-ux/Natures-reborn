package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Lechuza: cara de corazón y alas que no suenan. Sus movimientos están en tools/gen/movimientos.py. */
public class LechuzaModel extends AnimadoModel {
	public LechuzaModel(final ModelPart root) {
		super(root, "lechuza");
		cria = 1.25F; miraArriba = 25F; miraLado = 75F;
		aletazo = 14F; planea = 0.5F;
	}
}
