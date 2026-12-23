package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EscorpionLayer {
	private EscorpionLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(19, 0).addBox(-2.5F, -1.6F, -3.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 0).addBox(-2.75F, -1.75F, 0.75F, 5.5F, 3.0F, 4.0F)
				.texOffs(47, 7).addBox(-2.0F, -1.4F, 4.5F, 4.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.0F, -1.4F, -1.75F, 4.0F, 2.5F, 2.0F)
				.texOffs(45, 28).addBox(-1.2F, 0.2F, -2.6F, 1.0F, 1.0F, 1.0F)
				.texOffs(49, 28).addBox(0.3F, 0.2F, -2.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 14).addBox(-1.2F, -1.08F, -0.3F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 6.4F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail2", CubeListBuilder.create()
				.texOffs(23, 14).addBox(-1.1F, -0.99F, -0.3F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail3", CubeListBuilder.create()
				.texOffs(33, 14).addBox(-1.05F, -0.945F, -0.3F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail4", CubeListBuilder.create()
				.texOffs(14, 7).addBox(-1.0F, -0.9F, -0.3F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.7F, 0.7679F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("stinger", CubeListBuilder.create()
				.texOffs(43, 14).addBox(-1.0F, -1.1F, -0.2F, 2.0F, 2.0F, 2.5F)
				.texOffs(24, 19).addBox(-0.45F, -0.1F, 1.9F, 1.0F, 1.0F, 1.5F)
				.texOffs(8, 30).addBox(-0.3F, 0.5F, 2.9F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.9F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(25, 7).addBox(-0.7F, -0.75F, -3.75F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(-1.9F, 0.1F, -2.75F, 0.0F, 0.9076F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-1.625F, -1.4F, -3.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(52, 14).addBox(0.4F, -0.75F, -6.25F, 1.0F, 1.5F, 3.0F)
				.texOffs(53, 28).addBox(0.225F, -0.5F, -6.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, 0.0F, -1.0821F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(8, 19).addBox(-0.7F, -0.6F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(57, 28).addBox(-0.325F, -0.45F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.9F, -0.1F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(36, 7).addBox(-0.7F, -0.75F, -3.75F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(1.9F, 0.1F, -2.75F, 0.0F, -0.9076F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.625F, -1.4F, -3.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(0, 19).addBox(-1.4F, -0.75F, -6.25F, 1.0F, 1.5F, 3.0F)
				.texOffs(0, 30).addBox(-0.975F, -0.5F, -6.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.4F, 0.0F, 1.0821F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(16, 19).addBox(-0.2F, -0.6F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(4, 30).addBox(-0.425F, -0.45F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.9F, -0.1F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.3F, -1.9F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(48, 26).addBox(-3.3F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-5.8073F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.3F, -0.55F, 0.0F, -0.1396F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-3.4F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(14, 24).addBox(-5.8707F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.1F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.3F, 0.8F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(9, 28).addBox(-3.6F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-5.9973F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.3F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.3F, 2.15F, 0.0F, 0.6981F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(28, 26).addBox(-3.8F, -0.475F, -0.475F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(29, 19).addBox(-6.124F, -0.375F, -0.375F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.3F, -1.9F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(18, 28).addBox(0.0F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(42, 24).addBox(-0.2F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.3F, -0.55F, 0.0F, 0.1396F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(27, 28).addBox(0.0F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.2F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.3F, 0.8F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(36, 28).addBox(0.0F, -0.475F, -0.475F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(14, 26).addBox(-0.2F, -0.375F, -0.375F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.3F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p35 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.3F, 2.15F, 0.0F, -0.6981F, 0.0F));
		PartDefinition p36 = p35.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(38, 26).addBox(0.0F, -0.475F, -0.475F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p37 = p36.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(44, 19).addBox(-0.2F, -0.375F, -0.375F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
