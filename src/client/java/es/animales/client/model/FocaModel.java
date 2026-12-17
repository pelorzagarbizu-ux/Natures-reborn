package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Foca;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class FocaModel extends AnimalModel {
	private final ModelPart body, rear, tail, rFlip, lFlip, head;

	public FocaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.rear = p("body", "rear");
		this.tail = p("body", "rear", "tail");
		this.rFlip = p("body", "right_flipper");
		this.lFlip = p("body", "left_flipper");
		this.head = p("head");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float tumbada = s.valor[1], agua = s.valor[2];
		cabezaCria(this.head, s, 1.35F);
		mirar(this.head, s, 35, 45);

		// en tierra: avanza a empujones ondulando el cuerpo como una oruga
		float tierra = 1 - agua;
		float empuje = Mth.sin(pos * 0.8F) * vel * tierra;
		this.body.xRot += empuje * 0.2F;
		this.rear.xRot -= empuje * 0.4F;
		this.body.y -= Mth.abs(empuje) * 1.2F;
		this.head.y -= Mth.abs(empuje) * 1.2F;
		this.rFlip.xRot -= empuje * 0.8F;
		this.lFlip.xRot -= empuje * 0.8F;

		// en el agua: ondula la parte trasera y la cola como una sirena, aletas pegadas
		if (agua > 0) {
			float ola = Mth.sin(t * 0.4F + pos * 0.5F);
			this.rear.yRot += ola * 0.35F * agua;
			this.tail.yRot += Mth.sin(t * 0.4F + pos * 0.5F - 1F) * 0.5F * agua;
			this.rFlip.zRot += 0.9F * agua; this.lFlip.zRot -= 0.9F * agua;
			this.rFlip.xRot += 0.8F * agua; this.lFlip.xRot += 0.8F * agua;
		}
		this.tail.xRot += Mth.sin(t * 0.08F) * 0.1F;

		// tomando el sol: tumbada de lado con la cola y la cabeza levantadas
		if (tumbada > 0) {
			this.body.zRot += 1.3F * tumbada;
			this.head.zRot += 1.0F * tumbada;
			this.head.y += 1.5F * tumbada;
			this.head.x += 1.5F * tumbada;
			this.rear.xRot -= 0.3F * tumbada;
			this.lFlip.zRot -= 0.8F * tumbada;
			this.lFlip.xRot += Mth.sin(t * 0.06F) * 0.2F * tumbada;
		}

		// aplaude con las aletas
		float a = progreso(s.especial[Foca.ESP_APLAUDIR], t, 40);
		if (a >= 0) {
			float e = entrada(a);
			float palma = Mth.abs(Mth.sin(t * 1.3F));
			this.body.xRot -= 0.5F * e;
			this.head.y -= 3.0F * e;
			this.head.xRot -= 0.3F * e;
			this.rFlip.xRot -= 1.1F * e; this.lFlip.xRot -= 1.1F * e;
			this.rFlip.zRot -= (0.2F + palma * 0.9F) * e;
			this.lFlip.zRot += (0.2F + palma * 0.9F) * e;
		}
	}
}
