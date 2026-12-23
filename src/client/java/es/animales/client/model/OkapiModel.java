package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Okapi;
import net.minecraft.client.model.geom.ModelPart;

/** Okapi: ramonea y se limpia con su lengua larguísima. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class OkapiModel extends AnimadoModel {
	private final ModelPart tongue;

	public OkapiModel(final ModelPart root) {
		super(root, "okapi");
		tongue = p("neck", "head", "tongue");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float l = progreso(s.especial[1], s.ageInTicks, 50);
		tongue.visible = s.accion == Okapi.RAMONEAR || s.accion == Okapi.ACICALAR || l >= 0F;
	}
}
