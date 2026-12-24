package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Escarabajo pelotero: la bola crece mientras la amasa y rueda al andar. Sus movimientos están en tools/gen/movimientos.py. */
public class EscarabajoPeloteroModel extends ArtropodoModel {
	private final ModelPart bola;

	public EscarabajoPeloteroModel(final ModelPart root) {
		super(root, "escarabajo_pelotero");
		this.bola = p("ball");
		cria = 1.2F; miraArriba = 6F; miraLado = 8F;
		zancada = 3.5F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float t = Mth.clamp(s.valor[3], 0F, 1F);
		this.bola.visible = t > 0.02F;
		this.bola.xRot += s.walkAnimationPos * 1.1F;
		float k = 0.3F + 0.7F * t;
		this.bola.xScale = this.bola.yScale = this.bola.zScale = k;
		this.bola.y += 4F * (1F - k);   // siempre apoyada en el suelo
		this.bola.z += 2.5F * (1F - k);
	}
}
