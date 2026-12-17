package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Bufalo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Búfalo: carga con la cabeza gacha, se reboza en barro, rumia tumbado, lleva una garcilla y avisa escarbando. */
public class BufaloModel extends Cuadrupedo4Model {
	private final ModelPart bird;

	public BufaloModel(final ModelPart root) {
		super(root);
		topetazo = true; ritmo = 0.6F;
		bird = p("body", "bird");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = s.valor[1];
		if (c > 0) { head.xRot += 0.5F * c; head.y += 1F * c; body.xRot += 0.06F * c; tail.xRot -= 0.8F * c; }
		bird.visible = s.accion == Bufalo.PICABUEYES;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Bufalo.BARRO -> {   // se tumba en el barro y se restriega de lado
				tumbar(e);
				float ang = (0.75F + Mth.sin(t * 0.22F) * 0.45F) * e;
				rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang;
				head.zRot += ang * 0.4F;
				head.xRot += 0.1F * e;
				rf.xRot += Mth.sin(t * 0.5F) * 0.3F * e; lh.xRot += Mth.sin(t * 0.45F + 2.0F) * 0.3F * e;
			}
			case Bufalo.RUMIAR -> {   // tumbado, masticando en círculos
				tumbar(e);
				head.xRot += (-0.05F + Mth.sin(t * 0.05F) * 0.06F) * e;
				if (jaw != null) {
					jaw.xRot += Math.max(0, Mth.sin(t * 0.5F)) * 0.2F * e;
					jaw.yRot += Mth.cos(t * 0.5F) * 0.14F * e;
				}
				tail.zRot += Mth.sin(t * 0.09F) * 0.3F * e;
			}
			case Bufalo.PICABUEYES -> {   // la garcilla picotea y él gira la cabeza para mirarla
				float mira = Mth.clamp(Mth.sin(t * 0.045F) * 2.0F, 0F, 1F);
				head.yRot += 0.75F * mira * e;
				head.xRot -= 0.15F * mira * e;
				float pico = Math.max(0, Mth.sin(t * 0.5F));
				bird.xRot += pico * 0.5F;
				bird.z -= Mth.clamp(t / 160.0F, 0F, 1F) * 2.0F;
				bird.y -= Math.max(0, 1.0F - t / 20.0F) * 10.0F;   // llega volando
				tail.zRot += Mth.sin(t * 0.35F) * 0.5F * e;
			}
			case Bufalo.AMENAZAR -> {   // cabeza gacha, escarba el suelo y sacude los cuernos
				head.xRot += 0.45F * e;
				head.y += 1.5F * e;
				head.zRot += Mth.sin(t * 0.45F) * 0.22F * e;
				rf.xRot += (-0.35F + Mth.sin(t * 0.55F) * 0.55F) * e;
				body.xRot += 0.07F * e;
				tail.xRot -= 0.9F * e;
			}
			default -> {}
		}
	}

	/** Echado sobre la barriga, con las patas dobladas. */
	private void tumbar(final float e) {
		body.y += 5.5F * e;
		head.y += 4.5F * e;
		rf.y += 6.0F * e; lf.y += 6.0F * e; rh.y += 6.0F * e; lh.y += 6.0F * e;
		rf.xRot -= 1.5F * e; lf.xRot -= 1.5F * e; rh.xRot -= 1.5F * e; lh.xRot -= 1.5F * e;
		rf.x -= 0.6F * e; lf.x += 0.6F * e; rh.x -= 1.2F * e; lh.x += 1.2F * e;
	}
}
