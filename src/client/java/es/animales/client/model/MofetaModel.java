package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Mofeta;
import es.animales.entity.Mofeta;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class MofetaModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, head, re, le, rf, lf, rh, lh;

	public MofetaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body"); this.tail = p("body", "tail"); this.tailTip = p("body", "tail", "tail_tip"); this.head = p("head"); this.re = p("head", "right_ear"); this.le = p("head", "left_ear");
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

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Mofeta.ERGUIRSE -> {
				body.xRot += (-0.9F) * e;
				body.y += (-1.5F) * e;
				body.z += (1.5F) * e;
				head.y += (-5F) * e;
				head.z += (3F) * e;
				rf.y += (-4F) * e;
				lf.y += (-4F) * e;
				rf.z += (3F) * e;
				lf.z += (3F) * e;
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				tail.xRot += (0.6F) * e;
				head.yRot += (0.5F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.1F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Mofeta.OLFATEAR -> {
				head.xRot += (0.4F + 0.15F * Mth.sin(t * 4.5F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.06F) * e;
			}
			case Mofeta.CAVAR -> {
				body.xRot += (0.15F) * e;
				head.xRot += (0.45F) * e;
				rf.xRot += (0.9F * Mth.sin(t * 4.5F)) * e;
				lf.xRot += (0.9F * Mth.sin(t * 4.5F + 3.14F)) * e;
				tail.xRot += (0.2F) * e;
			}
			case Mofeta.RASCARSE -> {
				body.zRot += (0.15F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Mofeta.ABANICAR_COLA -> {
				tail.xRot += (0.3F + 0.12F * Mth.sin(t * 1.6F)) * e;
				tail.yRot += (0.3F * Mth.sin(t * 1F)) * e;
				tailTip.yRot += (0.4F * Mth.sin(t * 1F + 1.5F)) * e;
				tailTip.xRot += (0.1F * Mth.sin(t * 1.6F)) * e;
			}
			case Mofeta.ESTIRARSE -> {
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				head.xRot += (0.35F) * e;
				body.xRot += (0.03F * Mth.sin(t * 1F)) * e;
				tail.xRot += (0.2F) * e;
				rh.xRot += (0.2F) * e;
				lh.xRot += (0.2F) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
