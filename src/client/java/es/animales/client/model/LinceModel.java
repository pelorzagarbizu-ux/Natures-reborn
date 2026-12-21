package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Lince;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lince: paso sigiloso, orejas que se mueven, cola corta inquieta, salto de emboscada y acicalarse la zarpa. */
public class LinceModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, re, le, rf, lf, rh, lh;

	public LinceModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head"); jaw = p("head", "jaw");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, ag = s.valor[0], salto = s.valor[1];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 25, 50);
		andar(pos, vel, 1.0F, 0.8F, rf, lf, rh, lh);
		tail.xRot += Mth.sin(t * 0.15F) * 0.15F;
		re.zRot -= Mth.sin(t * 0.07F) > 0.95F ? 0.4F : 0; le.zRot += Mth.sin(t * 0.09F + 1) > 0.95F ? 0.4F : 0;
		if (ag > 0) {   // acecho: muy pegado al suelo, orejas hacia delante
			body.y += 3F * ag; head.y += 3.5F * ag; head.xRot -= 0.2F * ag;
			rf.y += 2F * ag; lf.y += 2F * ag; rf.xRot -= 0.5F * ag; lf.xRot -= 0.5F * ag; rh.xRot += 0.5F * ag; lh.xRot += 0.5F * ag;
			re.xRot -= 0.3F * ag; le.xRot -= 0.3F * ag; tail.xRot += 0.4F * ag;
		}
		if (salto > 0) {   // en el aire: patas estiradas delante y detrás
			rf.xRot -= 1.2F * salto; lf.xRot -= 1.2F * salto; rh.xRot += 1.0F * salto; lh.xRot += 1.0F * salto;
			body.xRot -= 0.2F * salto; jaw.xRot += 0.4F * salto;
		}
		float a = progreso(s.especial[0], t, 50);
		if (a >= 0) {   // se lame la zarpa
			float e = entrada(a);
			body.y += 2F * e; rh.xRot += 1.2F * e; lh.xRot += 1.2F * e; rh.y -= 1F * e; lh.y -= 1F * e;
			rf.xRot -= 1.4F * e; rf.y -= 2F * e; head.xRot += 0.7F * e; head.yRot -= 0.3F * e;
			jaw.xRot += (0.25F + Mth.sin(t * 1.2F) * 0.2F) * e;
		}
		float g = progreso(s.ataque, t, 8);
		if (g >= 0) {
			float c = campana(g);
			rf.xRot -= 1.3F * c; jaw.xRot += 0.6F * c;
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
			case Lince.ABALANZARSE -> {
				body.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				head.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				body.xRot += (0.25F) * e;
				head.xRot += (0.35F) * e;
				rf.xRot += (-1.2F) * e;
				lf.xRot += (-1.2F) * e;
				rh.xRot += (0.8F) * e;
				lh.xRot += (0.8F) * e;
				tail.xRot += (-0.5F) * e;
			}
			case Lince.ESCUCHAR -> {
				head.xRot += (-0.2F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.12F)) * e;
				re.yRot += (0.8F * Mth.sin(t * 0.35F)) * e;
				le.yRot += (0.8F * Mth.sin(t * 0.29F + 1.7F)) * e;
				re.zRot += (-0.15F) * e;
				le.zRot += (0.15F) * e;
				rf.xRot += (-0.3F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case Lince.TUMBARSE -> {
				body.y += (8F) * e;
				head.y += (7.5F) * e;
				rf.y += (8.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (8.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (8.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (8.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
			}
			case Lince.OLFATEAR_NIEVE -> {
				head.xRot += (0.75F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (3F) * e;
				head.z += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Lince.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Lince.LAMERSE -> {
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
