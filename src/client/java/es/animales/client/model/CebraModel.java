package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cebra: trote, crin que se balancea, pastar con el cuello bajado y coz con las patas traseras. */
public class CebraModel extends AnimalModel {
	private final ModelPart body, tail, neck, head, re, le, rf, lf, rh, lh;

	public CebraModel(final ModelPart root) {
		super(root); this.ataqueComun = 2;
		body = p("body"); tail = p("body", "tail"); neck = p("neck"); head = p("neck", "head");
		re = p("neck", "head", "right_ear"); le = p("neck", "head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 1.1F, 0.8F, rf, lf, rh, lh);
		neck.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;
		neck.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD * 0.6F;
		head.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD * 0.4F;
		tail.zRot += Mth.sin(t * 0.15F) * 0.25F;
		re.zRot += Mth.sin(t * 0.07F) * 0.15F; le.zRot -= Mth.sin(t * 0.09F) * 0.15F;
		float pa = progreso(s.especial[es.animales.entity.Cebra.ESP_PASTAR], t, 60);
		if (pa >= 0) {
			float k = entrada(pa);
			neck.xRot += 1.5F * k; head.xRot += 0.4F * k + Mth.sin(t * 0.8F) * 0.05F * k;
		}
		float c = progreso(s.especial[es.animales.entity.Cebra.ESP_COZ], t, 14);
		if (c >= 0) {
			float k = campana(c);
			// encoge las patas, levanta la grupa y las suelta hacia atrás
			float carga = c < 0.4F ? Mth.sin(c / 0.4F * Mth.PI) : 0F;
			rh.xRot += 1.5F * k - 0.6F * carga; lh.xRot += 1.4F * k - 0.6F * carga; rh.y -= 4F * k; lh.y -= 4F * k;
			rh.getChild("shin").xRot += 1.2F * carga; lh.getChild("shin").xRot += 1.2F * carga;
			body.xRot += 0.35F * k; body.y -= 0.5F * k; neck.y += 2.4F * k; neck.xRot += 0.35F * k; rf.xRot -= 0.2F * k; lf.xRot -= 0.2F * k;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		neck.yRot *= 1 - e; head.yRot *= 1 - e;
		switch (s.accion) {
			case es.animales.entity.Cebra.REVOLCARSE -> {   // baño de polvo, panza arriba
				float ang = (2.3F + Mth.sin(t * 0.25F) * 0.8F) * e;
				body.y += 7.0F * e;
				neck.y += 7.0F * e; rf.y += 7.0F * e; lf.y += 7.0F * e; rh.y += 7.0F * e; lh.y += 7.0F * e;
				rodar(neck, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang;
				neck.xRot += 0.5F * e;
				rf.xRot += (-0.6F + Mth.sin(t * 0.55F) * 0.6F) * e; lf.xRot += (-0.6F + Mth.sin(t * 0.55F + 2.0F) * 0.6F) * e;
				rh.xRot += (0.6F + Mth.sin(t * 0.5F + 1.0F) * 0.6F) * e; lh.xRot += (0.6F + Mth.sin(t * 0.5F + 3.0F) * 0.6F) * e;
			}
			case es.animales.entity.Cebra.ACICALAR -> {   // mordisquea el lomo de su compañera
				neck.xRot += (0.45F + Mth.sin(t * 0.12F) * 0.12F) * e;
				head.xRot += (-0.1F + Mth.sin(t * 1.4F) * 0.14F) * e;
				neck.zRot += 0.18F * e;
				tail.zRot += Mth.sin(t * 0.3F) * 0.4F * e;
			}
			case es.animales.entity.Cebra.SIESTA -> {   // dormida de pie: cabeza baja y una pata en reposo
				neck.xRot += (0.55F + Mth.sin(t * 0.06F) * 0.04F) * e;
				head.xRot += 0.55F * e;
				re.zRot -= 0.7F * e; le.zRot += 0.7F * e;
				lh.xRot -= 0.3F * e;
				lh.yScale = 1.0F - 0.08F * e;
			}
			case es.animales.entity.Cebra.ENCABRITARSE -> {   // se pone de manos y suelta patadas al aire
				float k = Mth.sin(Mth.clamp(t / 44.0F, 0F, 1F) * Mth.PI) * e;
				body.xRot -= 0.85F * k;
				body.y -= 4.0F * k;
				seguir(neck, body); seguir(rf, body); seguir(lf, body);
				neck.xRot -= 0.5F * k;
				head.xRot += 0.4F * k;
				rf.xRot += (-1.1F + Mth.sin(t * 0.9F) * 0.6F) * k; lf.xRot += (-1.1F + Mth.sin(t * 0.9F + 3.14F) * 0.6F) * k;
				rh.xRot += 0.15F * k; lh.xRot += 0.15F * k;
				tail.xRot -= 0.5F * k;
			}
			default -> {}
		}
		this.rodillas(e);
	}
}
