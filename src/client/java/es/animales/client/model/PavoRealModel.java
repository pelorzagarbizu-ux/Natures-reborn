package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.PavoReal;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pavo real: andar cabeceando como las gallinas; el macho abre el abanico en semicírculo y lo hace temblar. */
public class PavoRealModel extends AnimalModel {
	private final ModelPart body, neck, head, crest, train, rw, lw, rl, ll;
	private final ModelPart[] plumas = new ModelPart[9];

	public PavoRealModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); neck = p("neck"); head = p("neck", "head"); crest = p("neck", "head", "crest"); train = p("body", "train");
		rw = p("body", "right_wing"); lw = p("body", "left_wing"); rl = p("right_leg"); ll = p("left_leg");
		for (int i = 0; i < 9; i++) {
			plumas[i] = p("body", "train", "feather_" + i);
		}
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, abierto = s.valor[1];
		boolean hembra = s.variante == 1;
		cabezaCria(neck, s, 1.3F);
		head.yRot += Mth.clamp(s.yRot, -50, 50) * Mth.DEG_TO_RAD;
		rl.xRot += Mth.cos(pos * 1.1F) * 1.0F * vel; ll.xRot -= Mth.cos(pos * 1.1F) * 1.0F * vel;
		neck.z += Mth.cos(pos * 1.1F) * 0.8F * vel;   // cabeceo al andar
		crest.xRot += Mth.sin(t * 0.2F) * 0.05F;
		train.visible = !hembra && !s.isBaby;
		if (abierto > 0 && train.visible) {   // abanico abierto, de pie detrás del cuerpo
			train.xRot -= 1.75F * abierto;
			for (int i = 0; i < 9; i++) {
				plumas[i].yRot += (i - 4) * 0.34F * abierto;
				plumas[i].xRot += Mth.sin(t * 2.5F + i) * 0.03F * abierto;   // temblor
			}
			rw.zRot += 0.3F * abierto; lw.zRot -= 0.3F * abierto; rw.xRot += 0.3F * abierto; lw.xRot += 0.3F * abierto;
			neck.xRot -= 0.15F * abierto;
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case PavoReal.PICOTEAR -> {
				neck.xRot += (1.35F + 0.28F * Mth.sin(t * 0.9F)) * e;
				neck.y += (3.5F) * e;
				head.xRot += (0.8F + 0.2F * Mth.sin(t * 0.9F + 0.5F)) * e;
				body.xRot += (0.1F) * e;
			}
			case PavoReal.ACICALARSE -> {
				neck.xRot += (0.6F + 0.1F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.5F) * e;
				head.zRot += (0.7F + 0.1F * Mth.sin(t * 0.9F)) * e;
				head.yRot += (0.9F) * e;
				crest.xRot += (0.3F + 0.2F * Mth.sin(t * 1.4F)) * e;
			}
			case PavoReal.ESTIRAR_ALA -> {
				rw.zRot += (1.1F + 0.08F * Mth.sin(t * 0.5F)) * e;
				rw.xRot += (-0.2F) * e;
				rl.xRot += (-0.35F) * e;
				body.zRot += (0.1F) * e;
				neck.xRot += (0.1F) * e;
			}
			case PavoReal.SACUDIRSE -> {
				body.zRot += (0.13F * Mth.sin(t * 2.6F)) * e;
				neck.zRot += (0.18F * Mth.sin(t * 2.6F + 1F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 2.6F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 2.6F)) * e;
				crest.xRot += (0.5F * Mth.sin(t * 2.6F)) * e;
			}
			case PavoReal.GRITAR -> {
				neck.xRot += (-0.5F + 0.06F * Mth.sin(t * 2.4F)) * e;
				head.xRot += (-0.5F + 0.25F * Mth.sin(t * 2.4F)) * e;
				body.xRot += (-0.12F) * e;
				crest.xRot += (-0.3F + 0.2F * Mth.sin(t * 2.4F)) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
