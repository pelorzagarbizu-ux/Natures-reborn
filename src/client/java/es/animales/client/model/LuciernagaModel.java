package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Luciérnaga: el farol se enciende con la hora del mundo, así que parpadean todas a la vez. Sus movimientos están en tools/gen/movimientos.py. */
public class LuciernagaModel extends ArtropodoModel {
	private final ModelPart farol;

	public LuciernagaModel(final ModelPart root) {
		super(root, "luciernaga");
		this.farol = this.body.getChild("tail").getChild("glow");
		cria = 1.2F; miraArriba = 8F; miraLado = 8F;
		aletazo = 2.2F; planea = 0F; zancada = 2.5F;
	}

	/** Dos destellos y a esperar: todas miran la misma hora, así que van a compás. */
	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float t = s.hora % 60F;
		this.farol.visible = s.valor[2] > 0.5F && (t < 14F || t > 22F && t < 34F || s.accionViva && s.accion == es.animales.entity.Luciernaga.LUCIR_FAROL);
	}
}
