package es.animales.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class AnimalRenderState extends LivingEntityRenderState {
	public final AnimationState ataque = new AnimationState();
	public final AnimationState[] especial = { new AnimationState(), new AnimationState(), new AnimationState() };
	public final float[] valor = new float[4];
	public boolean agresivo;
	public int variante;
	public int tinte = -1;
	public boolean sentado;
	public boolean subido;
	public boolean macho;
}
