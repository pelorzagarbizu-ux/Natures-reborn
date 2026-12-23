package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.TopoNarizEstrellada;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Topo de nariz estrellada: la estrella no para quieta. Sus movimientos están en tools/gen/movimientos.py. */
public class TopoNarizEstrelladaModel extends AnimadoModel {
	private final ModelPart[] rayos = new ModelPart[10];

	public TopoNarizEstrelladaModel(final ModelPart root) {
		super(root, "topo_nariz_estrellada");
		for (int i = 0; i < 10; i++) {
			rayos[i] = p("head", "star", "ray" + i);
		}
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float ola = s.accion == TopoNarizEstrellada.TOCAR_SUELO || s.accion == TopoNarizEstrellada.OLER ? 0.5F : 0.2F;
		for (int i = 0; i < 10; i++) {   // los tentáculos nunca paran quietos
			rayos[i].xRot += Mth.sin(s.ageInTicks * 0.9F + i * 1.9F) * ola;
			rayos[i].zRot += Mth.cos(s.ageInTicks * 0.6F + i * 2.3F) * ola * 0.3F;
		}
	}
}
