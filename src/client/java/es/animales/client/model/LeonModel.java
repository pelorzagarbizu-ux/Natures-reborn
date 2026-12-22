package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** León: melena solo en los machos adultos; la leona es más esbelta. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class LeonModel extends AnimadoModel {
	private final ModelPart mane, maneBody;

	public LeonModel(final ModelPart root) {
		super(root, "leon");
		mane = p("head", "mane"); maneBody = p("body", "mane_body");
		cria = 1.35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		mane.visible = maneBody.visible = s.macho && !s.isBaby;
		if (!s.macho && !s.isBaby) {
			body.xScale = 0.86F; body.yScale *= 0.92F;
			head.xScale = 0.9F; head.yScale = 0.92F; head.zScale = 1.05F;
			head.y += 0.5F;
			rf.xScale = lf.xScale = rh.xScale = lh.xScale = 0.88F;
			rf.zScale = lf.zScale = rh.zScale = lh.zScale = 0.88F;
		}
	}
}
