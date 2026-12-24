package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Estrella de mar: el brazo perdido va creciendo. Sus movimientos están en tools/gen/movimientos.py. */
public class EstrellaMarModel extends AnimadoModel {
	private final ModelPart[] brazos = new ModelPart[5];

	public EstrellaMarModel(final ModelPart root) {
		super(root, "estrella_mar");
		for (int i = 0; i < 5; i++) {
			this.brazos[i] = this.body.getChild("ray" + i);
		}
		cria = 1F; miraArriba = 0F; miraLado = 0F;
	}

	/** Se arrastra con una ola por los brazos; el que perdió sale de un muñón y va creciendo. */
	@Override
	protected void extra(final AnimalRenderState s) {
		float k = s.nadando ? 0F : Paso.suave(s.walkAnimationSpeed / 0.15F);
		for (int i = 0; i < 5; i++) {
			this.brazos[i].yRot += Mth.sin(s.walkAnimationPos * 1.6F + i * 1.26F) * 0.12F * k;
			this.brazos[i].xRot -= Math.max(0F, Mth.cos(s.walkAnimationPos * 1.6F + i * 1.26F)) * 0.14F * k;
			float talla = s.brazo == i + 1 ? 1F - 0.86F * Mth.clamp(s.valor[1], 0F, 1F) : 1F;
			this.brazos[i].xScale = this.brazos[i].yScale = this.brazos[i].zScale = talla;
		}
	}
}
