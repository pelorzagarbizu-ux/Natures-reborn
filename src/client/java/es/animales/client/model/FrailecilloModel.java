package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Frailecillo: guarda varios peces a la vez en el pico y anda bamboleándose. */
public class FrailecilloModel extends Ave4Model {
	private final ModelPart peces;

	public FrailecilloModel(final ModelPart root) {
		super(root);
		peces = p("head", "beak", "fish"); ritmo = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		peces.visible = s.valor[2] > 0;
		body.zRot += Mth.cos(s.walkAnimationPos * 1.6F) * 0.12F * s.walkAnimationSpeed;
	}
}
