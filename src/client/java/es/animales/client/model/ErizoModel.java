package es.animales.client.model;

import es.animales.client.anim.ErizoAnimaciones;
import es.animales.client.render.ErizoRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class ErizoModel extends EntityModel<ErizoRenderState> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart spines;
	private final ModelPart ball;
	private final ModelPart[] patas;
	private final KeyframeAnimation andar;
	private final ModelPart hocico;
	private final ModelPart lengua;
	private final ModelPart morrito;
	private final KeyframeAnimation olfatear;
	private final KeyframeAnimation escarbar;
	private final KeyframeAnimation untarse;
	private final KeyframeAnimation resoplar;
	private final KeyframeAnimation dormir;
	private final KeyframeAnimation enrollar;

	public ErizoModel(final ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.head = this.body.getChild("head");
		this.spines = this.body.getChild("spines");
		this.ball = root.getChild("ball");
		this.patas = new ModelPart[] {
			root.getChild("right_front_leg"), root.getChild("left_front_leg"),
			root.getChild("right_hind_leg"), root.getChild("left_hind_leg")
		};
		this.andar = ErizoAnimaciones.ANDAR.bake(root);
		this.hocico = this.head.getChild("hocico");
		this.lengua = this.head.getChild("lengua");
		this.morrito = this.ball.getChild("morrito");
		this.olfatear = ErizoAnimaciones.OLFATEAR.bake(root);
		this.escarbar = ErizoAnimaciones.ESCARBAR.bake(root);
		this.untarse = ErizoAnimaciones.UNTARSE.bake(root);
		this.resoplar = ErizoAnimaciones.RESOPLAR.bake(root);
		this.dormir = ErizoAnimaciones.DORMIR.bake(root);
		this.enrollar = ErizoAnimaciones.ENROLLAR.bake(root);
	}

	@Override
	public void setupAnim(final ErizoRenderState state) {
		super.setupAnim(state);
		boolean dormido = state.dormirAnimationState.isStarted();
		boolean bola = state.bola || dormido;
		this.body.visible = !bola;
		for (ModelPart pata : this.patas) {
			pata.visible = !bola;
		}
		this.ball.visible = bola;
		this.morrito.visible = dormido && !state.bola;
		this.lengua.visible = state.untarseAnimationState.isStarted();

		if (state.bola) {
			this.enrollar.apply(state.enrollarAnimationState, state.ageInTicks);
			// tiembla un poquito, asustado
			this.ball.zRot += Mth.sin(state.ageInTicks * 1.7F) * 0.03F;
			return;
		}
		if (dormido) {
			this.dormir.apply(state.dormirAnimationState, state.ageInTicks);
			return;
		}

		boolean ocupado = state.olfatearAnimationState.isStarted() || state.escarbarAnimationState.isStarted()
			|| state.untarseAnimationState.isStarted() || state.resoplarAnimationState.isStarted();
		if (!ocupado) {
			this.head.xRot = Mth.clamp(state.xRot, -25.0F, 30.0F) * Mth.DEG_TO_RAD;
			this.head.yRot = Mth.clamp(state.yRot, -40.0F, 40.0F) * Mth.DEG_TO_RAD;
			// el hocico nunca está quieto del todo
			this.hocico.y += Math.max(0.0F, Mth.sin(state.ageInTicks * 0.9F)) * 0.15F * Math.max(0.0F, Mth.sin(state.ageInTicks * 0.07F));
		}

		// respiración: las púas suben y bajan muy despacio
		float respira = Mth.sin(state.ageInTicks * 0.09F) * 0.025F;
		this.spines.yScale = 1.0F + respira;
		this.spines.xScale = 1.0F + respira * 0.5F;

		if (state.sentado) {
			this.body.y += 1.5F;
			this.patas[0].xRot = -1.45F;
			this.patas[1].xRot = -1.45F;
			this.patas[2].xRot = 1.45F;
			this.patas[3].xRot = 1.45F;
			for (ModelPart pata : this.patas) {
				pata.y += 0.8F;
			}
		} else {
			this.andar.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 6.0F, 3.0F);
		}
		this.olfatear.apply(state.olfatearAnimationState, state.ageInTicks);
		this.escarbar.apply(state.escarbarAnimationState, state.ageInTicks);
		this.untarse.apply(state.untarseAnimationState, state.ageInTicks);
		this.resoplar.apply(state.resoplarAnimationState, state.ageInTicks);
	}
}
