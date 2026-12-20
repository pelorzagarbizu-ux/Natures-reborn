package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Mapache;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Mapache: correteo ágil, cola ondeando, se sienta sobre las patas traseras con algo en las manos y lo "lava". */
public class MapacheModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, head, re, le, rf, lf, rh, lh;

	public MapacheModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); tailTip = p("body", "tail", "tail_tip"); re = p("head", "right_ear"); le = p("head", "left_ear"); head = p("head");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 1.0F, 1.0F, rf, lf, rh, lh);
		body.xRot += Mth.sin(pos) * 0.05F * vel;
		mirar(head, s, 25, 50);
		tail.yRot += Mth.sin(t * 0.12F) * 0.3F;
		float lleva = s.valor[1];
		float la = progreso(s.especial[es.animales.entity.Mapache.ESP_LAVAR], t, 80);
		float sent = Math.max(s.sentado ? 1 : 0, Math.max(lleva * (1 - vel), la >= 0 ? 1 : 0));
		if (sent > 0) {   // sentado con las manos delante
			body.xRot -= 0.9F * sent; body.y -= 1.5F * sent; body.z += 1.5F * sent;
			head.y -= 5F * sent; head.z += 3F * sent;
			rf.y -= 4F * sent; lf.y -= 4F * sent; rf.z += 3F * sent; lf.z += 3F * sent;
			rf.xRot -= 1.0F * sent; lf.xRot -= 1.0F * sent;
			tail.xRot += 0.8F * sent;
		}
		if (la >= 0) {   // frotando las manos
			rf.yRot += Mth.sin(t * 1.5F) * 0.4F; lf.yRot -= Mth.sin(t * 1.5F) * 0.4F;
			head.xRot += 0.4F;
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Mapache.ERGUIRSE -> {
				body.xRot += (-0.9F) * e;
				body.y += (-1.5F) * e;
				body.z += (1.5F) * e;
				head.y += (-5F) * e;
				head.z += (3F) * e;
				rf.y += (-4F) * e;
				lf.y += (-4F) * e;
				rf.z += (3F) * e;
				lf.z += (3F) * e;
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				tail.xRot += (0.8F) * e;
				head.yRot += (0.5F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.1F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Mapache.MIRAR_MANOS -> {
				body.xRot += (-0.9F) * e;
				body.y += (-1.5F) * e;
				body.z += (1.5F) * e;
				head.y += (-5F) * e;
				head.z += (3F) * e;
				rf.y += (-4F) * e;
				lf.y += (-4F) * e;
				rf.z += (3F) * e;
				lf.z += (3F) * e;
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				tail.xRot += (0.8F) * e;
				head.xRot += (0.45F) * e;
				rf.xRot += (0.2F * Mth.sin(t * 2F)) * e;
				lf.xRot += (0.2F * Mth.sin(t * 2F + 1.5F)) * e;
			}
			case Mapache.OLFATEAR -> {
				head.xRot += (0.15F + 0.12F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.08F) * e;
			}
			case Mapache.RASCARSE -> {
				body.zRot += (0.15F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Mapache.SACUDIR_COLA -> {
				tail.yRot += (0.4F * Mth.sin(t * 1.4F)) * e;
				tail.xRot += (0.15F * Mth.sin(t * 1.4F)) * e;
				tailTip.yRot += (0.5F * Mth.sin(t * 1.4F + 1.5F)) * e;
			}
			case Mapache.ESTIRARSE -> {
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				head.xRot += (0.35F) * e;
				body.xRot += (0.03F * Mth.sin(t * 1F)) * e;
				tail.xRot += (0.2F) * e;
				rh.xRot += (0.2F) * e;
				lh.xRot += (0.2F) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
