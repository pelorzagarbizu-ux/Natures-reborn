package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class TortugaGiganteModel extends AnimalModel {
	private final ModelPart shell, neck, head, jaw, tail, rf, lf, rh, lh;

	public TortugaGiganteModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.shell = p("shell");
		this.neck = p("neck");
		this.head = p("neck", "head");
		this.jaw = p("neck", "head", "jaw");
		this.tail = p("tail");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float esc = s.valor[1];
		cabezaCria(this.neck, s, 1.3F);

		// pasos lentísimos y pesados; el caparazón se balancea
		andar(pos, vel, 0.6F, 0.45F, rf, lf, rh, lh);
		this.shell.zRot += Mth.sin(pos * 0.45F) * 0.05F * vel;
		this.shell.y -= Mth.abs(Mth.sin(pos * 0.45F)) * 0.4F * vel;
		this.neck.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD * 0.6F;
		this.head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;
		// el cuello se estira y encoge despacio, mastica de vez en cuando
		this.neck.z -= (Mth.sin(t * 0.03F) * 0.5F + 0.5F) * 0.8F;
		this.jaw.xRot += Mth.sin(t * 0.04F) > 0.8F ? Mth.abs(Mth.sin(t * 0.8F)) * 0.25F : 0;

		// escondida: todo dentro del caparazón, que baja hasta el suelo
		if (esc > 0) {
			this.neck.z += 6.0F * esc;
			this.neck.y += 1.0F * esc;
			this.neck.visible = esc < 0.85F;
			this.shell.y += 4.5F * esc;
			this.tail.visible = esc < 0.5F;
			for (ModelPart m : new ModelPart[] { rf, lf, rh, lh }) {
				m.yScale = 1.0F - 0.85F * esc;
				m.y += 4.0F * esc;
			}
		} else {
			this.neck.visible = true;
			this.tail.visible = true;
		}
	}
}
