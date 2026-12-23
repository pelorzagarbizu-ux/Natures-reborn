package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Erizo: olfatea, escarba, se unta las púas y se hace una bola. Sus movimientos están en tools/gen/movimientos.py. */
public class ErizoModel extends AnimadoModel {
	private final ModelPart bola, morrito;

	public ErizoModel(final ModelPart root) {
		super(root, "erizo");
		this.bola = p("ball");
		this.morrito = p("ball", "snout");
		cria = 1.35F; miraArriba = 25F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Math.max(s.valor[1], s.valor[2]);   // 1 bola, 2 dormido
		boolean enrollado = k > 0.5F;
		this.body.visible = this.head.visible = this.rf.visible = this.lf.visible = this.rh.visible = this.lh.visible = !enrollado;
		this.bola.visible = enrollado;
		this.morrito.visible = s.valor[2] > 0.5F && s.valor[1] < 0.5F;   // dormido asoma el hocico; asustado, ni eso
		float t = 0.72F + 0.28F * Paso.suave((k - 0.5F) * 2F);
		this.bola.xScale = this.bola.yScale = this.bola.zScale = t;
		this.bola.y += (1F - t) * 4F;
	}
}
