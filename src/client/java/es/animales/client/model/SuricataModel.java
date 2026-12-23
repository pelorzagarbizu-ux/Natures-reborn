package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Suricata: centinela tiesa como un palo, cavadora y muy de tomar el sol. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class SuricataModel extends AnimadoModel {
	public SuricataModel(final ModelPart root) {
		super(root, "suricata");
		cria = 1.4F; miraArriba = 30F; miraLado = 50F;
	}
}
