package es.animales.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class ErizoRenderState extends LivingEntityRenderState {
	public boolean bola;
	public boolean sentado;
	public final AnimationState enrollarAnimationState = new AnimationState();
	public final AnimationState olisquearAnimationState = new AnimationState();
}
