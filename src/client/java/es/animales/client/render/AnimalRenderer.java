package es.animales.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import es.animales.AnimalesMod;
import es.animales.client.model.AnimalModel;
import es.animales.entity.AnimalBase;
import java.util.function.Function;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

/** Renderizador común: el modelo y la textura cambian según el animal. */
public class AnimalRenderer<T extends AnimalBase> extends MobRenderer<T, AnimalRenderState, AnimalModel> {
	/** Los que llevan algo que brilla en la oscuridad (textura id_luz.png). */
	private static final java.util.Set<String> CON_LUZ = java.util.Set.of("rape_abisal", "luciernaga");
	private LuzLayer luz;
	private final Identifier textura;
	private final Identifier texturaCria;
	private final Identifier[] variantes;
	private final float escala;
	private final boolean conCria;

	public AnimalRenderer(final EntityRendererProvider.Context ctx, final String id, final ModelLayerLocation capa,
			final Function<ModelPart, AnimalModel> modelo, final float sombra, final float escala, final boolean conCria) {
		super(ctx, modelo.apply(ctx.bakeLayer(capa)), sombra);
		this.conCria = conCria;
		this.textura = AnimalesMod.id("textures/entity/" + id + "/" + id + ".png");
		this.texturaCria = conCria ? AnimalesMod.id("textures/entity/" + id + "/" + id + "_cria.png") : this.textura;
		this.variantes = new Identifier[] { this.textura, AnimalesMod.id("textures/entity/" + id + "/" + id + "_1.png"),
			AnimalesMod.id("textures/entity/" + id + "/" + id + "_2.png"),
			AnimalesMod.id("textures/entity/" + id + "/" + id + "_3.png") };
		this.escala = escala;
		if (CON_LUZ.contains(id)) {
			this.luz = new LuzLayer(this, k -> AnimalesMod.id("textures/entity/" + id + "/" + id + "_luz_" + k + ".png"));
			this.addLayer(this.luz);
		}
	}

	@Override
	public AnimalRenderState createRenderState() {
		return new AnimalRenderState();
	}

	@Override
	public void extractRenderState(final T e, final AnimalRenderState s, final float pt) {
		super.extractRenderState(e, s, pt);
		s.ataque.copyFrom(e.ataque);
		for (int i = 0; i < s.especial.length; i++) {
			s.especial[i].copyFrom(e.especial[i]);
		}
		for (int i = 0; i < s.valor.length; i++) {
			s.valor[i] = e.valorRender(i, pt);
		}
		float peso = e.pesoAccion(pt);
		s.pesoAccion = peso * peso * (3F - 2F * peso);   // entra y sale de cada postura con suavidad
		s.accion = s.pesoAccion > 0.02F ? e.ultimaAccion() : 0;
		s.accionViva = e.accion() != 0 && e.accion() == s.accion;
		s.edadAccion = e.edadAccion(pt);
		s.agresivo = e.isAggressive();
		s.variante = e.variantes() > 1 ? Math.min(3, e.variante()) : 0;
		s.tinte = e.tinte();
		s.sentado = e.isInSittingPose();
		s.ladeo = net.minecraft.util.Mth.clamp(net.minecraft.util.Mth.wrapDegrees(e.yBodyRot - e.yBodyRotO) * 0.05F, -0.5F, 0.5F);
		s.subido = e.subidoAlDueno();
		s.macho = e instanceof es.animales.entity.Leon l && l.macho();
		s.brazo = e instanceof es.animales.entity.EstrellaMar m ? m.brazo() : 0;
		s.semilla = e.getId();
		s.hora = e.level().getGameTime() % 24000L + pt;
		net.minecraft.world.phys.Vec3 d = e.getDeltaMovement();
		s.velY = (float) d.y;
		s.velH = (float) d.horizontalDistance();
		s.enSuelo = e.onGround() || e.isInWater();
		s.nadando = e.isInWater() && !e.onGround() && !e.isPassenger();
		s.nadoVel = Math.min(1F, s.velH * 12F);
		s.golpe = e.hurtTime > 0 ? Math.max(0F, (e.hurtTime - pt) / 10F) : 0F;
	}

	@Override
	protected int getModelTint(final AnimalRenderState s) {
		return s.tinte == -1 ? super.getModelTint(s) : s.tinte;
	}

	/** Si lo llevas en el hombro y miras en primera persona, no se dibuja (no te tapa la vista). */
	@Override
	public boolean shouldRender(final T e, final net.minecraft.client.renderer.culling.Frustum f, final double x, final double y, final double z, final float pt) {
		net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
		if (e.subidoAlDueno() && e.getOwner() == mc.getCameraEntity() && mc.options.getCameraType().isFirstPerson()) {
			return false;
		}
		return super.shouldRender(e, f, x, y, z, pt);
	}

	@Override
	protected void scale(final AnimalRenderState s, final PoseStack pose) {
		float e = this.escala * s.ageScale;
		if (e != 1.0F) {
			pose.scale(e, e, e);
		}
	}

	@Override
	public Identifier getTextureLocation(final AnimalRenderState s) {
		if (this.luz != null) {
			this.luz.variante(s.variante);
		}
		return s.isBaby && this.conCria ? this.texturaCria : this.variantes[s.variante];
	}
}
