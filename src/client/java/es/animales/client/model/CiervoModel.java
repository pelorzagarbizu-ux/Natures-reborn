package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ciervo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ciervo: astas solo en los machos. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class CiervoModel extends AnimadoModel {
	private final ModelPart astas;

	public CiervoModel(final ModelPart root) {
		super(root, "ciervo");
		astas = p("neck", "head", "antlers");
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		astas.visible = s.variante != Ciervo.VARIANTE_HEMBRA;
	}
}
