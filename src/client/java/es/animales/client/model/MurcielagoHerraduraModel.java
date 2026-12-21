package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.MurcielagoHerradura;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Murciélago de herradura: hoja nasal en herradura, orejas grandes y alas anchas. */
public class MurcielagoHerraduraModel extends Ave4Model {
	protected final ModelPart re, le;

	public MurcielagoHerraduraModel(final ModelPart root) {
		super(root);
		aleteo = 0.9F; envergadura = 2.4F;
		re = p("head", "right_ear");
		le = p("head", "left_ear");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		this.plegarPuntas(s);
		float abierta = 0.35F + 0.65F * s.valor[1];   // alas plegadas en reposo, desplegadas del todo en vuelo
		rw.yScale = abierta; lw.yScale = abierta;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case MurcielagoHerradura.ORIENTAR_OREJAS -> {
				re.zRot += (0.35F * Mth.sin(t * 5F)) * e;
				le.zRot += (-0.35F * Mth.sin(t * 5F + 1.5F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 1F)) * e;
			}
			case MurcielagoHerradura.HUSMEAR -> {
				head.xRot += (0.25F + 0.15F * Mth.sin(t * 6F)) * e;
				head.yRot += (0.25F * Mth.sin(t * 1.2F)) * e;
			}
			case MurcielagoHerradura.ENVOLVERSE -> {
				rw.zRot += (-0.35F) * e;
				lw.zRot += (0.35F) * e;
				head.xRot += (0.45F) * e;
				body.y += (0.5F) * e;
			}
			case MurcielagoHerradura.ESTIRAR_ALA -> {
				rw.zRot += (1.2F + 0.05F * Mth.sin(t * 1F)) * e;
				rw.yScale += (0.65F) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (-0.1F) * e;
			}
			case MurcielagoHerradura.ASEARSE -> {
				rl.xRot += (-1.2F + 0.5F * Mth.sin(t * 7F)) * e;
				head.zRot += (0.3F) * e;
			}
			case MurcielagoHerradura.CHILLAR -> {
				head.xRot += (-0.4F + 0.1F * Mth.sin(t * 8F)) * e;
				re.zRot += (0.2F + 0.15F * Mth.sin(t * 8F)) * e;
				le.zRot += (-0.2F + -0.15F * Mth.sin(t * 8F)) * e;
			}
			default -> {}
		}
	}

	/** En reposo la punta del ala se pliega contra el cuerpo (si no, sobresale a los lados como una tabla). */
	private void plegarPuntas(final AnimalRenderState s) {
		float v = s.valor[1];
		for (String lado : new String[] {"right", "left"}) {
			ModelPart ala = lado.equals("right") ? rw : lw;
			ModelPart punta = ala.hasChild(lado + "_wing_tip") ? ala.getChild(lado + "_wing_tip") : null;
			if (punta != null) {
				punta.zRot *= v; punta.xRot *= v; punta.yRot *= v;
			}
		}
	}
}
