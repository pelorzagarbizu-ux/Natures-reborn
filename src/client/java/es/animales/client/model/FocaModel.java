package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Foca;
import es.animales.entity.Foca;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class FocaModel extends AnimalModel {
	private final ModelPart body, rear, back, tail, rFlip, lFlip, head;

	public FocaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.rear = p("body", "rear");
		this.back = this.rear;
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

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Foca.LADRAR -> {
				body.xRot += (-0.45F) * e;
				head.xRot += (-0.35F + 0.18F * Mth.sin(t * 2.6F)) * e;
				rFlip.xRot += (-0.3F) * e;
				lFlip.xRot += (-0.3F) * e;
			}
			case Foca.RASCARSE -> {
				body.xRot += (-0.35F) * e;
				head.zRot += (0.25F) * e;
				head.xRot += (-0.1F) * e;
				lFlip.xRot += (-2F + 0.3F * Mth.sin(t * 2F)) * e;
				lFlip.zRot += (-0.5F) * e;
			}
			case Foca.OLFATEAR -> {
				head.xRot += (-0.25F + 0.1F * Mth.sin(t * 2.8F)) * e;
				head.yRot += (0.4F * Mth.sin(t * 0.8F)) * e;
			}
			case Foca.REVOLCARSE -> {
				body.zRot += (0.7F * Mth.sin(t * 0.5F)) * e;
				head.zRot += (0.4F * Mth.sin(t * 0.5F + 0.5F)) * e;
				rFlip.zRot += (0.5F * Mth.sin(t * 1F)) * e;
				lFlip.zRot += (-0.5F * Mth.sin(t * 1F)) * e;
			}
			case Foca.MENEAR_COLA -> {
				back.yRot += (0.4F * Mth.sin(t * 1.2F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 1.2F + -0.8F)) * e;
				tail.xRot += (0.3F) * e;
				back.xRot += (-0.15F) * e;
			}
			case Foca.ESTIRARSE -> {
				body.xRot += (0.18F) * e;
				head.xRot += (0.3F) * e;
				back.xRot += (-0.3F) * e;
				rFlip.xRot += (-1.1F) * e;
				lFlip.xRot += (-1.1F) * e;
				tail.xRot += (0.1F * Mth.sin(t * 1F)) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
