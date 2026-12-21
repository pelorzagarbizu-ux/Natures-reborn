package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Camaleon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Camaleón: paso vacilante adelante y atrás, ojos que giran cada uno a su aire y lengua disparada. */
public class CamaleonModel extends AnimalModel {
	private final ModelPart body, tail, tail2, head, re, le, tongue, rf, lf, rh, lh;

	public CamaleonModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); tail2 = p("body", "tail", "tail2"); head = p("head");
		re = p("head", "right_eye"); le = p("head", "left_eye"); tongue = p("head", "tongue");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		andar(pos, vel, 0.7F, 0.9F, rf, lf, rh, lh);
		body.yRot += Mth.sin(t * 0.3F) * 0.05F * vel;   // balanceo dudoso
		mirar(head, s, 15, 25);
		re.yRot += Mth.sin(t * 0.13F) * 0.7F; re.xRot += Mth.sin(t * 0.07F) * 0.4F;
		le.yRot += Mth.sin(t * 0.11F + 2) * 0.7F; le.xRot += Mth.sin(t * 0.09F + 1) * 0.4F;
		tail.xRot += Mth.sin(t * 0.05F) * 0.08F; tail2.xRot += Mth.sin(t * 0.05F + 1) * 0.1F;
		tongue.visible = false;
		float l = progreso(s.especial[es.animales.entity.Camaleon.ESP_LENGUA], t, 12);
		if (l >= 0) {
			tongue.visible = true;
			tongue.zScale = 1F + 7F * campana(l);
			re.yRot = 0; le.yRot = 0;   // los dos ojos miran al frente para apuntar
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
			case Camaleon.ENROLLAR_COLA -> {
				tail.xRot += (-0.5F + 0.08F * Mth.sin(t * 0.6F)) * e;
				tail2.xRot += (-1F + 0.15F * Mth.sin(t * 0.6F + 1F)) * e;
				head.xRot += (0.1F) * e;
			}
			case Camaleon.MECERSE -> {
				body.zRot += (0.1F * Mth.sin(t * 1.4F)) * e;
				head.zRot += (-0.08F * Mth.sin(t * 1.4F)) * e;
				rf.xRot += (0.2F * Mth.sin(t * 1.4F)) * e;
				lf.xRot += (-0.2F * Mth.sin(t * 1.4F)) * e;
				rh.xRot += (-0.2F * Mth.sin(t * 1.4F)) * e;
				lh.xRot += (0.2F * Mth.sin(t * 1.4F)) * e;
				tail.zRot += (0.15F * Mth.sin(t * 1.4F)) * e;
			}
			case Camaleon.ACECHAR -> {
				rf.xRot += (-0.6F + 0.05F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (0.15F) * e;
				body.xRot += (-0.05F) * e;
				re.yRot += (0.9F) * e;
				le.yRot += (-0.9F) * e;
				tail.xRot += (-0.25F) * e;
			}
			case Camaleon.INFLARSE -> {
				body.yScale += (0.25F + 0.03F * Mth.sin(t * 1.2F)) * e;
				body.zScale += (0.08F) * e;
				head.xRot += (-0.15F) * e;
				tail.xRot += (-0.2F) * e;
			}
			case Camaleon.ESCANEAR -> {
				re.yRot += (1.2F * Mth.sin(t * 0.9F)) * e;
				le.yRot += (1.2F * Mth.sin(t * 0.9F + 3.14F)) * e;
				re.xRot += (0.4F * Mth.sin(t * 0.5F)) * e;
				le.xRot += (0.4F * Mth.sin(t * 0.5F + 1.5F)) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.45F)) * e;
			}
			default -> {}
		}
	}
}
