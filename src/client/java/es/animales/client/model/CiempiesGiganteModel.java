package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ciempiés gigante: las patas van en ola de la cola a la cabeza. Sus movimientos están en tools/gen/movimientos.py. */
public class CiempiesGiganteModel extends OfidioModel {
	private final List<ArtropodoModel.Zanca> zancas = new ArrayList<>();
	private final ModelPart antenaR, antenaL;

	public CiempiesGiganteModel(final ModelPart root) {
		super(root, "ciempies_gigante", 3F);
		curva = 0.3F;
		for (int j = 0; j < this.tramos.size(); j++) {
			String n = j == 0 ? "n3" : j == 1 ? "n2" : j == 2 ? "n1" : j == 3 ? "body" : "s" + (j - 3);
			this.zancas.add(ArtropodoModel.zanca(this.tramos.get(j), "l_" + n, 1F, -0.14F * j));
			this.zancas.add(ArtropodoModel.zanca(this.tramos.get(j), "r_" + n, -1F, -0.14F * j + 0.5F));
		}
		this.antenaR = this.head.getChild("right_antenna");
		this.antenaL = this.head.getChild("left_antenna");
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float t = s.ageInTicks + s.semilla % 97, k = Paso.suave(s.walkAnimationSpeed / 0.2F);
		this.antenaR.xRot += Mth.sin(t * 0.23F) * (0.12F + 0.1F * k);
		this.antenaR.yRot += Mth.sin(t * 0.17F) * 0.15F;
		this.antenaL.xRot += Mth.sin(t * 0.19F + 2F) * (0.12F + 0.1F * k);
		this.antenaL.yRot -= Mth.sin(t * 0.21F + 1F) * 0.15F;
		if (k > 0.001F) {
			for (ArtropodoModel.Zanca z : this.zancas) {
				ArtropodoModel.paso(z, s.walkAnimationPos * 4F / 3.5F, 0.5F, k);
			}
		}
	}
}
