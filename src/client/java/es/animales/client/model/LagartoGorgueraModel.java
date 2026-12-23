package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lagarto de gorguera: el paraguas va recogido (y encogido) contra el cuello hasta que un movimiento lo abre. */
public class LagartoGorgueraModel extends ReptilModel {
	private final ModelPart izquierda, derecha, abajo;

	public LagartoGorgueraModel(final ModelPart root) {
		super(root, "lagarto_gorguera");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
		this.izquierda = this.head.getChild("left_frill");
		this.derecha = this.head.getChild("right_frill");
		this.abajo = this.head.getChild("frill_low");
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float giro = Math.abs(this.izquierda.yRot - this.izquierda.getInitialPose().yRot());
		float k = 0.42F + 0.58F * Mth.clamp(giro / 1.2F, 0F, 1F);
		for (ModelPart p : new ModelPart[] {this.izquierda, this.derecha, this.abajo}) {
			p.xScale *= k;
			p.yScale *= k;
			p.zScale *= k;
		}
	}
}
