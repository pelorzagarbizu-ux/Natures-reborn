package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Nutria marina: la piedra y la almeja solo se ven mientras come. Sus movimientos están en tools/gen/movimientos.py. */
public class NutriaMarinaModel extends AnimadoModel {
	private final ModelPart piedra, almeja;

	public NutriaMarinaModel(final ModelPart root) {
		super(root, "nutria_marina");
		this.piedra = this.body.getChild("stone");
		this.almeja = this.body.getChild("clam");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		boolean come = s.accionViva && s.accion == es.animales.entity.NutriaMarina.ABRIR_ALMEJA;
		this.piedra.visible = come;
		this.almeja.visible = come && s.edadAccion < 127F;
	}
}
