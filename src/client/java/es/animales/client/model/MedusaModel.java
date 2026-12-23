package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Medusa: la campana late y los flecos la siguen con retraso. Sus movimientos están en tools/gen/movimientos.py. */
public class MedusaModel extends AnimadoModel {
	private final ModelPart falda;

	public MedusaModel(final ModelPart root) {
		super(root, "medusa");
		this.falda = p("body", "skirt");
		cria = 1F; miraArriba = 0F; miraLado = 0F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		// el mismo compás que NADAR: se encoge deprisa y se afloja despacio
		float u = ((s.ageInTicks + (s.semilla * 0.618034F) % 1F * 20F) % 40F) / 40F;
		float late = u < 0.25F ? Paso.suave(u / 0.25F) : 1F - Paso.suave((u - 0.25F) / 0.75F);
		if (s.accion == 1) {   // los latidos fuertes llevan su propio compás
			float v = s.edadAccion % 28F;
			late = Mth.lerp(s.pesoAccion, late, 1.7F * (v < 7F ? Paso.suave(v / 7F) : 1F - Paso.suave((v - 7F) / 21F)));
		} else if (s.accion == 5) {
			late = Mth.lerp(s.pesoAccion, late, 1.9F);
		}
		this.body.xScale *= 1F - 0.10F * late;
		this.body.zScale *= 1F - 0.10F * late;
		this.body.yScale *= 1F + 0.10F * late;
		this.falda.xScale = this.falda.zScale = 1.03F - 0.07F * late;
		if (s.nadando) {
			girar(0F, s.ladeo * 0.6F, this.body.getInitialPose().y(), 0F);
		}
	}
}
