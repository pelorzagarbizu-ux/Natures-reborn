package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Mapache: correteo ágil, cola ondeando, se sienta sobre las patas traseras con algo en las manos y lo "lava". */
public class MapacheModel extends AnimalModel {
	private final ModelPart body, tail, head, rf, lf, rh, lh;

	public MapacheModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); head = p("head");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 1.0F, 1.0F, rf, lf, rh, lh);
		body.xRot += Mth.sin(pos) * 0.05F * vel;
		mirar(head, s, 25, 50);
		tail.yRot += Mth.sin(t * 0.12F) * 0.3F;
		float lleva = s.valor[1];
		float la = progreso(s.especial[es.animales.entity.Mapache.ESP_LAVAR], t, 80);
		float sent = Math.max(s.sentado ? 1 : 0, Math.max(lleva * (1 - vel), la >= 0 ? 1 : 0));
		if (sent > 0) {   // sentado con las manos delante
			body.xRot -= 0.9F * sent; body.y -= 1.5F * sent; body.z += 1.5F * sent;
			head.y -= 5F * sent; head.z += 3F * sent;
			rf.y -= 4F * sent; lf.y -= 4F * sent; rf.z += 3F * sent; lf.z += 3F * sent;
			rf.xRot -= 1.0F * sent; lf.xRot -= 1.0F * sent;
			tail.xRot += 0.8F * sent;
		}
		if (la >= 0) {   // frotando las manos
			rf.yRot += Mth.sin(t * 1.5F) * 0.4F; lf.yRot -= Mth.sin(t * 1.5F) * 0.4F;
			head.xRot += 0.4F;
		}
	}
}
