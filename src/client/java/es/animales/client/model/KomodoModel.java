package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Komodo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class KomodoModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, neck, head, jaw, tongue, rf, lf, rh, lh;

	public KomodoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.tailTip = p("body", "tail", "tail_tip");
		this.neck = p("neck"); this.head = p("neck", "head"); this.jaw = p("neck", "head", "jaw"); this.tongue = p("neck", "head", "tongue");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.neck, s, 1.3F);

		// paso de reptil: el cuerpo se dobla en S y las patas giran hacia los lados
		float ola = Mth.sin(pos * 0.7F) * vel;
		this.body.yRot += ola * 0.2F;
		this.neck.yRot -= ola * 0.25F;
		this.tail.yRot -= ola * 0.35F + Mth.sin(t * 0.05F) * 0.08F;
		this.tailTip.yRot -= ola * 0.4F + Mth.sin(t * 0.05F - 1F) * 0.12F;
		this.rf.yRot += ola * 0.9F; this.lh.yRot += ola * 0.9F;
		this.lf.yRot += ola * 0.9F; this.rh.yRot += ola * 0.9F;
		this.rf.xRot += Mth.abs(ola) * -0.4F; this.lf.xRot += Mth.abs(ola) * -0.4F;
		this.neck.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD;
		this.head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;

		// lengua bífida que sale a "probar" el aire, más a menudo si está agresivo
		float frec = s.agresivo ? 0.5F : 0.25F;
		this.tongue.visible = Mth.sin(t * frec) > 0.5F;
		this.tongue.zScale = 0.7F + Mth.abs(Mth.sin(t * 2.0F)) * 0.6F;
		this.jaw.xRot += this.tongue.visible ? 0.08F : 0;

		// mordisco: cabeza adelante con la boca muy abierta
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.neck.z -= 2.0F * c;
			this.jaw.xRot += 0.8F * c;
			this.head.xRot -= 0.25F * c;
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
			case Komodo.OLFATEAR -> {
				neck.xRot += (0.2F + 0.06F * Mth.sin(t * 1.1F)) * e;
				neck.yRot += (0.5F * Mth.sin(t * 0.7F)) * e;
				head.xRot += (0.1F + 0.1F * Mth.sin(t * 1.5F)) * e;
				body.yRot += (0.05F * Mth.sin(t * 0.7F)) * e;
			}
			case Komodo.ASOLEARSE -> {
				body.y += (1.2F) * e;
				neck.xRot += (-0.15F) * e;
				head.xRot += (-0.1F) * e;
				tail.yRot += (0.1F * Mth.sin(t * 0.4F)) * e;
			}
			case Komodo.BOSTEZAR -> {
				jaw.xRot += (0.45F + 0.08F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.15F) * e;
				neck.xRot += (-0.1F) * e;
			}
			case Komodo.ERGUIRSE -> {
				body.xRot += (-0.28F) * e;
				neck.xRot += (-0.35F) * e;
				head.xRot += (0.2F) * e;
				rf.xRot += (-0.4F) * e;
				lf.xRot += (-0.4F) * e;
				tail.xRot += (0.15F) * e;
			}
			case Komodo.ZARANDEAR -> {
				head.yRot += (0.7F * Mth.sin(t * 5F)) * e;
				neck.yRot += (0.3F * Mth.sin(t * 5F)) * e;
				neck.xRot += (0.25F) * e;
				jaw.xRot += (0.2F) * e;
			}
			case Komodo.BARRER_COLA -> {
				tail.yRot += (0.5F * Mth.sin(t * 1.1F)) * e;
				tailTip.yRot += (0.7F * Mth.sin(t * 1.1F + -1.2F)) * e;
				body.yRot += (0.07F * Mth.sin(t * 1.1F)) * e;
			}
			default -> {}
		}
	}
}
