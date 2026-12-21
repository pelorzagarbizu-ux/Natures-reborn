package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Okapi;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Okapi: tímido, orejas muy móviles y lengua larguísima con la que se limpia las orejas. */
public class OkapiModel extends Cuadrupedo4Model {
	private final ModelPart lengua;

	public OkapiModel(final ModelPart root) {
		super(root);
		lengua = cab("tongue");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 50);
		lengua.visible = l >= 0;
		if (l >= 0) {
			float e = entrada(l);
			lengua.xRot -= 1.2F * e + Mth.sin(t * 0.8F) * 0.2F; lengua.zScale = 1F + e;
			head.yRot += 0.6F * e; head.zRot += 0.3F * e;
		}
		if (re != null) { re.yRot += Mth.sin(t * 0.05F) * 0.4F; le.yRot -= Mth.sin(t * 0.06F + 1) * 0.4F; }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		if (neck != null) neck.yRot *= 1 - e;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Okapi.RAMONEAR -> {
				neck.xRot += (-0.55F + 0.06F * Mth.sin(t * 0.2F)) * e;
				head.xRot += (-0.3F + 0.18F * Mth.sin(t * 0.7F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 0.25F)) * e;
				lengua.visible = true; lengua.z += (-1F + 1F * Mth.sin(t * 0.5F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.2F)) * e;
			}
			case Okapi.ESCUCHAR -> {
				neck.xRot += (-0.45F) * e;
				head.xRot += (0.25F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.09F)) * e;
				re.yRot += (0.8F * Mth.sin(t * 0.35F)) * e;
				le.yRot += (0.8F * Mth.sin(t * 0.29F + 1.7F)) * e;
				re.zRot += (0.4F) * e;
				le.zRot += (-0.4F) * e;
				rf.xRot += (-0.35F) * e;
			}
			case Okapi.DORMIR -> {
				body.y += (9F) * e;
				neck.y += (8.5F) * e;
				rf.y += (9.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (9.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (9.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (9.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.yRot += (2.3F) * e;
				neck.xRot += (0.15F + 0.03F * Mth.sin(t * 0.08F)) * e;
				head.xRot += (0.45F) * e;
				re.zRot += (-0.3F) * e;
				le.zRot += (0.3F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			case Okapi.ACICALAR -> {
				neck.yRot += (2F) * e;
				neck.xRot += (0.1F + 0.08F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (0.2F + 0.2F * Mth.sin(t * 0.9F)) * e;
				head.yRot += (0.5F) * e;
				lengua.visible = true; lengua.z += (-0.6F + 1.2F * Mth.sin(t * 0.9F)) * e;
				tail.zRot += (0.6F * Mth.sin(t * 0.4F)) * e;
			}
			case Okapi.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				neck.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Okapi.ESTIRAR_PATA -> {
				lh.xRot += (0.9F + 0.08F * Mth.sin(t * 0.7F)) * e;
				lh.y += (-0.5F) * e;
				body.xRot += (-0.03F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
