package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Castor: roe, da coletazos y duerme hecho una bola. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class CastorModel extends AnimadoModel {
	public CastorModel(final ModelPart root) {
		super(root, "castor");
		miraLado = 35F;
	}
}
