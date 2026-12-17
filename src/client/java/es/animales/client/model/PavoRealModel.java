package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pavo real: andar cabeceando como las gallinas; el macho abre el abanico en semicírculo y lo hace temblar. */
public class PavoRealModel extends AnimalModel {
	private final ModelPart body, neck, head, crest, train, rw, lw, rl, ll;
	private final ModelPart[] plumas = new ModelPart[7];

	public PavoRealModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); neck = p("neck"); head = p("neck", "head"); crest = p("neck", "head", "crest"); train = p("body", "train");
		rw = p("body", "right_wing"); lw = p("body", "left_wing"); rl = p("right_leg"); ll = p("left_leg");
		for (int i = 0; i < 7; i++) {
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
			for (int i = 0; i < 7; i++) {
				plumas[i].yRot += (i - 3) * 0.42F * abierto;
				plumas[i].xRot += Mth.sin(t * 2.5F + i) * 0.03F * abierto;   // temblor
			}
			rw.zRot += 0.3F * abierto; lw.zRot -= 0.3F * abierto; rw.xRot += 0.3F * abierto; lw.xRot += 0.3F * abierto;
			neck.xRot -= 0.15F * abierto;
		}
	}
}
