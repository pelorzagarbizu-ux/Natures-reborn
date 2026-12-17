package es.animales.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class ErizoRenderState extends LivingEntityRenderState {
	public boolean bola;
	public boolean sentado;
	public final AnimationState enrollarAnimationState = new AnimationState();
	public int variante;
	public final AnimationState olfatearAnimationState = new AnimationState();
	public final AnimationState escarbarAnimationState = new AnimationState();
	public final AnimationState untarseAnimationState = new AnimationState();
	public final AnimationState resoplarAnimationState = new AnimationState();
	public final AnimationState dormirAnimationState = new AnimationState();
}
