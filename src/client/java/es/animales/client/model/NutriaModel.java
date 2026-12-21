package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Nutria;
import es.animales.entity.Nutria;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class NutriaModel extends AnimalModel {
	private final ModelPart body, tail, tailMid, tailTip, head, fish, rf, lf, rh, lh;

	public NutriaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.tail = p("body", "tail");
		this.tailMid = p("body", "tail", "tail_mid");
		this.tailTip = p("body", "tail", "tail_mid", "tail_tip");
		this.head = p("head");
		this.fish = p("head", "fish");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float bocaArriba = s.valor[1], nadando = s.valor[2];
		this.fish.visible = s.valor[3] > 0.5F;
		cabezaCria(this.head, s, 1.35F);

		// en tierra: galope ondulante, el lomo se arquea
		float tierra = 1 - nadando;
		andar(pos, vel, 1.0F * tierra, 1.1F, rf, lf, rh, lh);
		this.body.xRot += Mth.sin(pos * 1.1F) * 0.08F * vel * tierra;
		mirar(this.head, s, 30, 40);

		// la cola ondula siempre; nadando, todo el cuerpo hace de aleta
		float ola = Mth.sin(t * (0.2F + nadando * 0.25F) + pos * 0.6F);
		this.tail.xRot += ola * 0.15F * (0.4F + nadando);
		this.tailMid.xRot += Mth.sin(t * 0.3F + pos * 0.6F - 1F) * 0.2F * (0.4F + nadando);
		this.tailTip.xRot += Mth.sin(t * 0.3F + pos * 0.6F - 2F) * 0.25F * (0.4F + nadando);
		if (nadando > 0) {
			float remo = Mth.sin(t * 0.6F) * 0.9F * nadando;
			this.rf.xRot += remo; this.lf.xRot -= remo;
			this.rh.xRot += 1.2F * nadando + remo * 0.5F; this.lh.xRot += 1.2F * nadando - remo * 0.5F;
			this.body.xRot += ola * 0.05F * nadando;
		}

		// flotando boca arriba: gira todo el animal sobre su eje
		if (bocaArriba > 0) {
			float giro = Mth.PI * bocaArriba;
			for (ModelPart m : new ModelPart[] { body, head, rf, lf, rh, lh }) {
				m.zRot += giro;
			}
			// patas hacia el cielo, recolocadas al otro lado
			for (ModelPart m : new ModelPart[] { rf, lf, rh, lh }) {
				m.y -= 5.0F * bocaArriba;
				m.xRot += Mth.sin(t * 0.1F) * 0.2F * bocaArriba;
			}
			this.head.y -= 1.0F * bocaArriba;
			this.head.xRot -= 0.4F * bocaArriba;
		}

		// comer el pez sentada, con la cabeza gacha y masticando
		float c = progreso(s.especial[Nutria.ESP_COMER], t, 50);
		if (c >= 0) {
			float e = entrada(c);
			this.body.xRot -= 0.5F * e;
			this.body.y += 0.5F * e;
			this.head.y -= 2.5F * e;
			this.head.xRot += (0.5F + Mth.sin(t * 1.4F) * 0.15F) * e;
			this.rf.xRot -= 1.2F * e; this.lf.xRot -= 1.2F * e;
			this.rf.y -= 2F * e; this.lf.y -= 2F * e;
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
			case Nutria.ERGUIRSE -> {
				body.xRot += (-0.5F) * e;
				body.y += (0.5F) * e;
				head.y += (-2.5F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.8F)) * e;
				rf.xRot += (-1.2F) * e;
				lf.xRot += (-1.2F) * e;
				rf.y += (-2F) * e;
				lf.y += (-2F) * e;
			}
			case Nutria.LIMPIARSE -> {
				body.xRot += (-0.5F) * e;
				body.y += (0.5F) * e;
				head.y += (-2.5F) * e;
				head.xRot += (0.3F) * e;
				rf.xRot += (-1.6F + 0.25F * Mth.sin(t * 2.2F)) * e;
				lf.xRot += (-1.6F + 0.25F * Mth.sin(t * 2.2F + 1.5F)) * e;
				rf.y += (-2F) * e;
				lf.y += (-2F) * e;
			}
			case Nutria.RASCARSE -> {
				body.zRot += (0.2F) * e;
				head.zRot += (0.3F) * e;
				rh.xRot += (-0.9F + 0.4F * Mth.sin(t * 3F)) * e;
			}
			case Nutria.REVOLCARSE -> {
				body.zRot += (0.6F * Mth.sin(t * 0.7F)) * e;
				head.zRot += (0.5F * Mth.sin(t * 0.7F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 0.7F)) * e;
			}
			case Nutria.OLFATEAR -> {
				head.xRot += (-0.15F + 0.1F * Mth.sin(t * 3F)) * e;
				head.yRot += (0.4F * Mth.sin(t * 0.9F)) * e;
			}
			case Nutria.SALTITOS -> {
				body.y += (1.2F * Mth.sin(t * 0.9F)) * e;
				head.y += (1.2F * Mth.sin(t * 0.9F)) * e;
				tail.xRot += (0.3F * Mth.sin(t * 0.9F)) * e;
				tailTip.xRot += (0.4F * Mth.sin(t * 0.9F + -1F)) * e;
			}
			default -> {}
		}
	}
}
