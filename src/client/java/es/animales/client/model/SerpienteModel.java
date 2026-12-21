package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Serpiente;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class SerpienteModel extends AnimalModel {
	private final ModelPart body, head, jaw, tongue, rattle, mid, rear;
	private final ModelPart[] seg = new ModelPart[9];

	public SerpienteModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.head = p("head");
		this.jaw = p("head", "jaw");
		this.tongue = p("head", "tongue");
		ModelPart m = p("body");
		for (int i = 0; i < 9; i++) {
			m = m.getChild("seg" + i);
			this.seg[i] = m;
		}
		this.rattle = m.getChild("rattle");
		this.mid = this.seg[3]; this.rear = this.seg[6];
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
		for (int i = 0; i < 9; i++) {
			this.seg[i].yRot += Mth.sin(t * 0.25F + pos * 1.2F - i * 0.7F) * ola * (1 - enroscada);
		}
		// lengua que entra y sale
		this.tongue.visible = Mth.sin(t * 0.35F) > 0.6F;
		this.tongue.yRot = Mth.sin(t * 2.5F) * 0.2F;

		// enroscada avisando: el cuerpo se enrolla, la cabeza se alza en S y el cascabel vibra
		if (enroscada > 0) {
			for (int i = 0; i < 9; i++) {
				this.seg[i].yRot += 0.75F * enroscada;
			}
			this.head.y -= 4.0F * enroscada;
			this.head.z += 4.0F * enroscada;
			this.head.xRot -= 0.3F * enroscada;
			this.rattle.xRot -= 1.4F * enroscada;
			this.rattle.yRot += Mth.sin(t * 6F) * 0.3F * enroscada;
			this.seg[8].xRot -= 0.5F * enroscada;
		}
		// mordisco relámpago hacia delante
		float a = progreso(s.ataque, t, 6);
		if (a >= 0) {
			float c = campana(a);
			this.head.z -= 4.0F * c;
			this.head.y += 1.5F * c;
			this.head.xRot += 0.3F * c;
			this.jaw.xRot += 1.0F * c;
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
			case Serpiente.ERGUIRSE -> {
				head.y += (-3.2F) * e;
				head.xRot += (-0.25F) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.8F)) * e;
				mid.xRot += (-0.1F) * e;
			}
			case Serpiente.CASCABELEAR -> {
				rattle.xRot += (-1.2F) * e;
				rattle.yRot += (0.35F * Mth.sin(t * 6F)) * e;
				rear.xRot += (-0.35F) * e;
				rear.yRot += (0.15F * Mth.sin(t * 6F)) * e;
			}
			case Serpiente.OTEAR -> {
				head.y += (-1.6F) * e;
				head.yRot += (0.9F * Mth.sin(t * 1.3F)) * e;
				mid.yRot += (0.2F * Mth.sin(t * 1.3F + 1F)) * e;
			}
			case Serpiente.BOSTEZAR -> {
				jaw.xRot += (0.55F + 0.06F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.15F) * e;
				head.y += (-1F) * e;
			}
			case Serpiente.ONDULAR -> {
				mid.yRot += (0.45F * Mth.sin(t * 1F)) * e;
				rear.yRot += (0.6F * Mth.sin(t * 1F + -1F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 1F + 1F)) * e;
			}
			default -> {}
		}
	}
}
