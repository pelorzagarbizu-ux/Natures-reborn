package es.animales.client.anim;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public final class ErizoAnimaciones {
	private ErizoAnimaciones() {}

	private static Keyframe rot(float t, float x, float y, float z) {
		return new Keyframe(t, KeyframeAnimations.degreeVec(x, y, z), AnimationChannel.Interpolations.CATMULLROM);
	}

	private static Keyframe pos(float t, float x, float y, float z) {
		return new Keyframe(t, KeyframeAnimations.posVec(x, y, z), AnimationChannel.Interpolations.CATMULLROM);
	}

	private static AnimationChannel rotacion(Keyframe... k) {
		return new AnimationChannel(AnimationChannel.Targets.ROTATION, k);
	}

	private static AnimationChannel posicion(Keyframe... k) {
		return new AnimationChannel(AnimationChannel.Targets.POSITION, k);
	}

	/** Andar: patitas rápidas en diagonal, el cuerpo se balancea y la cabeza cabecea. */
	public static final AnimationDefinition ANDAR = AnimationDefinition.Builder.withLength(0.6F)
		.looping()
		.addAnimation("right_front_leg", rotacion(rot(0F, 35, 0, 0), rot(0.3F, -35, 0, 0), rot(0.6F, 35, 0, 0)))
		.addAnimation("left_hind_leg", rotacion(rot(0F, 35, 0, 0), rot(0.3F, -35, 0, 0), rot(0.6F, 35, 0, 0)))
		.addAnimation("left_front_leg", rotacion(rot(0F, -35, 0, 0), rot(0.3F, 35, 0, 0), rot(0.6F, -35, 0, 0)))
		.addAnimation("right_hind_leg", rotacion(rot(0F, -35, 0, 0), rot(0.3F, 35, 0, 0), rot(0.6F, -35, 0, 0)))
		.addAnimation("body", rotacion(rot(0F, 0, 0, 3), rot(0.15F, 0, 0, 0), rot(0.3F, 0, 0, -3), rot(0.45F, 0, 0, 0), rot(0.6F, 0, 0, 3)))
		.addAnimation("body", posicion(pos(0F, 0, 0, 0), pos(0.15F, 0, -0.4F, 0), pos(0.3F, 0, 0, 0), pos(0.45F, 0, -0.4F, 0), pos(0.6F, 0, 0, 0)))
		.addAnimation("head", rotacion(rot(0F, 4, 0, 0), rot(0.15F, -2, 0, 0), rot(0.3F, 4, 0, 0), rot(0.45F, -2, 0, 0), rot(0.6F, 4, 0, 0)))
		.addAnimation("spines", rotacion(rot(0F, 0, 0, 0), rot(0.15F, 2, 0, 0), rot(0.3F, 0, 0, 0), rot(0.45F, 2, 0, 0), rot(0.6F, 0, 0, 0)))
		.build();

	/** Olisquear: baja el hocico dos veces y mueve la cabeza a los lados. */
	public static final AnimationDefinition OLISQUEAR = AnimationDefinition.Builder.withLength(1.6F)
		.addAnimation("head", rotacion(
			rot(0F, 0, 0, 0), rot(0.2F, 18, 0, 0), rot(0.35F, 10, 0, 0), rot(0.5F, 18, 0, 0),
			rot(0.75F, 12, -20, 0), rot(1.05F, 12, 20, 0), rot(1.35F, 6, 0, 0), rot(1.6F, 0, 0, 0)))
		.addAnimation("head", posicion(pos(0F, 0, 0, 0), pos(0.2F, 0, 0.6F, -0.5F), pos(1.35F, 0, 0.3F, 0), pos(1.6F, 0, 0, 0)))
		.build();

	/** Hacerse bola: la bola aparece inflándose con un pequeño rebote. */
	public static final AnimationDefinition ENROLLAR = AnimationDefinition.Builder.withLength(0.35F)
		.addAnimation("ball", rotacion(rot(0F, -60, 0, 0), rot(0.2F, 12, 0, 0), rot(0.35F, 0, 0, 0)))
		.addAnimation("ball", posicion(pos(0F, 0, 2.5F, 0), pos(0.15F, 0, -1.5F, 0), pos(0.35F, 0, 0, 0)))
		.build();
}
