package es.animales.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class AnimalRenderState extends LivingEntityRenderState {
	public final AnimationState ataque = new AnimationState();
	public final AnimationState[] especial = { new AnimationState(), new AnimationState(), new AnimationState() };
	public final float[] valor = new float[4];
	/** Acción propia en curso (0 ninguna), cuánto pesa la postura (0..1) y ticks desde que empezó. */
	public int accion;
	public float pesoAccion, edadAccion;
	/** La acción sigue en marcha (false mientras se desvanece). */
	public boolean accionViva;
	public boolean agresivo;
	public int variante;
	public int tinte = -1;
	public boolean sentado;
	public boolean subido;
	public boolean macho;
	/** La hora del mundo en ticks, igual para todos: las luciérnagas se guían por ella. */
	public float hora;
	public int brazo;   // el que le falta a la estrella de mar (1 a 5)
	/** Número propio de cada animal, para que no hagan todos lo mismo a la vez. */
	public int semilla;
	/** Velocidad vertical y horizontal (bloques por tick). */
	public float velY, velH;
	public boolean enSuelo = true;
	/** Nada en el agua (sin tocar el fondo) y lo deprisa que va (0..1). */
	public boolean nadando;
	public float nadoVel;
	/** Cuánto se ladea al girar en vuelo. */
	public float ladeo;
	/** 1 justo al recibir un golpe, baja a 0. */
	public float golpe;
}
