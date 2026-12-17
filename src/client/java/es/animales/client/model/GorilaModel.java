package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Gorila;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Gorila: anda sobre los nudillos; se yergue y se golpea el pecho; come sentado. */
public class GorilaModel extends AnimalModel {
	private final ModelPart body, head, ra, la, rl, ll;

	public GorilaModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); ra = p("right_arm"); la = p("left_arm"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		float a1 = Mth.cos(pos * 0.7F) * 0.7F * vel;
		ra.xRot += a1; ll.xRot += a1; la.xRot -= a1; rl.xRot -= a1;
		body.zRot += Mth.sin(pos * 0.7F) * 0.05F * vel;
		head.zRot -= Mth.sin(pos * 0.7F) * 0.04F * vel;
		mirar(head, s, 25, 40);
		head.yRot += Mth.sin(t * 0.05F) * 0.1F;
		float pe = progreso(s.especial[Gorila.ESP_PECHO], t, 40);
		if (pe >= 0) {   // de pie golpeándose el pecho con los puños alternos
			float k = entrada(pe);
			erguir(k);
			float g = Mth.sin(t * 1.6F);
			ra.yScale = la.yScale = 1.0F - 0.3F * k;
			ra.xRot += (-1.0F + Math.max(0, g) * 0.6F) * k; la.xRot += (-1.0F + Math.max(0, -g) * 0.6F) * k;
			ra.zRot -= 0.4F * k; la.zRot += 0.4F * k;
		}
		float co = progreso(s.especial[Gorila.ESP_COMER], t, 80);
		if (co >= 0) {   // sentado llevándose comida a la boca
			float k = entrada(co);
			sentar(k);
			ra.xRot -= (1.7F + Mth.sin(t * 0.3F) * 0.25F) * k; ra.zRot -= 0.3F * k;
			ra.yScale = 1.0F - 0.3F * k;
			la.xRot -= 0.55F * k;
			head.xRot += Mth.sin(t * 0.6F) * 0.1F * k;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {   // golpe con los dos brazos desde arriba
			float c = campana(a);
			ra.xRot -= 2.4F * c; la.xRot -= 2.4F * c; ra.y -= 3F * c; la.y -= 3F * c; body.xRot -= 0.2F * c;
		}
	}

	/** Se pone en dos patas: el cuerpo sube el pecho y la cabeza y los brazos lo siguen. */
	private void erguir(final float k) {
		body.xRot -= 0.8F * k;
		seguir(head, body); seguir(ra, body); seguir(la, body);
	}

	/** Sentado en el suelo, con las piernas por delante. */
	private void sentar(final float k) {
		body.xRot -= 0.55F * k; body.y += 5.0F * k;
		seguir(head, body); seguir(ra, body); seguir(la, body);
		rl.y += 7.0F * k; ll.y += 7.0F * k;
		rl.z -= 5.0F * k; ll.z -= 5.0F * k;
		rl.xRot -= 1.5F * k; ll.xRot -= 1.5F * k;
		rl.yRot += 0.3F * k; ll.yRot -= 0.3F * k;
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.xRot *= 1 - e * 0.7F;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Gorila.ASEO -> {   // sentado, se levanta un brazo y lo va repasando con la otra mano
				sentar(e);
				la.xRot -= 0.85F * e; la.zRot += 0.55F * e; la.yScale = 1.0F - 0.3F * e;
				ra.xRot -= (1.1F + Mth.sin(t * 1.1F) * 0.08F) * e; ra.zRot -= (0.65F + Mth.sin(t * 0.7F) * 0.08F) * e;
				ra.yScale = 1.0F - 0.3F * e;
				head.xRot += 0.25F * e; head.yRot += 0.45F * e;
			}
			case Gorila.NIDO -> {   // sentado, arranca ramas a los lados y se las va acercando para hacerse la cama
				sentar(e);
				float v = Mth.sin(t * 0.25F);
				ra.xRot -= (0.6F + Math.max(0, v) * 0.5F) * e; la.xRot -= (0.6F + Math.max(0, -v) * 0.5F) * e;
				ra.zRot += Math.max(0, v) * 0.5F * e; la.zRot -= Math.max(0, -v) * 0.5F * e;
				ra.yScale = la.yScale = 1.0F - 0.15F * e;
				head.xRot += 0.3F * e; head.yRot += v * 0.4F * e;
			}
			case Gorila.SIESTA -> {   // tumbado boca abajo con la cabeza sobre los brazos
				body.xRot += 0.31F * e; body.y += 6.0F * e;
				body.yScale *= 1.0F + Mth.sin(t * 0.07F) * 0.035F * e;
				head.y += 14.0F * e; head.z -= 1.5F * e;
				ra.y += 17.0F * e; la.y += 17.0F * e; ra.z -= 1.0F * e; la.z -= 1.0F * e;
				ra.xRot -= 1.5F * e; la.xRot -= 1.5F * e;
				ra.yRot -= 0.4F * e; la.yRot += 0.4F * e;
				ra.yScale = la.yScale = 1.0F - 0.35F * e;
				rl.y += 7.0F * e; ll.y += 7.0F * e;
				rl.xRot += 1.5F * e; ll.xRot += 1.5F * e;
			}
			case Gorila.OTEAR -> {   // se pone de pie y mira a su alrededor
				erguir(e);
				ra.zRot += 0.15F * e; la.zRot -= 0.15F * e;
				ra.yScale = la.yScale = 1.0F - 0.15F * e;
				head.yRot += Mth.sin(t * 0.09F) * 0.8F * e;
			}
			default -> {}
		}
	}
}
