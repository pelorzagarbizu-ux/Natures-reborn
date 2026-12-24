package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Kudú: dos sacacorchos en la cabeza. Sus movimientos están en tools/gen/movimientos.py. */
public class KuduModel extends AnimadoModel {
	private final ModelPart cuernoDer, cuernoIzq;

	public KuduModel(final ModelPart root) {
		super(root, "kudu");
		this.cuernoDer = this.head.getChild("right_horn");
		this.cuernoIzq = this.head.getChild("left_horn");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}

	/** Los cuernos salen de mayor. */
	@Override
	protected void extra(final AnimalRenderState s) {
		this.cuernoDer.visible = this.cuernoIzq.visible = !s.isBaby;
	}
}
