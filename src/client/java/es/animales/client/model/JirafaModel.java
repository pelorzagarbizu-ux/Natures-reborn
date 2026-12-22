package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Jirafa;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Jirafa: ambladura, cuello en dos tramos y lengua morada. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class JirafaModel extends AnimadoModel {
	private final ModelPart tongue;

	public JirafaModel(final ModelPart root) {
		super(root, "jirafa");
		tongue = p("body", "neck", "neck_upper", "head", "jaw", "tongue");
		miraArriba = 20F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		tongue.visible = s.accion == Jirafa.LENGUA || progreso(s.especial[Jirafa.ESP_COMER], s.ageInTicks, 70) >= 0;
	}
}
