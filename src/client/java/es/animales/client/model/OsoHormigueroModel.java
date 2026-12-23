package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Oso hormiguero: lame hormigueros y, si lo molestan, se pone de pie con los brazos abiertos. Sus movimientos están en tools/gen/movimientos.py. */
public class OsoHormigueroModel extends AnimadoModel {
	private final ModelPart tongue;

	public OsoHormigueroModel(final ModelPart root) {
		super(root, "oso_hormiguero");
		tongue = p("head", "tongue");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		tongue.visible = progreso(s.especial[0], s.ageInTicks, 60) >= 0F;
	}
}
