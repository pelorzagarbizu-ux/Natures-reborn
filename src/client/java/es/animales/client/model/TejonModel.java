package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Tejon;
import es.animales.entity.Tejon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class TejonModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, head, re, le, rf, lf, rh, lh;

	public TejonModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.tailTip = p("body", "tail", "tail_tip");
		this.re = p("head", "right_ear");
		this.le = p("head", "left_ear");
		this.head = p("head");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);

		// andares de oso pequeño: balanceo lateral
		andar(pos, vel, 1.0F, 0.9F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.9F) * 0.08F * vel;
		this.head.zRot -= Mth.sin(pos * 0.9F) * 0.06F * vel;
		mirar(this.head, s, 25, 40);
		// olisquea el suelo constantemente
		this.head.xRot += 0.15F + Mth.sin(t * 0.25F) * 0.05F;
		this.tail.yRot = Mth.sin(t * 0.2F) * 0.2F;

		// escarbar: patas delanteras alternas a toda velocidad
		float e = progreso(s.especial[Tejon.ESP_ESCARBAR], t, 50);
		if (e >= 0) {
			float k = entrada(e);
			this.rf.xRot += Mth.sin(t * 1.8F) * 1.0F * k - 0.4F * k;
			this.lf.xRot -= Mth.sin(t * 1.8F) * 1.0F * k + 0.4F * k;
			this.head.xRot += 0.4F * k;
			this.head.y += 1.0F * k;
			this.body.xRot += 0.15F * k;
		}

		// bufido: se hincha, lomo arqueado, cabeza baja y adelantada
		float b = progreso(s.especial[Tejon.ESP_BUFAR], t, 30);
		if (b >= 0) {
			float k = entrada(b);
			this.body.xScale = 1.0F + 0.15F * k;
			this.body.yScale = 1.0F + 0.2F * k;
			this.body.y -= 1.0F * k;
			this.head.xRot -= 0.25F * k;
			this.head.z -= 1.0F * k;
			this.tail.xRot -= 0.8F * k;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			this.head.z -= 1.5F * c;
			this.head.xRot -= 0.4F * c;
			this.rf.xRot -= 1.0F * c;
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
			case Tejon.ERGUIRSE -> {
				body.xRot += (-0.6F) * e;
				body.y += (-3F) * e;
				body.z += (1F) * e;
				head.y += (-6F) * e;
				head.z += (3F) * e;
				rf.y += (-5F) * e;
				lf.y += (-5F) * e;
				rf.z += (3F) * e;
				lf.z += (3F) * e;
				rf.xRot += (-1.1F) * e;
				lf.xRot += (-1.1F) * e;
				tail.xRot += (0.5F) * e;
				head.yRot += (0.5F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.1F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Tejon.OLFATEAR -> {
				head.xRot += (0.45F + 0.15F * Mth.sin(t * 4.5F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.06F) * e;
				tailTip.xRot += (0.1F * Mth.sin(t * 2F)) * e;
			}
			case Tejon.RASCARSE -> {
				body.zRot += (0.12F) * e;
				head.zRot += (0.18F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Tejon.ESTIRARSE -> {
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				head.xRot += (0.3F) * e;
				body.xRot += (0.03F * Mth.sin(t * 1F)) * e;
				tail.xRot += (0.2F) * e;
				rh.xRot += (0.2F) * e;
				lh.xRot += (0.2F) * e;
			}
			case Tejon.SACUDIRSE -> {
				body.zRot += (0.14F * Mth.sin(t * 7F)) * e;
				head.zRot += (-0.18F * Mth.sin(t * 7F)) * e;
				tail.yRot += (0.4F * Mth.sin(t * 7F)) * e;
			}
			case Tejon.MIRAR -> {
				head.yRot += (0.8F * Mth.sin(t * 0.6F)) * e;
				head.xRot += (-0.15F) * e;
				re.zRot += (0.1F * Mth.sin(t * 1.2F)) * e;
				le.zRot += (-0.1F * Mth.sin(t * 1.2F)) * e;
			}
			default -> {}
		}
	}
}
