package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Alce;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class AlceModel extends AnimalModel {
	private final ModelPart body, tail, head, rAnt, lAnt, rEar, lEar, rf, lf, rh, lh;

	public AlceModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.head = p("head");
		this.rAnt = p("head", "right_antler"); this.lAnt = p("head", "left_antler");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);
		this.rAnt.visible = !s.isBaby;
		this.lAnt.visible = !s.isBaby;

		// zancadas altas y elásticas de patas largas
		andar(pos, vel, 0.7F, 0.5F, rf, lf, rh, lh);
		this.body.y -= Mth.abs(Mth.cos(pos * 0.5F)) * 0.8F * vel;
		this.head.y -= Mth.abs(Mth.cos(pos * 0.5F)) * 0.8F * vel;
		this.head.xRot += Mth.sin(pos * 0.5F) * 0.06F * vel;
		mirar(this.head, s, 15, 30);
		this.tail.zRot = Mth.sin(t * 0.2F) * 0.2F;
		float oreja = Mth.sin(t * 0.05F) > 0.95F ? Mth.sin(t * 2F) * 0.3F : 0;
		this.rEar.zRot -= oreja; this.lEar.zRot += oreja;

		// carga: cabeza baja con las astas por delante
		if (s.agresivo) {
			this.head.xRot += 0.4F;
			this.head.y += 2.0F;
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {
			float c = campana(a);
			this.head.xRot -= 0.8F * c;
			this.head.yRot += Mth.sin(a * Mth.PI * 2) * 0.3F * c;
		}
		// bramido: cuello estirado hacia arriba
		float b = progreso(s.especial[Alce.ESP_BRAMAR], t, 50);
		if (b >= 0) {
			float e = entrada(b);
			this.head.xRot -= 0.9F * e;
			this.head.y -= 1.5F * e;
			this.head.z -= 1.0F * e;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		this.head.yRot *= 1 - e;
		switch (s.accion) {
			case Alce.CHAPUZON -> {   // mete la cabeza en el agua a por plantas y la saca masticando
				float hondo = Mth.clamp(0.6F + Mth.sin(t * 0.09F) * 1.2F, 0F, 1F);
				this.head.y += 7.0F * hondo * e;
				this.head.xRot += (0.85F * hondo - 0.1F * (1 - hondo)) * e;
				this.head.zRot += Mth.sin(t * 0.8F) * 0.08F * (1 - hondo) * e;
				this.body.xRot += 0.1F * hondo * e;
			}
			case Alce.FROTAR -> {   // restriega las astas contra un tronco
				float v = Mth.sin(t * 0.55F);
				this.head.y += 1.5F * e;
				this.head.xRot += 0.35F * e;
				this.head.yRot += v * 0.45F * e;
				this.head.zRot += v * 0.4F * e;
				this.body.z += Mth.sin(t * 0.28F) * 0.8F * e;
			}
			case Alce.TUMBARSE -> {   // tumbado con las patas dobladas, rumiando
				this.body.y += 14.0F * e;
				this.head.y += 14.0F * e;
				rf.y += 14.0F * e; lf.y += 14.0F * e; rh.y += 14.0F * e; lh.y += 14.0F * e;
				rf.yScale = lf.yScale = rh.yScale = lh.yScale = 1.0F - 0.45F * e;
				rf.xRot -= 1.57F * e; lf.xRot -= 1.57F * e;
				rh.xRot += 1.57F * e; lh.xRot += 1.57F * e;
				this.head.xRot -= 0.15F * e;
				this.head.zRot += Mth.sin(t * 0.35F) * 0.07F * e;
			}
			case Alce.SACUDIRSE -> {   // se sacude entero, de la cabeza a la cola
				float v = Mth.sin(t * 1.7F);
				this.head.zRot += v * 0.55F * e;
				this.body.zRot += Mth.sin(t * 1.7F - 1.0F) * 0.14F * e;
				this.tail.zRot += v * 0.5F * e;
				this.rEar.zRot -= Math.abs(v) * 0.5F * e; this.lEar.zRot += Math.abs(v) * 0.5F * e;
			}
			default -> {}
		}
	}
}
