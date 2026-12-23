package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Serpientes: el cuerpo es una cadena de tramos y al reptar una onda lo recorre de la cabeza a la cola al mismo ritmo al que avanza,
 * así cada tramo pasa por donde pasó el anterior y no patina.
 */
public abstract class OfidioModel extends AnimadoModel {
	private static final float K = 0.8F;   // cuánto avanza la onda de un tramo al siguiente (radianes)
	private static final int CUERPO = 4;   // la cabeza es el 0; n3, n2 y n1 van detrás
	private final ModelPart n1, n2, n3, tongue;
	private final ModelPart[] cola;
	protected final float largo;
	/** Todos los tramos, de la nuca a la punta: n3, n2, n1, body, s1... */
	protected final List<ModelPart> tramos;
	private final List<ModelPart> capucha = new ArrayList<>();
	/** Cuánto se curva al reptar (radianes). */
	protected float curva = 0.6F;

	/** largo: lo que mide cada tramo en píxeles. */
	protected OfidioModel(final ModelPart root, final String id, final float largo) {
		super(root, id);
		this.largo = largo;
		this.n1 = p("body", "n1");
		this.n2 = this.n1.getChild("n2");
		this.n3 = this.n2.getChild("n3");
		this.tongue = this.head.hasChild("tongue") ? this.head.getChild("tongue") : null;   // la cecilia y el ciempiés no tienen
		List<ModelPart> l = new ArrayList<>();
		ModelPart m = this.body;
		for (int i = 1; m.hasChild("s" + i); i++) {
			m = m.getChild("s" + i);
			l.add(m);
		}
		this.cola = l.toArray(new ModelPart[0]);
		l.addAll(0, List.of(this.n3, this.n2, this.n1, this.body));
		this.tramos = List.copyOf(l);
		for (String lado : new String[] {"right_hood", "left_hood"}) {
			if (this.n2.hasChild(lado + 2)) {
				this.capucha.add(this.n2.getChild(lado + 2));
				this.capucha.add(this.n3.getChild(lado + 3));
			}
		}
		cria = 1.35F; miraArriba = 20F; miraLado = 40F;
	}

	private float rumbo(final float fase, final int j) {
		return this.curva * Math.min(1F, 0.45F + 0.18F * j) * Mth.sin(fase - K * j);
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float t = s.ageInTicks;
		float k = Math.max(Paso.suave(s.walkAnimationSpeed / 0.22F), s.nadando ? 0.45F : 0F) * this.libre;
		if (k > 0.001F) {
			float f = s.walkAnimationPos * 4F * K / this.largo + t * (s.nadando ? 0.12F : 0.02F) + s.semilla;
			float a = rumbo(f, CUERPO);
			this.body.yRot += a * k;
			this.body.x += this.curva * this.largo / K * Mth.cos(f - K * CUERPO) * 0.85F * k;
			float ant = a;
			for (int i = 0; i < this.cola.length; i++) {
				float r = rumbo(f, CUERPO + 1 + i);
				this.cola[i].yRot += (r - ant) * k;
				ant = r;
			}
			float r3 = rumbo(f, 3), r2 = rumbo(f, 2), r1 = rumbo(f, 1);
			this.n1.yRot += (r3 - a) * k;
			this.n2.yRot += (r2 - r3) * k;
			this.n3.yRot += (r1 - r2) * k;
			this.head.yRot -= r1 * 0.85F * k;
		}
		for (ModelPart p : this.capucha) {   // plegada no se ve: queda dentro del cuello
			p.visible = Mth.abs(p.zRot - p.getInitialPose().zRot()) > 0.12F;
			p.xScale = Mth.clamp(Mth.abs(p.zRot - p.getInitialPose().zRot()) / 1.1F, 0.1F, 1F);
		}
		float l = t + s.semilla % 97;
		if (this.tongue == null) {
			return;
		}
		this.tongue.visible = Mth.sin(l * (s.agresivo ? 0.35F : 0.13F)) > 0.6F;
		this.tongue.zScale = 0.45F + Mth.abs(Mth.sin(l * 0.9F)) * 0.7F;
		this.tongue.xRot += Mth.sin(l * 1.8F) * 0.3F;
	}
}
