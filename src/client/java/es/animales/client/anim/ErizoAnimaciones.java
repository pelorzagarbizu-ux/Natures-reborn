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

	private static AnimationChannel escala(Keyframe... k) {
		return new AnimationChannel(AnimationChannel.Targets.SCALE, k);
	}

	private static Keyframe tam(float t, float x, float y, float z) {
		return new Keyframe(t, KeyframeAnimations.scaleVec(x, y, z), AnimationChannel.Interpolations.CATMULLROM);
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

	/** Olfatear: hocico arriba y a los lados, moviéndolo muy deprisa. */
	public static final AnimationDefinition OLFATEAR = AnimationDefinition.Builder.withLength(2.4F)
		.looping()
		.addAnimation("head", rotacion(
			rot(0F, 0, 0, 0), rot(0.3F, -18, -15, 0), rot(0.8F, -20, -22, 0), rot(1.2F, 14, 0, 0),
			rot(1.6F, -14, 22, 0), rot(2.0F, -16, 14, 0), rot(2.4F, 0, 0, 0)))
		.addAnimation("hocico", posicion(
			pos(0F, 0, 0, 0), pos(0.1F, 0, 0.4F, 0), pos(0.2F, 0, 0, 0), pos(0.3F, 0, 0.4F, 0), pos(0.4F, 0, 0, 0),
			pos(0.8F, 0, 0, 0), pos(0.9F, 0.25F, 0.3F, 0), pos(1.0F, -0.25F, 0, 0), pos(1.1F, 0.25F, 0.3F, 0), pos(1.2F, 0, 0, 0),
			pos(1.7F, 0, 0.4F, 0), pos(1.8F, 0, 0, 0), pos(1.9F, 0, 0.4F, 0), pos(2.0F, 0, 0, 0), pos(2.4F, 0, 0, 0)))
		.build();

	/** Escarbar buscando gusanos: hocico en el suelo, culo arriba y las manitas rascando por turnos. */
	public static final AnimationDefinition ESCARBAR = AnimationDefinition.Builder.withLength(0.6F)
		.looping()
		.addAnimation("body", rotacion(rot(0F, 14, 0, 2), rot(0.3F, 14, 0, -2), rot(0.6F, 14, 0, 2)))
		.addAnimation("head", rotacion(rot(0F, 22, -8, 0), rot(0.15F, 28, 0, 0), rot(0.3F, 22, 8, 0), rot(0.45F, 28, 0, 0), rot(0.6F, 22, -8, 0)))
		.addAnimation("hocico", posicion(pos(0F, 0, 0, 0), pos(0.15F, 0.3F, 0, 0), pos(0.3F, 0, 0, 0), pos(0.45F, -0.3F, 0, 0), pos(0.6F, 0, 0, 0)))
		.addAnimation("right_front_leg", rotacion(rot(0F, -55, 0, 0), rot(0.3F, 35, 0, 0), rot(0.6F, -55, 0, 0)))
		.addAnimation("left_front_leg", rotacion(rot(0F, 35, 0, 0), rot(0.3F, -55, 0, 0), rot(0.6F, 35, 0, 0)))
		.build();

	/** Untarse saliva: se retuerce, gira la cabeza hacia el lomo y se lame las púas; un lado y luego el otro. */
	public static final AnimationDefinition UNTARSE = AnimationDefinition.Builder.withLength(2.5F)
		.looping()
		.addAnimation("body", rotacion(rot(0F, 0, 0, 0), rot(0.4F, 0, 14, -10), rot(1.1F, 0, 14, -10), rot(1.6F, 0, -14, 10), rot(2.2F, 0, -14, 10), rot(2.5F, 0, 0, 0)))
		.addAnimation("head", rotacion(
			rot(0F, 0, 0, 0), rot(0.4F, -15, 80, 20), rot(0.55F, -28, 92, 25), rot(0.7F, -12, 82, 20), rot(0.85F, -28, 92, 25), rot(1.1F, -12, 82, 20),
			rot(1.6F, -15, -80, -20), rot(1.75F, -28, -92, -25), rot(1.9F, -12, -82, -20), rot(2.05F, -28, -92, -25), rot(2.2F, -12, -82, -20), rot(2.5F, 0, 0, 0)))
		.addAnimation("lengua", escala(tam(0F, 1, 1, 0.3F), tam(0.55F, 1, 1, 1.3F), tam(0.7F, 1, 1, 0.5F), tam(0.85F, 1, 1, 1.3F),
			tam(1.1F, 1, 1, 0.3F), tam(1.75F, 1, 1, 1.3F), tam(1.9F, 1, 1, 0.5F), tam(2.05F, 1, 1, 1.3F), tam(2.5F, 1, 1, 0.3F)))
		.build();

	/** Resoplar: agacha la cabeza, eriza las púas y da empujoncitos hacia delante. */
	public static final AnimationDefinition RESOPLAR = AnimationDefinition.Builder.withLength(0.5F)
		.looping()
		.addAnimation("head", rotacion(rot(0F, 26, 0, 0), rot(0.5F, 26, 0, 0)))
		.addAnimation("head", posicion(pos(0F, 0, -0.6F, 1), pos(0.5F, 0, -0.6F, 1)))
		.addAnimation("spines", escala(tam(0F, 1.12F, 1.25F, 1.05F), tam(0.15F, 1.2F, 1.4F, 1.08F), tam(0.5F, 1.12F, 1.25F, 1.05F)))
		.addAnimation("body", posicion(pos(0F, 0, 0, 0), pos(0.1F, 0, 1.2F, -1.2F), pos(0.2F, 0, 0, 0), pos(0.5F, 0, 0, 0)))
		.addAnimation("hocico", posicion(pos(0F, 0, 0, 0), pos(0.1F, 0, 0.4F, 0), pos(0.25F, 0, 0, 0), pos(0.5F, 0, 0, 0)))
		.build();

	/** Dormir: la bola sube y baja despacio y el morrito tiembla de vez en cuando. */
	public static final AnimationDefinition DORMIR = AnimationDefinition.Builder.withLength(4F)
		.looping()
		.addAnimation("ball", escala(tam(0F, 1, 0.9F, 1), tam(2F, 1.04F, 0.96F, 1.04F), tam(4F, 1, 0.9F, 1)))
		.addAnimation("morrito", posicion(pos(0F, 0, 0, 0), pos(2.8F, 0, 0, 0), pos(2.9F, 0, 0.3F, 0), pos(3.0F, 0, 0, 0), pos(3.1F, 0, 0.3F, 0), pos(3.2F, 0, 0, 0), pos(4F, 0, 0, 0)))
		.build();

	/** Hacerse bola: la bola aparece inflándose con un pequeño rebote. */
	public static final AnimationDefinition ENROLLAR = AnimationDefinition.Builder.withLength(0.35F)
		.addAnimation("ball", rotacion(rot(0F, -60, 0, 0), rot(0.2F, 12, 0, 0), rot(0.35F, 0, 0, 0)))
		.addAnimation("ball", posicion(pos(0F, 0, 2.5F, 0), pos(0.15F, 0, -1.5F, 0), pos(0.35F, 0, 0, 0)))
		.build();
}
