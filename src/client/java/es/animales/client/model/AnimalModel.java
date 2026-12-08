package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Utilidades de animación comunes. Cada animal hereda y escribe sus propias poses. */
public abstract class AnimalModel extends EntityModel<AnimalRenderState> {
	protected final ModelPart raiz;

	protected AnimalModel(final ModelPart root) {
		super(root);
		this.raiz = root;
	}

	protected ModelPart p(final String... ruta) {
		ModelPart m = this.raiz;
		for (String n : ruta) {
			m = m.getChild(n);
		}
		return m;
	}

	/** Como p(), pero devuelve null si la parte no existe en este modelo. */
	protected ModelPart op(final String... ruta) {
		try {
			return this.p(ruta);
		} catch (java.util.NoSuchElementException e) {
			return null;
		}
	}

	/** Las crías tienen la cabeza proporcionalmente más grande. */
	protected static void cabezaCria(final ModelPart cabeza, final AnimalRenderState s, final float factor) {
		if (s.isBaby) {
			cabeza.xScale = factor;
			cabeza.yScale = factor;
			cabeza.zScale = factor;
		}
	}

	/** Gira la cabeza hacia donde mira el animal, con límites. */
	protected static void mirar(final ModelPart cabeza, final AnimalRenderState s, final float maxArriba, final float maxLado) {
		cabeza.xRot += Mth.clamp(s.xRot, -maxArriba, maxArriba) * Mth.DEG_TO_RAD;
		cabeza.yRot += Mth.clamp(s.yRot, -maxLado, maxLado) * Mth.DEG_TO_RAD;
	}

	/** Paso de cuadrúpedo: patas en diagonal. */
	protected static void andar(final float pos, final float vel, final float amp, final float ritmo,
			final ModelPart delDer, final ModelPart delIzq, final ModelPart trasDer, final ModelPart trasIzq) {
		float a = Mth.cos(pos * ritmo) * amp * vel;
		delDer.xRot += a;
		trasIzq.xRot += a;
		delIzq.xRot -= a;
		trasDer.xRot -= a;
	}

	/** Progreso (0..1) de una animación especial ya lanzada, o -1 si no está activa. */
	protected static float progreso(final net.minecraft.world.entity.AnimationState a, final float edad, final float duracionTicks) {
		if (!a.isStarted()) {
			return -1.0F;
		}
		float t = a.getTimeInMillis(edad) / 50.0F / duracionTicks;
		return t > 1.0F ? -1.0F : t;
	}

	/** Curva de ida y vuelta 0 → 1 → 0. */
	protected static float campana(final float t) {
		return t < 0 ? 0 : Mth.sin(t * Mth.PI);
	}

	/** Entra y sale suavemente al principio y al final de una animación (0..1). */
	protected static float entrada(final float t) {
		return t < 0 ? 0 : Mth.clamp(Math.min(t, 1 - t) * 6F, 0F, 1F);
	}

	protected static float onda(final float t, final float frec) {
		return Mth.sin(t * frec);
	}
}
