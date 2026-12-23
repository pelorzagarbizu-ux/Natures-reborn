package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Equidna: busca hormigas con el pico y se hunde en la tierra si se asusta. Sus movimientos están en tools/gen/movimientos.py. */
public class EquidnaModel extends AnimadoModel {
	private final ModelPart tongue;

	public EquidnaModel(final ModelPart root) {
		super(root, "equidna");
		tongue = p("head", "tongue");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		tongue.visible = progreso(s.especial[1], s.ageInTicks, 50) >= 0F;
	}
}
