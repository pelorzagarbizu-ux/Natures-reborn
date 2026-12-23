package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Murciélagos: colgados del techo se dan la vuelta y se envuelven en las alas. */
public abstract class MurcielagoModel extends AnimadoModel {
	/** Mitad de la altura de su caja, contando desde el suelo del modelo (para girar en el sitio). */
	private static final float CENTRO = 20F;

	protected MurcielagoModel(final ModelPart root, final String id) {
		super(root, id);
		aletazo = 5.5F;
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		if (s.valor[2] > 0.01F) {
			girar(0F, Mth.PI * Paso.suave(s.valor[2]), CENTRO, 0F);
		}
	}
}
