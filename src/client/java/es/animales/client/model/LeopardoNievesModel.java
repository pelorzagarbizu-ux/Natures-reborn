package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LeopardoNieves;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class LeopardoNievesModel extends AnimalModel {
	private final ModelPart body, tail, tailMid, tailTip, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public LeopardoNievesModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.tailMid = p("body", "tail", "tail_mid");
		this.tailTip = p("body", "tail", "tail_mid", "tail_tip"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, acecho = s.valor[0];
		cabezaCria(this.head, s, 1.4F);

		andar(pos, vel, 1.0F * (1 - acecho * 0.4F), 0.8F, rf, lf, rh, lh);
		this.body.zRot += Mth.cos(pos * 0.8F) * 0.04F * vel;
		mirar(this.head, s, 30, 45);
		// la cola larguísima ondula en ola, casi tocando el suelo
		this.tail.zRot = Mth.sin(t * 0.06F) * 0.25F;
		this.tailMid.zRot = Mth.sin(t * 0.06F - 0.8F) * 0.3F;
		this.tailTip.zRot = Mth.sin(t * 0.06F - 1.6F) * 0.35F;
		this.tailTip.xRot += Mth.sin(t * 0.1F) * 0.2F;

		if (acecho > 0) {
			this.body.y += 3.0F * acecho;
			this.head.y += 3.5F * acecho; this.head.z -= 1.0F * acecho;
			this.rEar.xRot += 0.8F * acecho; this.lEar.xRot += 0.8F * acecho;
			this.tail.xRot -= 0.6F * acecho;
			this.tailTip.zRot += Mth.sin(t * 0.7F) * 0.6F * acecho;
			this.rf.y += 1.5F * acecho; this.lf.y += 1.5F * acecho;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.rf.xRot -= 1.6F * c; this.lf.xRot -= 1.2F * c;
			this.jaw.xRot += 0.6F * c;
			this.head.z -= 1.0F * c;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case LeopardoNieves.SALTAR -> {
				body.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				head.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				body.xRot += (-0.15F) * e;
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				rh.xRot += (0.9F) * e;
				lh.xRot += (0.9F) * e;
				tail.xRot += (-0.7F) * e;
				tailTip.zRot += (0.5F * Mth.sin(t * 1.2F)) * e;
			}
			case LeopardoNieves.DORMIR -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.4F) * e;
				head.yRot += (0.7F) * e;
				tail.yRot += (0.9F) * e;
				tailMid.yRot += (0.8F) * e;
				tailTip.yRot += (0.7F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			case LeopardoNieves.VIGILAR -> {
				body.xRot += (-0.15F) * e;
				head.xRot += (-0.35F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.1F)) * e;
				rf.xRot += (-0.5F) * e;
				rf.y += (-1.5F) * e;
				tailTip.zRot += (0.6F * Mth.sin(t * 0.35F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.25F)) * e;
			}
			case LeopardoNieves.REVOLCARSE -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.3F + 0.9F * Mth.sin(t * 0.22F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case LeopardoNieves.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case LeopardoNieves.LAMERSE -> {
				rf.xRot += (-1.35F + 0.1F * Mth.sin(t * 2F)) * e;
				rf.y += (-1.5F) * e;
				head.xRot += (0.6F + 0.12F * Mth.sin(t * 2F)) * e;
				head.yRot += (-0.5F) * e;
				body.zRot += (0.05F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
