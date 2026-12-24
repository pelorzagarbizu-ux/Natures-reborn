package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cálao: la fruta solo se ve mientras la lanza. Sus movimientos están en tools/gen/movimientos.py. */
public class CalaoModel extends AnimadoModel {
	private final ModelPart fruta;

	public CalaoModel(final ModelPart root) {
		super(root, "calao");
		this.fruta = this.head.getChild("fruit");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 12F; planea = 0.4F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		this.fruta.visible = s.accionViva && s.accion == es.animales.entity.Calao.LANZAR_FRUTA && s.edadAccion < 27F;
	}
}
