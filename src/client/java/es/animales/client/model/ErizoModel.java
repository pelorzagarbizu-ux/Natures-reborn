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
	private final KeyframeAnimation olisquear;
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
		this.olisquear = ErizoAnimaciones.OLISQUEAR.bake(root);
		this.enrollar = ErizoAnimaciones.ENROLLAR.bake(root);
	}

	@Override
	public void setupAnim(final ErizoRenderState state) {
		super.setupAnim(state);
		boolean bola = state.bola;
		this.body.visible = !bola;
		for (ModelPart pata : this.patas) {
			pata.visible = !bola;
		}
		this.ball.visible = bola;

		if (bola) {
			this.enrollar.apply(state.enrollarAnimationState, state.ageInTicks);
			// tiembla un poquito, asustado
			this.ball.zRot += Mth.sin(state.ageInTicks * 1.7F) * 0.03F;
			return;
		}

		this.head.xRot = Mth.clamp(state.xRot, -25.0F, 30.0F) * Mth.DEG_TO_RAD;
		this.head.yRot = Mth.clamp(state.yRot, -40.0F, 40.0F) * Mth.DEG_TO_RAD;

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
		this.olisquear.apply(state.olisquearAnimationState, state.ageInTicks);
	}
}
