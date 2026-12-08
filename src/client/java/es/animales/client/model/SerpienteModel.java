package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class SerpienteModel extends AnimalModel {
	private final ModelPart head, tongue, rattle;
	private final ModelPart[] seg = new ModelPart[6];

	public SerpienteModel(final ModelPart root) {
		super(root);
		this.head = p("head");
		this.tongue = p("head", "tongue");
		ModelPart m = p("body");
		for (int i = 0; i < 6; i++) {
			m = m.getChild("seg" + i);
			this.seg[i] = m;
		}
		this.rattle = m.getChild("rattle");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float enroscada = s.valor[1];
		cabezaCria(this.head, s, 1.3F);
		this.head.yRot += Mth.clamp(s.yRot, -50, 50) * Mth.DEG_TO_RAD;

		// reptar: una onda recorre el cuerpo de la cabeza a la cola
		float ola = 0.35F + vel * 0.6F;
		for (int i = 0; i < 6; i++) {
			this.seg[i].yRot += Mth.sin(t * 0.25F + pos * 1.2F - i * 0.9F) * ola * (1 - enroscada);
		}
		// lengua que entra y sale
		this.tongue.visible = Mth.sin(t * 0.35F) > 0.6F;
		this.tongue.yRot = Mth.sin(t * 2.5F) * 0.2F;

		// enroscada avisando: el cuerpo se enrolla, la cabeza se alza en S y el cascabel vibra
		if (enroscada > 0) {
			for (int i = 0; i < 6; i++) {
				this.seg[i].yRot += 1.0F * enroscada;
			}
			this.head.y -= 4.0F * enroscada;
			this.head.z += 4.0F * enroscada;
			this.head.xRot -= 0.3F * enroscada;
			this.rattle.xRot -= 1.4F * enroscada;
			this.rattle.yRot += Mth.sin(t * 6F) * 0.3F * enroscada;
			this.seg[5].xRot -= 0.5F * enroscada;
		}
		// mordisco relámpago hacia delante
		float a = progreso(s.ataque, t, 6);
		if (a >= 0) {
			float c = campana(a);
			this.head.z -= 4.0F * c;
			this.head.y += 1.5F * c;
			this.head.xRot += 0.3F * c;
		}
	}
}
