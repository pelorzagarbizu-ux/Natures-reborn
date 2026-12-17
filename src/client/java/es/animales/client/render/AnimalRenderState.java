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
	/** Número propio de cada animal, para que no hagan todos lo mismo a la vez. */
	public int semilla;
	/** Velocidad vertical y horizontal (bloques por tick). */
	public float velY, velH;
	public boolean enSuelo = true;
	/** 1 justo al recibir un golpe, baja a 0. */
	public float golpe;
}
