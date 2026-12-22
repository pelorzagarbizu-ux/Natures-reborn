package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Utilidades de animación comunes y "vida" para todos los animales. Cada animal hereda y escribe sus propias poses
 * encima. La vida común busca las partes por su nombre (cuerpo, cuello, cabeza, mandíbula, orejas, cola, patas, alas)
 * y, si existen, añade:
 * <ul>
 * <li>respiración y un estremecimiento al recibir un golpe;</li>
 * <li>cabeceo y balanceo del cuerpo al andar, y galope al correr (dentro de {@link #andar});</li>
 * <li>gestos en reposo, cada animal a su ritmo: mirar alrededor, olfatear el suelo, ladear la cabeza, sacudirse,
 * bostezar, rascarse con una pata trasera, estirarse, mover la cola; en aves, acicalarse y estirar o sacudir las alas.</li>
 * </ul>
 */
public abstract class AnimalModel extends EntityModel<AnimalRenderState> {
	protected final ModelPart raiz;
	/** Pon a false en un modelo que no deba recibir la vida común (peces, medusas...). */
	protected boolean vidaComun = true;
	/** Ataque común para modelos sin uno propio: 0 ninguno, 1 mordisco, 2 coz con las patas traseras, 3 cabezazo. */
	protected int ataqueComun = 0;
	// partes encontradas por nombre (pueden ser null)
	private final ModelPart vBody, vNeck, vHead, vJaw, vTail, vEarR, vEarL, vRf, vLf, vRh, vLh, vRl, vLl, vRw, vLw;
	// parte que sube y baja al andar (la del cuerpo) y la que cabecea
	private ModelPart pasoCuerpo, pasoCabeza;
	/** Aves que posadas van erguidas (búho, guácharo, salangana): al volar se tumban del todo. */
	protected boolean cuerpoVertical;
	private final ModelPart alaDer, alaIzq;
	/** Andar con rodillas (modelos nuevos); null en los que aún usan el antiguo. */
	protected final Paso paso;

	protected AnimalModel(final ModelPart root) {
		super(root);
		this.raiz = root;
		this.vBody = op("body");
		this.paso = root.hasChild("right_front_leg") && root.getChild("right_front_leg").hasChild("shin") ? Paso.de(this.getClass()) : null;
		this.vNeck = primera(op("neck"), op("body", "neck"));
		this.vHead = primera(op("head"), op("neck", "head"), op("body", "head"), op("body", "neck", "head"), op("body", "neck", "neck_upper", "head"));
		this.vJaw = this.vHead != null ? hijo(this.vHead, "jaw") : null;
		this.vTail = primera(op("body", "tail"), op("tail"));
		this.vEarR = this.vHead != null ? hijo(this.vHead, "right_ear") : null;
		this.vEarL = this.vHead != null ? hijo(this.vHead, "left_ear") : null;
		this.vRf = primera(op("right_front_leg"), op("body", "right_front_leg"));
		this.vLf = primera(op("left_front_leg"), op("body", "left_front_leg"));
		this.vRh = primera(op("right_hind_leg"), op("body", "right_hind_leg"));
		this.vLh = primera(op("left_hind_leg"), op("body", "left_hind_leg"));
		this.vRl = op("right_leg");
		this.vLl = op("left_leg");
		this.vRw = primera(op("body", "right_wing"), op("right_wing"));
		this.vLw = primera(op("body", "left_wing"), op("left_wing"));
		this.pasoCuerpo = this.vBody;
		this.pasoCabeza = this.vNeck != null ? this.vNeck : this.vHead;
		this.alaDer = op("right_flight");
		this.alaIzq = op("left_flight");
	}

	private static ModelPart primera(final ModelPart... ps) {
		for (ModelPart m : ps) {
			if (m != null) {
				return m;
			}
		}
		return null;
	}

	private static ModelPart hijo(final ModelPart m, final String n) {
		return m.hasChild(n) ? m.getChild(n) : null;
	}

	protected ModelPart p(final String... ruta) {
		ModelPart m = this.raiz;
		for (String n : ruta) {
			m = m.getChild(n);
		}
		return m;
	}

	/** Como p(), pero devuelve null si la parte no existe en este modelo. */
	protected ModelPart op(final String... ruta) {
		ModelPart m = this.raiz;
		for (String n : ruta) {
			if (!m.hasChild(n)) {
				return null;
			}
			m = m.getChild(n);
		}
		return m;
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		if (this.alaDer != null) {
			this.alaDer.visible = this.alaIzq.visible = false;
			this.vRwVisible(true);
		}
		if (this.vidaComun) {
			this.vida(s);
			if (s.nadando && this.nadoComun) {
				this.nadar(s);
			}
		}
	}

	private void vRwVisible(final boolean v) {
		if (this.vRw != null && this.vLw != null) {
			this.vRw.visible = this.vLw.visible = v;
		}
	}

	/** Modelos que ya nadan a su manera (o que viven siempre en el agua) y no reciben el nado común. */
	private static final java.util.Set<String> NADO_PROPIO = java.util.Set.of("Tapir", "Capibara", "Nutria", "Castor", "Morsa",
		"Orca", "Tiburon", "Cetaceo4", "Pulpo", "CalamarGigante", "Olm", "IguanaMarina", "Pinguino", "PinguinoMacaroni", "Ballena");
	private final boolean nadoComun = !NADO_PROPIO.contains(this.getClass().getSimpleName().replace("Model", ""));

	/**
	 * Nado común: las patas reman a ritmo (más fuerte cuanto más deprisa va), el cuerpo se inclina un poco y flota con
	 * un vaivén, la cabeza se alza para respirar y la cola serpentea. Las serpientes y lagartos (sin patas con nombre)
	 * ondulan el cuerpo.
	 */
	private void nadar(final AnimalRenderState s) {
		float t = s.ageInTicks, v = 0.35F + 0.65F * s.nadoVel;
		float sem = (s.semilla * 0.618034F) % 1F;
		float ph = t * (0.32F + 0.2F * s.nadoVel) + sem * 6.28F;
		if (this.vBody != null) {
			this.vBody.xRot -= 0.12F * v;
			this.vBody.y += Mth.sin(ph * 0.5F) * 0.5F;
			this.vBody.zRot += Mth.sin(ph) * 0.05F * v;
		}
		if (this.vNeck != null) {
			this.vNeck.xRot -= 0.25F;
		} else if (this.vHead != null) {
			this.vHead.xRot -= 0.25F;
		}
		float remo = 0.8F * v;
		if (this.vRf != null && this.vLf != null && this.vRh != null && this.vLh != null) {
			this.vRf.xRot += Mth.sin(ph) * remo + 0.3F;
			this.vLf.xRot += Mth.sin(ph + Mth.PI) * remo + 0.3F;
			this.vRh.xRot += Mth.sin(ph + Mth.PI) * remo + 0.5F;
			this.vLh.xRot += Mth.sin(ph) * remo + 0.5F;
		} else if (this.vRl != null && this.vLl != null) {
			this.vRl.xRot += Mth.sin(ph) * remo + 0.3F;
			this.vLl.xRot += Mth.sin(ph + Mth.PI) * remo + 0.3F;
		}
		if (this.vTail != null) {
			this.vTail.yRot += Mth.sin(ph * 0.9F) * 0.45F * v;
		}
	}

	// ------------------------------------------------------------------ vida común
	private static final int N_GESTOS = 9;

	private void vida(final AnimalRenderState s) {
		float t = s.ageInTicks;
		float sem = (s.semilla * 0.618034F) % 1F;
		// respiración: el pecho se hincha un poco
		if (this.vBody != null && !s.isBaby) {
			this.vBody.yScale *= 1.0F + Mth.sin(t * 0.09F + sem * 6.28F) * 0.012F;
		}
		// golpe: se encoge y aparta la cabeza
		if (s.golpe > 0) {
			float g = s.golpe * s.golpe;
			if (this.vHead != null) {
				this.vHead.xRot -= 0.25F * g;
				this.vHead.yRot += (sem > 0.5F ? 0.3F : -0.3F) * g;
			}
			if (this.vBody != null) {
				this.vBody.zRot += Mth.sin(t * 3.0F) * 0.06F * g;
			}
		}
		if (this.ataqueComun > 0) {
			this.atacar(s, t);
		}
		// vida de fondo (siempre activa y muy suave): la cola se mece, las orejas dan sacudidas, la cabeza vagabundea
		// y el peso pasa de un lado a otro. Cada animal usa su propia fase para que no se muevan todos a la vez.
		if (s.valor[1] <= 0) {
			float calma = 1.0F - Mth.clamp(s.walkAnimationSpeed * 6.0F, 0F, 1F);
			float f1 = sem * 6.2832F;
			if (this.vTail != null) {
				this.vTail.yRot += Mth.sin(t * 0.07F + f1) * (0.05F + 0.09F * calma);
			}
			float sacudida = Math.max(0F, Mth.sin(t * 0.05F + f1 * 1.7F) - 0.92F) / 0.08F;   // de vez en cuando
			if (sacudida > 0) {
				float v = Mth.sin(t * 2.6F) * 0.28F * sacudida;
				if (this.vEarR != null) {
					this.vEarR.zRot += v;
				}
				if (this.vEarL != null) {
					this.vEarL.zRot -= v * 0.8F;
				}
			}
			if (this.vHead != null) {
				this.vHead.yRot += Mth.sin(t * 0.031F + f1) * 0.05F * calma;
				this.vHead.xRot += Mth.sin(t * 0.043F + f1 * 2F) * 0.03F * calma;
			}
			if (this.vBody != null) {
				this.vBody.zRot += Mth.sin(t * 0.025F + f1) * 0.012F * calma;
			}
		}
		// gestos en reposo: cada animal tiene su propio reloj y orden de gestos
		float quieto = 1.0F - Mth.clamp(s.walkAnimationSpeed * 6.0F, 0F, 1F);
		if (quieto <= 0 || s.sentado || s.isBaby && sem < 0.3F || !s.enSuelo && this.vRw != null || s.ataque.isStarted() || s.accion != 0) {
			return;
		}
		for (net.minecraft.world.entity.AnimationState e : s.especial) {
			if (e.isStarted()) {
				return;   // el animal ya está haciendo una animación propia
			}
		}
		final float periodo = 160F + sem * 90F;
		float reloj = t + s.semilla * 53F;
		int tanda = Mth.floor(reloj / periodo);
		float fase = (reloj - tanda * periodo) / periodo;
		int gesto = Math.floorMod(tanda * 7 + s.semilla * 3, N_GESTOS + 4);   // de vez en cuando, ninguno
		float dur = 0.45F;
		if (gesto >= N_GESTOS || fase > dur) {
			return;
		}
		float u = fase / dur;                       // 0..1 dentro del gesto
		float e = quieto * Paso.suave(Math.min(u, 1 - u) * 4F);   // entra y sale suave
		boolean ave = this.vRw != null && this.vRl != null;
		ModelPart cuello = this.vNeck != null ? this.vNeck : this.vHead;
		switch (gesto) {
			case 0 -> {   // mira a un lado y luego al otro
				if (this.vHead != null) {
					this.vHead.yRot += Mth.sin(u * Mth.PI * 2) * 0.75F * e;
					this.vHead.xRot -= 0.1F * e;
				}
			}
			case 1 -> {   // olfatea el suelo
				if (cuello != null) {
					cuello.xRot += 0.45F * e;
					if (this.vHead != null) {
						this.vHead.xRot += (0.15F + Mth.sin(t * 1.7F) * 0.06F) * e;
						this.vHead.yRot += Mth.sin(t * 0.35F) * 0.2F * e;
					}
				}
			}
			case 2 -> {   // ladea la cabeza, curioso
				if (this.vHead != null) {
					this.vHead.zRot += (sem > 0.5F ? 0.35F : -0.35F) * e;
					this.vHead.xRot -= 0.12F * e;
				}
				orejas(0.3F * e);
			}
			case 3 -> {   // se sacude
				float f = Mth.sin(u * 40F) * e;
				if (this.vBody != null) {
					this.vBody.zRot += f * 0.12F;
				}
				if (this.vHead != null) {
					this.vHead.zRot += f * 0.35F;
				}
				if (ave) {
					this.vRw.zRot += Math.abs(f) * 0.5F;
					this.vLw.zRot -= Math.abs(f) * 0.5F;
				}
				orejas(Math.abs(f) * 0.4F);
				if (this.vTail != null) {
					this.vTail.yRot += f * 0.5F;
				}
			}
			case 4 -> {   // bosteza (o, sin boca, estira el cuello hacia arriba)
				if (this.vHead != null) {
					this.vHead.xRot -= 0.35F * e;
				}
				if (this.vJaw != null) {
					this.vJaw.xRot += 0.7F * e;
				}
				orejas(-0.25F * e);
			}
			case 5 -> {   // se rasca con una pata trasera (cuadrúpedos) o se acicala un ala (aves)
				if (this.vRh != null && this.vRf != null) {
					this.vRh.xRot -= (0.9F + Mth.sin(t * 2.6F) * 0.35F) * e;
					this.vRh.zRot += 0.25F * e;
					if (this.vHead != null) {
						this.vHead.zRot += 0.35F * e;
						this.vHead.yRot -= 0.4F * e;
					}
				} else if (ave && this.vHead != null) {
					this.vHead.yRot += 1.3F * e;
					this.vHead.xRot += (0.5F + Mth.sin(t * 1.5F) * 0.12F) * e;
					this.vRw.zRot += 0.35F * e;
				}
			}
			case 6 -> {   // se estira: patas delanteras adelante y lomo hacia abajo; en aves, estira un ala
				if (this.vRf != null && this.vLf != null && this.vBody != null) {
					this.vRf.xRot -= 0.7F * e;
					this.vLf.xRot -= 0.7F * e;
					this.vBody.xRot += 0.12F * e;
					if (this.vHead != null) {
						this.vHead.xRot -= 0.3F * e;
					}
					if (this.vTail != null) {
						this.vTail.xRot -= 0.4F * e;
					}
				} else if (ave) {
					this.vLw.zRot -= 1.2F * e;
					if (this.vLl != null) {
						this.vLl.xRot += 0.6F * e;
					}
				}
			}
			case 7 -> {   // mueve la cola contento / sacude las plumas de la cola
				if (this.vTail != null) {
					this.vTail.yRot += Mth.sin(t * 1.3F) * 0.45F * e;
				}
				orejas(Mth.sin(t * 0.9F) * 0.15F * e);
			}
			default -> {  // alza la cabeza y vigila
				if (cuello != null) {
					cuello.xRot -= 0.25F * e;
				}
				if (this.vHead != null) {
					this.vHead.yRot += Mth.sin(t * 0.25F) * 0.4F * e;
				}
				orejas(-0.3F * e);
			}
		}
	}

	private void atacar(final AnimalRenderState s, final float t) {
		float a = progreso(s.ataque, t, 12);
		if (a < 0) {
			return;
		}
		float g = golpe(a);
		float prep = a < 0.35F ? Mth.sin(a / 0.35F * Mth.PI) : 0F;   // se echa atrás antes de soltar el golpe
		boolean ave = this.vRw != null && this.vRl != null;
		ModelPart cuello = this.vNeck != null ? this.vNeck : this.vHead;
		if (ave) {   // picotazo con las alas abiertas
			if (cuello != null) {
				cuello.xRot += 0.8F * g - 0.3F * prep;
			}
			this.vRw.zRot += 0.9F * g;
			this.vLw.zRot -= 0.9F * g;
			orejas(0.4F * g);
			return;
		}
		switch (this.ataqueComun) {
			case 2 -> {   // coz: baja la cabeza y lanza las patas traseras hacia atrás
				if (this.vRh != null && this.vLh != null) {
					this.vRh.xRot += 1.1F * g;
					this.vLh.xRot += 1.1F * g;
				}
				if (this.vBody != null) {
					this.vBody.xRot += 0.25F * g;
				}
				if (cuello != null) {
					cuello.xRot += 0.4F * g;
				}
			}
			case 3 -> {   // cabezazo: echa la cabeza atrás y embiste
				if (cuello != null) {
					cuello.xRot += 0.9F * g - 0.4F * prep;
				}
				if (this.vBody != null) {
					this.vBody.z -= 1.5F * g;
				}
			}
			default -> {   // mordisco: cabeza adelante, boca abierta y zarpazo con una pata
				if (this.vHead != null) {
					this.vHead.xRot += 0.35F * g - 0.3F * prep;
					this.vHead.z -= 1.5F * g;
				}
				if (this.vJaw != null) {
					this.vJaw.xRot += 0.8F * Math.max(g, prep);
				}
				if (this.vRf != null) {
					this.vRf.xRot -= 0.9F * g;
				}
				if (this.vBody != null) {
					this.vBody.xRot += 0.08F * g;
				}
			}
		}
		orejas(-0.4F * Math.max(g, prep));
	}

	private void orejas(final float a) {
		if (this.vEarR != null && this.vEarL != null) {
			this.vEarR.zRot -= a;
			this.vEarL.zRot += a;
		}
	}

	// ------------------------------------------------------------------ utilidades

	/** Mueve una parte suelta (cabeza, patas) para que siga al cuerpo cuando este gira o se desplaza. */
	protected static void seguir(final ModelPart parte, final ModelPart body) {
		float ang = body.xRot - body.getInitialPose().xRot();
		float dy = parte.getInitialPose().y() - body.getInitialPose().y();
		float dz = parte.getInitialPose().z() - body.getInitialPose().z();
		parte.y = body.y + dy * Mth.cos(ang) - dz * Mth.sin(ang);
		parte.z = body.z + dy * Mth.sin(ang) + dz * Mth.cos(ang);
	}

	/** Hace girar una parte suelta alrededor del eje del cuerpo (para revolcarse). */
	protected static void rodar(final ModelPart parte, final ModelPart body, final float ang) {
		float dx = parte.x - body.x;
		float dy = parte.y - body.y;
		parte.x = body.x + dx * Mth.cos(ang) - dy * Mth.sin(ang);
		parte.y = body.y + dx * Mth.sin(ang) + dy * Mth.cos(ang);
		parte.zRot += ang;
	}

	/** Las crías tienen la cabeza proporcionalmente más grande. */
	protected static void cabezaCria(final ModelPart cabeza, final AnimalRenderState s, final float factor) {
		if (s.isBaby) {
			cabeza.xScale = factor;
			cabeza.yScale = factor;
			cabeza.zScale = factor;
		}
	}

	/** Gira la cabeza hacia donde mira el animal, con límites. */
	protected static void mirar(final ModelPart cabeza, final AnimalRenderState s, final float maxArriba, final float maxLado) {
		cabeza.xRot += Mth.clamp(s.xRot, -maxArriba, maxArriba) * Mth.DEG_TO_RAD;
		cabeza.yRot += Mth.clamp(s.yRot, -maxLado, maxLado) * Mth.DEG_TO_RAD;
	}

	/**
	 * Paso de cuadrúpedo: patas en diagonal, con el cuerpo que sube y baja a cada paso, la cabeza que cabecea al
	 * compás y, al correr, un galope con el lomo que se ondula.
	 */
	protected void andar(final float pos, final float vel, final float amp, final float ritmo,
			final ModelPart delDer, final ModelPart delIzq, final ModelPart trasDer, final ModelPart trasIzq) {
		if (this.paso != null) {
			ModelPart suelta = primera(op("neck"), op("head"));
			this.paso.mover(pos, vel, Mth.clamp(amp, 0F, 1F), this.vBody, suelta, this.vNeck, this.vHead, this.vTail, this.vEarR, this.vEarL,
				delDer, delIzq, trasDer, trasIzq);
			return;
		}
		float a = Mth.cos(pos * ritmo) * amp * vel;
		delDer.xRot += a;
		trasIzq.xRot += a;
		delIzq.xRot -= a;
		trasDer.xRot -= a;
		if (!this.vidaComun) {
			return;
		}
		float paso = Math.abs(Mth.sin(pos * ritmo));
		float fase = pos * ritmo;
		if (this.pasoCuerpo != null) {   // el cuerpo se balancea hacia la pata que apoya y gira un poco con cada paso
			this.pasoCuerpo.zRot += Mth.cos(fase) * 0.04F * vel;
			this.pasoCuerpo.yRot += Mth.sin(fase) * 0.03F * vel;
		}
		if (this.vTail != null) {
			this.vTail.yRot += Mth.sin(fase) * 0.3F * vel;
		}
		if (this.vEarR != null) {   // las orejas rebotan con el paso
			this.vEarR.zRot += Mth.sin(fase * 2F) * 0.07F * vel;
		}
		if (this.vEarL != null) {
			this.vEarL.zRot -= Mth.sin(fase * 2F + 0.6F) * 0.07F * vel;
		}
		// la pata que avanza se levanta un poco del suelo
		delDer.y -= Math.max(0F, Mth.cos(fase)) * 0.5F * vel;
		trasIzq.y -= Math.max(0F, Mth.cos(fase)) * 0.5F * vel;
		delIzq.y -= Math.max(0F, -Mth.cos(fase)) * 0.5F * vel;
		trasDer.y -= Math.max(0F, -Mth.cos(fase)) * 0.5F * vel;
		if (this.pasoCuerpo != null) {
			this.pasoCuerpo.y -= paso * 0.6F * vel;
		}
		if (this.pasoCabeza != null) {
			this.pasoCabeza.xRot += Mth.sin(pos * ritmo * 2F) * 0.05F * vel;
		}
		float corre = Mth.clamp((vel - 0.55F) * 2.5F, 0F, 1F);
		if (corre > 0 && this.pasoCuerpo != null) {   // galope: el lomo cabecea y las patas se abren más
			this.pasoCuerpo.xRot += Mth.sin(pos * ritmo) * 0.09F * corre;
			delDer.xRot += a * 0.35F * corre;
			delIzq.xRot -= a * 0.35F * corre;
			if (this.pasoCabeza != null) {
				this.pasoCabeza.xRot -= Mth.sin(pos * ritmo) * 0.08F * corre;
			}
			if (this.vTail != null) {
				this.vTail.xRot -= 0.35F * corre;
			}
		}
	}

	/** Dobla las patas levantadas en las posturas propias (lamerse, afilarse, rascarse...), para que no queden tiesas. */
	protected void rodillas(final float peso) {
		if (this.paso == null) {
			return;
		}
		for (ModelPart pata : new ModelPart[] {this.vRf, this.vLf, this.vRh, this.vLh}) {
			boolean tumbada = pata.y - pata.getInitialPose().y() > 2.5F;
			if (!tumbada) {
				pata.getChild("shin").xRot += 0.6F * Paso.suave((-pata.xRot - 0.3F) / 0.6F) * peso;
			}
		}
	}

	/** Zarpazo: se agazapa echándose atrás, salta adelante con la pata extendida y vuelve a su sitio. a de 0 a 1. */
	protected void zarpazo(final float a) {
		if (a < 0) {
			return;
		}
		float carga = a < 0.4F ? Mth.sin(a / 0.4F * Mth.PI) : 0F;
		float golpe = a < 0.28F ? 0F : Mth.sin((a - 0.28F) / 0.72F * Mth.PI);
		float z = 1.6F * carga - 2.6F * golpe;
		this.vBody.z += z;
		this.vHead.z += z - 0.6F * golpe;
		this.vBody.y += 1.0F * carga;
		this.vHead.y += 1.6F * carga - 1.0F * golpe;
		this.vBody.xRot += 0.06F * carga - 0.10F * golpe;
		this.vHead.xRot += 0.15F * carga - 0.15F * golpe;
		this.vRf.z += z;
		this.vLf.z += z;
		this.vRf.y -= 2.0F * golpe;
		this.vRf.xRot += -0.5F * carga - 1.5F * golpe;
		this.vRf.zRot += 0.35F * carga - 0.25F * golpe;
		this.vLf.xRot += 0.25F * golpe;
		if (this.paso != null) {
			this.vRf.getChild("shin").xRot += 1.1F * carga + 0.15F * golpe;
			this.vRh.getChild("shin").xRot += 0.35F * carga;
			this.vLh.getChild("shin").xRot += 0.35F * carga;
		}
		this.vRh.xRot += 0.30F * golpe - 0.2F * carga;
		this.vLh.xRot += 0.30F * golpe - 0.2F * carga;
		if (this.vJaw != null) {
			this.vJaw.xRot += 0.75F * golpe;
		}
		if (this.vTail != null) {
			this.vTail.xRot += 0.35F * golpe;
		}
		orejas(0.35F * Math.max(carga, golpe));
	}

	/** Progreso (0..1) de una animación especial ya lanzada, o -1 si no está activa. */
	protected static float progreso(final net.minecraft.world.entity.AnimationState a, final float edad, final float duracionTicks) {
		if (!a.isStarted()) {
			return -1.0F;
		}
		float t = a.getTimeInMillis(edad) / 50.0F / duracionTicks;
		return t > 1.0F ? -1.0F : t;
	}

	/** Curva de ida y vuelta 0 → 1 → 0. */
	protected static float campana(final float t) {
		return t < 0 ? 0 : Mth.sin(t * Mth.PI);
	}

	/** Entra y sale suavemente al principio y al final de una animación (0..1). */
	protected static float entrada(final float t) {
		return t < 0 ? 0 : Paso.suave(Math.min(t, 1 - t) * 5F);
	}

	/** Golpe rápido: sube deprisa (preparación) y suelta de golpe. 0..1 → 0..1..0 con el pico al 35 %. */
	protected static float golpe(final float t) {
		if (t < 0) {
			return 0;
		}
		return t < 0.35F ? Mth.sin(t / 0.35F * Mth.HALF_PI) : Mth.cos((t - 0.35F) / 0.65F * Mth.HALF_PI);
	}

	protected static float onda(final float t, final float frec) {
		return Mth.sin(t * frec);
	}

	/**
	 * Vuelo natural para aves: cuerpo horizontal según suba o baje, aleteo con bajada fuerte y subida lenta,
	 * ratos de planeo con las alas abiertas, alas más largas al extenderse, cola que se abre y patas recogidas.
	 * Las alas en reposo cuelgan plegadas a los lados; zRot positivo abre el ala derecha.
	 */
	protected void volar(final AnimalRenderState s, final float vuelo, final ModelPart body, final ModelPart head,
			final ModelPart rw, final ModelPart lw, final ModelPart tail, final ModelPart rl, final ModelPart ll, final float frec,
			final float envergadura) {
		if (vuelo <= 0) {
			return;
		}
		float t = s.ageInTicks;
		float sube = Mth.clamp(s.velY * 6F, -1F, 1F);
		// planea cuando baja o va en llano un rato; aletea al subir o al despegar
		float ciclo = Mth.sin(t * 0.045F + s.semilla);
		boolean colibri = frec > 2F;   // aleteo rapidísimo: nunca planea y vuela casi de pie
		float aletea = colibri ? 1F : Mth.clamp(Math.max(sube, ciclo > -0.2F ? 1F : 0F), 0F, 1F);
		float ph = t * frec;
		float bajada = Mth.sin(ph);
		// bajada rápida y subida lenta: deformar la onda
		float ala = bajada > 0 ? bajada : bajada * 0.6F;
		float abierta = 1.45F;
		float giro = (abierta + ala * 0.75F) * aletea + (abierta + Mth.sin(t * 0.12F) * 0.06F) * (1 - aletea);
		rw.zRot += giro * vuelo;
		lw.zRot -= giro * vuelo;
		// en la bajada el ala va un poco adelante, en la subida se recoge atrás
		rw.yRot -= Mth.cos(ph) * 0.18F * aletea * vuelo;
		lw.yRot += Mth.cos(ph) * 0.18F * aletea * vuelo;
		rw.yScale = lw.yScale = 1.0F + (envergadura - 1.0F) * vuelo;
		// cuerpo horizontal, morro arriba al subir y abajo al bajar; sube un poco con cada aletazo
		float base = body.getInitialPose().xRot();   // cuánto viene ya inclinado el cuerpo posado
		float inclina = colibri ? 0.35F : (this.cuerpoVertical ? 1.3F : 0.08F) - base - sube * 0.3F;
		body.xRot += inclina * vuelo;
		body.y -= bajada * 0.5F * aletea * vuelo;
		body.zRot += s.ladeo * vuelo;   // se inclina hacia el lado al que gira
		// la cabeza y las patas sueltas siguen al cuerpo al tumbarse (si no, el cuello queda descolgado)
		if (head != null && !body.hasChild("head") && !body.hasChild("neck")) {
			seguir(head, body);
		}
		if (head != null) {
			head.xRot -= (inclina - 0.05F) * vuelo;   // la cabeza sigue mirando al frente
		}
		if (tail != null) {
			tail.xRot -= (0.2F + sube * 0.2F) * vuelo;
			tail.xScale = 1.0F + 0.35F * vuelo;      // abre la cola en abanico
		}
		if (rl != null && ll != null) {
			seguir(rl, body);
			seguir(ll, body);
			rl.xRot += 1.3F * vuelo;
			ll.xRot += 1.3F * vuelo;
		}
		if (this.alaDer == null) {
			return;
		}
		// alas extendidas: el brazo bate y la mano va con retraso; al subir se recoge un poco hacia atrás; al planear,
		// quietas y algo levantadas, con un leve temblor
		boolean abiertas = vuelo > 0.35F;
		this.alaDer.visible = this.alaIzq.visible = abiertas;
		rw.visible = lw.visible = !abiertas;
		if (!abiertas) {
			return;
		}
		float amp = colibri ? 1.1F : 0.75F;
		float brazo = Mth.sin(ph) * amp * aletea + (0.12F + Mth.sin(t * 0.11F) * 0.04F) * (1 - aletea);
		float mano = Mth.sin(ph - 1.0F) * amp * 0.8F * aletea + 0.08F * (1 - aletea);
		float recoge = Math.max(0F, -Mth.cos(ph)) * 0.45F * aletea;
		for (ModelPart lado : new ModelPart[] {this.alaDer, this.alaIzq}) {
			float l = lado == this.alaDer ? 1F : -1F;
			seguir(lado, body);
			lado.zRot = brazo * l + s.ladeo;
			lado.yRot = recoge * 0.4F * l;
			ModelPart punta = lado.getChild("tip");
			punta.zRot = mano * l;
			punta.yRot = recoge * l;
		}
	}
}
