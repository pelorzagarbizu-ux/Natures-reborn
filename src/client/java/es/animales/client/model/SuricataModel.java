package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Suricata;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Suricata: corretea a saltitos y se yergue como centinela girando la cabeza a un lado y a otro. */
public class SuricataModel extends AnimalModel {
	private final ModelPart body, head, tail, tailTip, re, le, rf, lf, rh, lh;

	public SuricataModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("body", "head"); tail = p("body", "tail"); tailTip = p("body", "tail", "tail_tip"); re = p("body", "head", "right_ear"); le = p("body", "head", "left_ear");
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
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Suricata.ERGUIRSE -> {
				body.xRot += (-1.45F) * e;
				head.xRot += (1.45F) * e;
				rf.xRot += (1.3F) * e;
				lf.xRot += (1.3F) * e;
				tail.xRot += (1.5F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.5F)) * e;
			}
			case Suricata.CAVAR -> {
				body.xRot += (0.2F) * e;
				head.xRot += (0.3F) * e;
				rf.xRot += (0.9F * Mth.sin(t * 4F)) * e;
				lf.xRot += (0.9F * Mth.sin(t * 4F + 3.14F)) * e;
				tail.xRot += (0.3F) * e;
			}
			case Suricata.LIMPIARSE -> {
				body.xRot += (-1.45F) * e;
				head.xRot += (1.45F) * e;
				rf.xRot += (1.3F) * e;
				lf.xRot += (1.3F) * e;
				tail.xRot += (1.5F) * e;
				head.xRot += (1.7F) * e;
				rf.xRot += (0.2F + 0.3F * Mth.sin(t * 3F)) * e;
				lf.xRot += (0.2F + 0.3F * Mth.sin(t * 3F + 1.5F)) * e;
			}
			case Suricata.OLFATEAR -> {
				head.xRot += (0.15F + 0.12F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.08F) * e;
			}
			case Suricata.RASCARSE -> {
				body.zRot += (0.15F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Suricata.ASOLEARSE -> {
				body.xRot += (-1.45F) * e;
				head.xRot += (1.45F) * e;
				rf.xRot += (1.3F) * e;
				lf.xRot += (1.3F) * e;
				tail.xRot += (1.5F) * e;
				head.xRot += (1.75F) * e;
				rf.zRot += (-0.6F) * e;
				lf.zRot += (0.6F) * e;
				head.yRot += (0.1F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
