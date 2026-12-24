package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Hormiga cortahojas: la hoja solo se ve cuando la lleva. Sus movimientos están en tools/gen/movimientos.py. */
public class HormigaCortahojasModel extends ArtropodoModel {
	private final ModelPart hoja;

	public HormigaCortahojasModel(final ModelPart root) {
		super(root, "hormiga_cortahojas");
		this.hoja = this.body.getChild("head").getChild("leaf");
		cria = 1.2F; miraArriba = 10F; miraLado = 20F;
		zancada = 3.5F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		this.hoja.visible = s.valor[2] > 0.3F;
	}
}
