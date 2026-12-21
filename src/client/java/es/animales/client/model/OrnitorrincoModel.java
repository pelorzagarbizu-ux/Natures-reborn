package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ornitorrinco;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ornitorrinco: anda torpe y pegado al suelo, bucea remando y hurga con el pico de un lado a otro. */
public class OrnitorrincoModel extends AnimalModel {
	private final ModelPart body, tail, head, bill, rf, lf, rh, lh;

	public OrnitorrincoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); head = p("head"); bill = p("head", "bill");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float nado = s.valor[1];
		cabezaCria(head, s, 1.35F);
		andar(pos, vel * (1 - nado), 0.9F, 1.2F, rf, lf, rh, lh);
		body.zRot += Mth.sin(pos * 1.2F) * 0.1F * vel;
		mirar(head, s, 15, 30);
		head.yRot += Mth.sin(t * 0.3F) * 0.25F;   // hurgando
		bill.xRot += Mth.sin(t * 0.3F) * 0.05F;
		if (nado > 0) {
			rf.xRot += Mth.sin(t * 0.7F) * 1.0F * nado; lf.xRot -= Mth.sin(t * 0.7F) * 1.0F * nado;
			rh.xRot += 1.2F * nado; lh.xRot += 1.2F * nado;
			tail.xRot += Mth.sin(t * 0.35F) * 0.3F * nado;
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
			case Ornitorrinco.HURGAR -> {
				head.xRot += (0.45F + 0.15F * Mth.sin(t * 2.2F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.9F)) * e;
				rf.xRot += (0.3F * Mth.sin(t * 2.2F)) * e;
			}
			case Ornitorrinco.LIMPIARSE -> {
				rf.xRot += (-1.5F + 0.3F * Mth.sin(t * 2F)) * e;
				head.zRot += (0.2F) * e;
				head.xRot += (0.15F) * e;
			}
			case Ornitorrinco.GOLPEAR_COLA -> {
				tail.xRot += (0.5F * Mth.sin(t * 1.6F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 1.6F)) * e;
			}
			case Ornitorrinco.ESTIRARSE -> {
				rf.xRot += (-0.45F) * e;
				lf.xRot += (-0.45F) * e;
				head.xRot += (0.3F) * e;
				tail.xRot += (-0.4F) * e;
				rh.xRot += (0.3F) * e;
				lh.xRot += (0.3F) * e;
			}
			case Ornitorrinco.OLFATEAR -> {
				head.yRot += (0.45F * Mth.sin(t * 0.9F)) * e;
				bill.xRot += (0.12F * Mth.sin(t * 3F)) * e;
				head.xRot += (-0.1F) * e;
			}
			case Ornitorrinco.SACUDIRSE -> {
				body.zRot += (0.25F * Mth.sin(t * 2.8F)) * e;
				head.zRot += (0.3F * Mth.sin(t * 2.8F + 0.5F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 2.8F + 1F)) * e;
			}
			default -> {}
		}
	}
}
