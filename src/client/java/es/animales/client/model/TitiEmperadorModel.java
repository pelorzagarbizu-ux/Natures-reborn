package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tití emperador: el bigote sigue a la cabeza con un poco de retraso. Sus movimientos están en tools/gen/movimientos.py. */
public class TitiEmperadorModel extends AnimadoModel {
	private final ModelPart derecha, izquierda;

	public TitiEmperadorModel(final ModelPart root) {
		super(root, "titi_emperador");
		this.derecha = this.head.getChild("right_whisker");
		this.izquierda = this.head.getChild("left_whisker");
		cria = 1.35F; miraArriba = 30F; miraLado = 60F;
	}

	/** Las guías del bigote botan con cada paso. */
	@Override
	protected void extra(final AnimalRenderState s) {
		float b = 0.05F * Mth.sin(s.ageInTicks * 0.09F) + 0.16F * Math.min(1F, s.walkAnimationSpeed * 1.5F) * Mth.sin(s.walkAnimationPos * 1.3324F);
		this.derecha.zRot -= b;
		this.izquierda.zRot += b;
	}
}
