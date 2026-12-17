package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Mofeta;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class MofetaModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, head, rf, lf, rh, lh;

	public MofetaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body"); this.tail = p("body", "tail"); this.tailTip = p("body", "tail", "tail_tip"); this.head = p("head");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);
		andar(pos, vel, 1.1F, 1.1F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 1.1F) * 0.06F * vel;
		mirar(this.head, s, 25, 40);
		this.tail.yRot = Mth.sin(t * 0.08F) * 0.15F;
		this.tailTip.xRot += Mth.sin(t * 0.1F) * 0.08F;

		// aviso: cola totalmente erguida y esponjada, pisotones con las patas delanteras
		float av = progreso(s.especial[Mofeta.ESP_AVISO], t, 50);
		if (av >= 0) {
			float e = entrada(av);
			this.tail.xRot += 0.8F * e;
			this.tail.xScale = this.tail.zScale = 1.0F + 0.25F * e;
			this.tailTip.xScale = this.tailTip.zScale = 1.0F + 0.3F * e;
			float pisoton = Mth.abs(Mth.sin(t * 0.9F));
			this.rf.xRot -= pisoton * 0.6F * e; this.lf.xRot -= pisoton * 0.6F * e;
			this.body.y -= pisoton * 0.6F * e;
			this.head.y -= pisoton * 0.6F * e;
		}
		// rociar: se pone de espaldas en pino sobre las patas delanteras, cola apuntando delante
		float r = progreso(s.especial[Mofeta.ESP_ROCIAR], t, 30);
		if (r >= 0) {
			float e = entrada(r);
			this.body.xRot += 0.9F * e;
			this.body.y -= 2.5F * e;
			this.rh.y -= 4.5F * e; this.lh.y -= 4.5F * e;
			this.rh.z -= 1.5F * e; this.lh.z -= 1.5F * e;
			this.tail.xRot += 0.6F * e;
			this.head.y += 0.5F * e;
		}
	}
}
