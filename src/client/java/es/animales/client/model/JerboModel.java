package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Jerbo: medio ratón, medio muelle. Sus movimientos están en tools/gen/movimientos.py. */
public class JerboModel extends AnimadoModel {
	private final ModelPart traseraD, traseraI, cola, orejaD, orejaI;

	public JerboModel(final ModelPart root) {
		super(root, "jerbo");
		this.traseraD = this.rh; this.traseraI = this.lh; this.cola = this.body.getChild("tail");
		this.orejaD = this.head.getChild("right_ear"); this.orejaI = this.head.getChild("left_ear");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}

	/** No anda: bota sobre las dos patas de atrás, con las manitas recogidas y el rabo de contrapeso. */
	@Override
	protected void extra(final AnimalRenderState s) {
		float k = s.nadando ? 0F : Paso.suave(s.walkAnimationSpeed * 3.5F) * (1F - s.valor[1]);
		if (k <= 0.001F) {
			return;
		}
		float corre = Math.min(1F, s.walkAnimationSpeed), f = s.walkAnimationPos * 0.85F, u = f - Mth.floor(f);
		float aire = Math.max(0F, Mth.sin((u - 0.3F) / 0.7F * Mth.PI)), junta = u < 0.3F ? Mth.sin(u / 0.3F * Mth.PI) : 0F;
		this.raiz.y -= (2.5F + 4F * corre) * aire * k - 0.9F * junta * k;
		float zanca = (u < 0.3F ? Mth.lerp(u / 0.3F, -0.55F, 0.7F) : Mth.lerp((u - 0.3F) / 0.7F, 0.7F, -0.55F)) * (0.6F + 0.5F * corre) * k;
		for (ModelPart pata : new ModelPart[] {this.traseraD, this.traseraI}) {
			pata.xRot += zanca;
			ModelPart cana = pata.getChild("shin");
			cana.xRot += 0.7F * aire * k;
			cana.getChild("foot").xRot += (0.35F * aire - Math.min(0F, zanca) * 0.5F) * k;
		}
		this.body.xRot += (0.16F * junta - 0.12F * aire) * k;
		this.head.xRot += (0.08F * junta - 0.05F * aire) * k;
		this.cola.xRot += (0.3F * aire - 0.25F * junta) * k;
		this.orejaD.xRot -= 0.35F * aire * k;
		this.orejaI.xRot -= 0.35F * aire * k;
	}
}
