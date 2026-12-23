package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cangrejo: parado mira de frente, pero anda de lado, tirando con unas patas y empujando con las otras. Sus movimientos están en tools/gen/movimientos.py. */
public class CangrejoModel extends ArtropodoModel {
	public CangrejoModel(final ModelPart root) {
		super(root, "cangrejo");
		zancada = 5.5F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = this.peso(s);
		if (k <= 0.001F) {
			return;
		}
		float fase = s.walkAnimationPos * 4F / this.zancada;
		for (Zanca z : this.zancas) {
			float f = (fase - z.turno()) * Mth.TWO_PI, sube = Math.max(0F, Mth.sin(f)), alarga = -z.lado() * Mth.cos(f);   // la izquierda va delante
			z.fem().zRot -= z.lado() * (0.38F * sube - 0.10F * alarga) * k;
			z.tib().zRot += z.lado() * (0.12F * sube - 0.40F * alarga) * k;
		}
		this.body.y += Mth.sin(fase * 2F * Mth.TWO_PI) * 0.18F * k;
		this.body.yRot += Mth.HALF_PI * k;
	}
}
