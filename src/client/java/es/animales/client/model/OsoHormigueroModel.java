package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.OsoHormiguero;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso hormiguero: anda sobre los nudillos balanceando la cola, olfatea y saca la lengua, y se pone de pie al defenderse. */
public class OsoHormigueroModel extends AnimalModel {
	private final ModelPart body, tail, head, tongue, rf, lf, rh, lh;

	public OsoHormigueroModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head"); tongue = p("head", "tongue");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, pie = s.valor[1];
		cabezaCria(head, s, 1.3F);
		mirar(head, s, 15, 35);
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		head.yRot += Mth.sin(t * 0.08F) * 0.15F;   // olfatea a un lado y a otro
		tail.yRot += Mth.sin(pos * 0.35F) * 0.25F * vel + Mth.sin(t * 0.05F) * 0.05F;
		tongue.visible = false;
		float a = progreso(s.especial[0], t, 60);
		if (a >= 0) {   // lengua dentro y fuera, hocico pegado al suelo
			float e = entrada(a);
			head.xRot += 0.6F * e;
			tongue.visible = true;
			tongue.zScale = 0.2F + Math.abs(Mth.sin(t * 1.6F)) * 0.8F;
		}
		if (pie > 0) {   // de pie con los brazos abiertos
			body.xRot -= 1.1F * pie; body.y -= 1F * pie; head.y -= 9F * pie; head.z += 4F * pie;
			rf.y -= 8F * pie; lf.y -= 8F * pie; rf.z += 4F * pie; lf.z += 4F * pie;
			rf.xRot -= 1.4F * pie; lf.xRot -= 1.4F * pie; rf.zRot += 0.5F * pie; lf.zRot -= 0.5F * pie;
			tail.xRot += 0.6F * pie;
		}
		float g = progreso(s.ataque, t, 10);
		if (g >= 0) {
			float c = campana(g);
			rf.xRot -= 0.8F * c; lf.xRot -= 0.8F * c; rf.zRot -= 0.6F * c; lf.zRot += 0.6F * c;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case OsoHormiguero.ESCARBAR -> {
				body.xRot += (0.14F) * e;
				head.xRot += (0.55F) * e;
				head.y += (1F) * e;
				rf.xRot += (-0.6F + 0.9F * Mth.sin(t * 1.3F)) * e;
				lf.xRot += (-0.6F + 0.9F * Mth.sin(t * 1.3F + 3.14F)) * e;
				rf.y += (-0.8F) * e;
				lf.y += (-0.8F) * e;
				lengua.visible = true; lengua.zScale += (-0.4F + 0.4F * Mth.sin(t * 2.2F)) * e;
				tail.zRot += (0.2F * Mth.sin(t * 0.5F)) * e;
			}
			case OsoHormiguero.DORMIR -> {
				body.y += (7F) * e;
				head.y += (6.5F) * e;
				rf.y += (7.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.7F) * e;
				head.yRot += (0.5F) * e;
				tail.yRot += (0.9F) * e;
				tail.xRot += (0.5F) * e;
				tail.zRot += (0.03F * Mth.sin(t * 0.09F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			case OsoHormiguero.OTEAR -> {
				body.xRot += (-0.7F) * e;
				body.y += (-0.6F) * e;
				head.y += (-5.8F) * e;
				head.z += (2.6F) * e;
				head.xRot += (-0.5F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.18F)) * e;
				rf.y += (-5.2F) * e;
				lf.y += (-5.2F) * e;
				rf.z += (2.6F) * e;
				lf.z += (2.6F) * e;
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				rf.zRot += (0.3F) * e;
				lf.zRot += (-0.3F) * e;
				tail.xRot += (0.4F) * e;
				lengua.visible = true; lengua.zScale += (-0.4F + 0.4F * Mth.sin(t * 1.6F)) * e;
			}
			case OsoHormiguero.RASCARSE -> {
				rf.xRot += (-1.5F + 0.35F * Mth.sin(t * 1.4F)) * e;
				rf.y += (-2F) * e;
				rf.zRot += (-0.3F) * e;
				head.yRot += (-0.6F) * e;
				head.zRot += (-0.3F + 0.08F * Mth.sin(t * 1.4F)) * e;
				body.zRot += (0.07F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case OsoHormiguero.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case OsoHormiguero.ESTIRAR_PATA -> {
				lh.xRot += (0.9F + 0.08F * Mth.sin(t * 0.7F)) * e;
				lh.y += (-0.5F) * e;
				body.xRot += (-0.03F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
