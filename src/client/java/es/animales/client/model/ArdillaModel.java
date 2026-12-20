package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ardilla;
import es.animales.entity.Ardilla;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class ArdillaModel extends AnimalModel {
	private final ModelPart body, tail, tailTop, head, acorn, rf, lf, rh, lh;

	public ArdillaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.tail = p("body", "tail");
		this.tailTop = p("body", "tail", "tail_top");
		this.head = p("head");
		this.acorn = p("head", "acorn");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.3F);
		this.acorn.visible = false;

		// carrera a saltitos: las patas traseras juntas, el lomo se encoge y estira
		float salto = Mth.sin(pos * 1.6F) * vel;
		this.rf.xRot += salto * 1.1F; this.lf.xRot += salto * 1.1F;
		this.rh.xRot -= salto * 1.2F; this.lh.xRot -= salto * 1.2F;
		this.body.xRot += salto * 0.15F;
		this.body.y -= Mth.abs(salto) * 1.2F;
		this.head.y -= Mth.abs(salto) * 1.2F;
		mirar(this.head, s, 30, 50);

		// nerviosa: la cola da latigazos y la cabeza da tirones
		this.tail.xRot += Mth.sin(t * 0.5F) * 0.12F - salto * 0.3F;
		this.tailTop.xRot += Mth.sin(t * 0.5F - 1F) * 0.15F;
		float tiron = Mth.sin(t * 0.13F) > 0.9F ? Mth.sin(t * 3F) * 0.25F : 0;
		this.head.yRot += tiron;

		// sentada sobre las patas traseras royendo la bellota
		float r = progreso(s.especial[Ardilla.ESP_ROER], t, 60);
		if (r >= 0) {
			float e = entrada(r);
			this.acorn.visible = e > 0.3F;
			this.body.xRot -= 0.9F * e;
			this.body.y -= 0.5F * e;
			this.head.y -= 2.0F * e;
			this.head.z += 1.2F * e;
			this.head.xRot += Mth.sin(t * 1.8F) * 0.12F * e;
			this.rf.xRot -= 1.2F * e; this.lf.xRot -= 1.2F * e;
			this.rf.y -= 2.0F * e; this.lf.y -= 2.0F * e;
			this.rf.z += 0.5F * e; this.lf.z += 0.5F * e;
			this.tail.xRot -= 0.3F * e;
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Ardilla.ERGUIRSE -> {
				body.xRot += (-0.9F) * e;
				body.y += (-0.5F) * e;
				head.y += (-2F) * e;
				head.z += (1.2F) * e;
				head.yRot += (0.5F * Mth.sin(t * 1F)) * e;
				rf.xRot += (-1.2F) * e;
				lf.xRot += (-1.2F) * e;
				rf.y += (-2F) * e;
				lf.y += (-2F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case Ardilla.LIMPIARSE -> {
				body.xRot += (-0.9F) * e;
				body.y += (-0.5F) * e;
				head.y += (-2F) * e;
				head.z += (1.2F) * e;
				head.xRot += (0.25F) * e;
				rf.xRot += (-1.9F + 0.3F * Mth.sin(t * 3F)) * e;
				lf.xRot += (-1.9F + 0.3F * Mth.sin(t * 3F + 1.5F)) * e;
				rf.y += (-2F) * e;
				lf.y += (-2F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case Ardilla.SACUDIR_COLA -> {
				tail.xRot += (0.3F * Mth.sin(t * 1.6F)) * e;
				tail.zRot += (0.25F * Mth.sin(t * 1.6F + 1F)) * e;
				tailTop.zRot += (0.4F * Mth.sin(t * 1.6F + 2F)) * e;
				tailTop.xRot += (0.2F * Mth.sin(t * 1.6F)) * e;
			}
			case Ardilla.OLFATEAR -> {
				head.xRot += (-0.1F + 0.12F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.1F) * e;
			}
			case Ardilla.RASCARSE -> {
				body.zRot += (0.15F) * e;
				head.zRot += (0.2F) * e;
				rh.xRot += (-1.2F + 0.5F * Mth.sin(t * 3.5F)) * e;
			}
			case Ardilla.ENROLLAR_COLA -> {
				tail.xRot += (0.5F + 0.05F * Mth.sin(t * 1F)) * e;
				tailTop.xRot += (0.8F + 0.05F * Mth.sin(t * 1F)) * e;
				head.xRot += (0.15F) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
