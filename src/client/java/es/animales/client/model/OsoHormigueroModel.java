package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso hormiguero: anda sobre los nudillos balanceando la cola, olfatea y saca la lengua, y se pone de pie al defenderse. */
public class OsoHormigueroModel extends AnimalModel {
	private final ModelPart body, tail, head, tongue, rf, lf, rh, lh;

	public OsoHormigueroModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head"); tongue = p("head", "tongue");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, pie = s.valor[1];
		cabezaCria(head, s, 1.3F);
		mirar(head, s, 15, 35);
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		head.yRot += Mth.sin(t * 0.08F) * 0.15F;   // olfatea a un lado y a otro
		tail.yRot += Mth.sin(pos * 0.35F) * 0.25F * vel + Mth.sin(t * 0.05F) * 0.05F;
		tongue.visible = false;
		float a = progreso(s.especial[0], t, 60);
		if (a >= 0) {   // lengua dentro y fuera, hocico pegado al suelo
			float e = entrada(a);
			head.xRot += 0.6F * e;
			tongue.visible = true;
			tongue.zScale = 0.2F + Math.abs(Mth.sin(t * 1.6F)) * 0.8F;
		}
		if (pie > 0) {   // de pie con los brazos abiertos
			body.xRot -= 1.1F * pie; body.y -= 1F * pie; head.y -= 9F * pie; head.z += 4F * pie;
			rf.y -= 8F * pie; lf.y -= 8F * pie; rf.z += 4F * pie; lf.z += 4F * pie;
			rf.xRot -= 1.4F * pie; lf.xRot -= 1.4F * pie; rf.zRot += 0.5F * pie; lf.zRot -= 0.5F * pie;
			tail.xRot += 0.6F * pie;
		}
		float g = progreso(s.ataque, t, 10);
		if (g >= 0) {
			float c = campana(g);
			rf.xRot -= 0.8F * c; lf.xRot -= 0.8F * c; rf.zRot -= 0.6F * c; lf.zRot += 0.6F * c;
		}
	}
}
