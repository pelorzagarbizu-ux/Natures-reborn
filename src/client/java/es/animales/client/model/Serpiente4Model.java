package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Base de las serpientes largas: el cuerpo serpentea en onda de la cabeza a la cola y la lengua entra y sale. */
public class Serpiente4Model extends AnimalModel {
	protected final ModelPart body, head, tongue;
	protected final ModelPart[] seg;

	public Serpiente4Model(final ModelPart root) {
		super(root);
		body = p("body"); head = p("body", "head"); tongue = p("body", "head", "tongue");
		java.util.List<ModelPart> l = new java.util.ArrayList<>();
		ModelPart m = p("body", "seg0");
		l.add(m);
		for (int i = 1; ; i++) {
			try {
				m = m.getChild("seg" + i);
			} catch (java.util.NoSuchElementException e) {
				break;
			}
			l.add(m);
		}
		seg = l.toArray(new ModelPart[0]);
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, vel = s.walkAnimationSpeed;
		float fase = s.walkAnimationPos * 0.9F + t * 0.04F;
		float amp = 0.12F + vel * 0.35F;
		head.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD - Mth.sin(fase) * amp * 0.5F;
		for (int i = 0; i < seg.length; i++) {
			seg[i].yRot += Mth.sin(fase - i * 0.9F) * amp;
		}
		tongue.visible = Mth.sin(t * 0.35F) > 0.4F;
		tongue.z -= Math.max(0, Mth.sin(t * 1.8F)) * 1.5F;
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			head.z -= 4F * c; head.xRot -= 0.3F * c; head.y -= 1F * c;
		}
		this.extra(s, t);
	}

	protected void extra(final AnimalRenderState s, final float t) {}
}
