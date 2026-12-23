package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Bichos con patas de tres piezas: al andar, las patas van en ola, cada una levantándose cuando le toca. */
public abstract class ArtropodoModel extends AnimadoModel {
	/** Una pata: cadera, muslo y caña; lado 1 izquierda, -1 derecha. */
	protected record Zanca(ModelPart leg, ModelPart fem, ModelPart tib, float lado, float turno) {}

	protected final List<Zanca> zancas = new ArrayList<>();
	private final ModelPart antenaR, antenaL;
	/** Píxeles que avanza en un ciclo completo de patas. */
	protected float zancada = 5F, abre = 0.38F;

	protected ArtropodoModel(final ModelPart root, final String id) {
		super(root, id);
		for (int k = 0; this.body.hasChild("leg_l" + k); k++) {
			this.zancas.add(zanca(this.body, "l" + k, 1F, 0.29F * k));
			this.zancas.add(zanca(this.body, "r" + k, -1F, 0.29F * k + 0.5F));
		}
		this.antenaR = this.head.hasChild("right_antenna") ? this.head.getChild("right_antenna") : null;
		this.antenaL = this.head.hasChild("left_antenna") ? this.head.getChild("left_antenna") : null;
		cria = 1.2F; miraArriba = 10F; miraLado = 12F;
	}

	protected static Zanca zanca(final ModelPart de, final String clave, final float lado, final float turno) {
		ModelPart leg = de.getChild("leg_" + clave), fem = leg.getChild("fem_" + clave);
		return new Zanca(leg, fem, fem.getChild("tib_" + clave), lado, turno);
	}

	/** Mueve una pata: fase en vueltas, peso de 0 a 1. */
	protected static void paso(final Zanca z, final float fase, final float abre, final float peso) {
		float f = (fase - z.turno) * Mth.TWO_PI, sube = Math.max(0F, Mth.sin(f)) * peso;
		z.leg.yRot -= z.lado * abre * Mth.cos(f) * peso;
		z.fem.zRot -= z.lado * 0.42F * sube;
		z.tib.zRot += z.lado * 0.22F * sube;
	}

	protected float peso(final AnimalRenderState s) {
		return s.nadando ? 0F : Paso.suave(s.walkAnimationSpeed / 0.22F) * (1F - this.vuelo);
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = this.peso(s);
		if (k <= 0.001F) {
			return;
		}
		float fase = s.walkAnimationPos * 4F / this.zancada;
		for (Zanca z : this.zancas) {
			paso(z, fase, this.abre, k);
		}
		this.body.y += Mth.sin(fase * 2F * Mth.TWO_PI) * 0.12F * k;
		this.body.zRot += Mth.sin(fase * Mth.TWO_PI) * 0.02F * k;
		if (this.antenaR != null) {
			this.antenaR.xRot += Mth.sin(s.ageInTicks * 0.45F) * 0.14F * k;
			this.antenaL.xRot += Mth.sin(s.ageInTicks * 0.45F + 2F) * 0.14F * k;
		}
	}
}
