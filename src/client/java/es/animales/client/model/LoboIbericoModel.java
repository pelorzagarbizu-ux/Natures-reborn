package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lobo ibérico: rastrea, aúlla sentado y gruñe con las orejas atrás. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class LoboIbericoModel extends AnimadoModel {
	public LoboIbericoModel(final ModelPart root) {
		super(root, "lobo_iberico");
	}
}
