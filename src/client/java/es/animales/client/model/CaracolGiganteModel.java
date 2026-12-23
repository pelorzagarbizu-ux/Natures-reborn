package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Caracol gigante: avanza a oleadas, estirando y encogiendo el pie. Sus movimientos están en tools/gen/movimientos.py. */
public class CaracolGiganteModel extends AnimadoModel {
	private final ModelPart concha, cola;

	public CaracolGiganteModel(final ModelPart root) {
		super(root, "caracol_gigante");
		this.concha = this.body.getChild("shell"); this.cola = this.body.getChild("tail");
		cria = 1.2F; miraArriba = 20F; miraLado = 35F;
	}

	/** El pie avanza a oleadas y la concha se queda un poco atrás en cada tirón. */
	@Override
	protected void extra(final AnimalRenderState s) {
		float k = s.nadando ? 0F : Paso.suave(s.walkAnimationSpeed * 6F) * (1F - s.valor[1]);
		if (k <= 0.001F) {
			return;
		}
		float f = s.ageInTicks * 0.22F, o = Mth.sin(f);
		this.body.zScale *= 1F + 0.07F * o * k;
		this.body.yScale *= 1F - 0.04F * o * k;
		this.concha.z += 0.45F * Mth.sin(f - 0.9F) * k;
		this.concha.zRot += 0.04F * Mth.sin(f * 0.5F) * k;
		this.cola.yRot += 0.12F * Mth.sin(f * 0.5F) * k;
	}
}
