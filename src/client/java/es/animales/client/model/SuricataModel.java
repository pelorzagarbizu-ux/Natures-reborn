package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Suricata: corretea a saltitos y se yergue como centinela girando la cabeza a un lado y a otro. */
public class SuricataModel extends AnimalModel {
	private final ModelPart body, head, tail, rf, lf, rh, lh;

	public SuricataModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("body", "head"); tail = p("body", "tail");
		rf = p("body", "right_front_leg"); lf = p("body", "left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float alto = s.valor[1];
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 1.2F, 1.4F, rf, lf, rh, lh);
		body.y -= Mth.abs(Mth.sin(pos * 1.4F)) * 1.0F * vel;
		mirar(head, s, 30, 50);
		tail.yRot += Mth.sin(t * 0.2F) * 0.2F;
		if (alto > 0) {   // erguida: cuerpo vertical, patitas delanteras colgando, cabeza girando
			body.xRot -= 1.45F * alto;
			head.xRot += 1.45F * alto;
			head.yRot += Mth.sin(t * 0.15F) * 0.9F * alto;
			rf.xRot += 1.3F * alto; lf.xRot += 1.3F * alto;
			tail.xRot += 1.5F * alto;
		}
	}
}
