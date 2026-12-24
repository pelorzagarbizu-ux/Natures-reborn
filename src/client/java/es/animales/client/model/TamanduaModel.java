package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Tamandúa: chaleco negro y brazos abiertos. Sus movimientos están en tools/gen/movimientos.py. */
public class TamanduaModel extends AnimadoModel {
	private final ModelPart lengua;

	public TamanduaModel(final ModelPart root) {
		super(root, "tamandua");
		this.lengua = this.head.getChild("tongue");
		cria = 1.3F; miraArriba = 30F; miraLado = 45F;
	}

	/** La lengua solo asoma cuando come. */
	@Override
	protected void extra(final AnimalRenderState s) {
		this.lengua.visible = progreso(s.especial[0], s.ageInTicks, 60) >= 0F;
	}
}
