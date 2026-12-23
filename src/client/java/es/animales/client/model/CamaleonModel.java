package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Camaleon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Camaleón: cada ojo va por su lado y la lengua sale disparada. Sus movimientos están en tools/gen/movimientos.py. */
public class CamaleonModel extends AnimadoModel {
	private final ModelPart ojoDer, ojoIzq, tongue;

	public CamaleonModel(final ModelPart root) {
		super(root, "camaleon");
		ojoDer = p("head", "right_eye"); ojoIzq = p("head", "left_eye"); tongue = p("head", "tongue");
		cria = 1.3F; miraArriba = 15F; miraLado = 25F;
	}

	/** Los ojos se quedan clavados en un sitio y saltan de golpe a otro. */
	private static float salto(final float t, final float cada, final int azar) {
		float n = t / cada + azar * 0.37F;
		int i = Mth.floor(n);
		float a = Mth.sin(i * 12.9F + azar) , b = Mth.sin((i + 1) * 12.9F + azar);
		return Mth.lerp(Paso.suave((n - i) * 5F - 4F), a, b);
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float t = s.ageInTicks, k = s.accion == Camaleon.ESCANEAR ? 1.3F : 1F;
		float l = progreso(s.especial[Camaleon.ESP_LENGUA], t, 12);
		tongue.visible = l >= 0F;
		if (l >= 0F) {   // para apuntar, los dos ojos miran al frente
			tongue.zScale = 1F + 11F * campana(l);
			return;
		}
		ojoDer.yRot += (0.25F + salto(t, 34F, 3) * 0.45F) * k; ojoDer.xRot += salto(t, 41F, 7) * 0.35F * k;
		ojoIzq.yRot += (-0.25F + salto(t, 29F, 11) * 0.45F) * k; ojoIzq.xRot += salto(t, 37F, 5) * 0.35F * k;
	}
}
