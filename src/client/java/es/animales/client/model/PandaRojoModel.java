package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Panda rojo: corretea con la gran cola ondulando, se alza con los brazos en alto si se asusta, mordisquea bambú
 * sentado y, subido al dueño, se enrosca alrededor del cuello con la cola colgando. */
public class PandaRojoModel extends AnimalModel {
	private final ModelPart body, tail, head, rf, lf, rh, lh;

	public PandaRojoModel(final ModelPart root) {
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
		mirar(head, s, 25, 50);
		tail.yRot += Mth.sin(t * 0.1F) * 0.35F; tail.xRot += Mth.sin(t * 0.07F) * 0.08F;
		if (s.valor[1] > 0.5F || s.subido) {
			// Como una bufanda: cruzado sobre los hombros por detrás de la nuca, la cabeza asomando por el hombro
			// izquierdo mirando hacia delante, las patas delanteras colgando sobre ese hombro, las traseras sobre el otro
			// y la cola colgando por el costado.
			this.raiz.yRot = Mth.HALF_PI;
			this.raiz.z = 3.5F;
			this.raiz.y = 4.5F;
			float resp = Mth.sin(t * 0.08F);
			body.y += 1.0F; body.yScale = 1F + resp * 0.03F;
			body.zRot += 0.1F;
			// cabeza: sobre el hombro, girada hacia donde mira el dueño, con cabeceos curiosos
			head.y += 1.5F; head.z += 0.5F;
			head.yRot = -1.25F + Mth.sin(t * 0.03F) * 0.25F;
			head.xRot = 0.15F + Mth.sin(t * 0.05F) * 0.1F;
			head.zRot = Mth.sin(t * 0.04F) * 0.08F;
			// patas colgando hacia delante por encima de los hombros (relajadas, se balancean un poco)
			float bal = Mth.sin(t * 0.06F) * 0.08F;
			rf.zRot = -1.1F + bal; lf.zRot = -1.1F - bal; rf.xRot = 0.15F; lf.xRot = -0.15F;
			rh.zRot = -1.1F - bal; lh.zRot = -1.1F + bal; rh.xRot = 0.15F; lh.xRot = -0.15F;
			rf.y += 1F; lf.y += 1F; rh.y += 1F; lh.y += 1F;
			// la cola cuelga hacia abajo, meciéndose
			tail.xRot = -1.45F + Mth.sin(t * 0.07F) * 0.06F; tail.yRot = 0.25F; tail.zRot = Mth.sin(t * 0.05F) * 0.1F;
			return;
		}
		float su = progreso(s.especial[es.animales.entity.PandaRojo.ESP_SUSTO], t, 30);
		if (su >= 0 || s.sentado) {   // de pie / sentado con los brazos
			float k = su >= 0 ? entrada(su) : 0.6F;
			body.xRot -= 1.2F * k; body.y -= 2F * k; body.z += 2F * k;
			head.y -= 6F * k; head.z += 4F * k;
			rf.y -= 5F * k; lf.y -= 5F * k; rf.z += 4F * k; lf.z += 4F * k;
			float brazos = su >= 0 ? 2.6F : 0.8F;
			rf.xRot -= brazos * k; lf.xRot -= brazos * k; rf.zRot += 0.4F * k; lf.zRot -= 0.4F * k;
			tail.xRot += 1.0F * k;
		}
		float co = progreso(s.especial[es.animales.entity.PandaRojo.ESP_COMER], t, 80);
		if (co >= 0) {
			head.xRot += 0.3F + Mth.sin(t * 1.2F) * 0.1F;
		}
	}
}
