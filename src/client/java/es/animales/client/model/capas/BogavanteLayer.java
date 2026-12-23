package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BogavanteLayer {
	private BogavanteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.875F, -2.0F, -4.6F, 4.0F, 3.5F, 5.0F)
				.texOffs(18, 0).addBox(-2.0F, -2.1F, 0.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 16).addBox(-1.375F, -1.4F, -1.9F, 3.0F, 2.5F, 2.5F)
				.texOffs(0, 32).addBox(-0.35F, -1.3F, -3.6F, 0.5F, 0.5F, 2.0F)
				.texOffs(24, 35).addBox(-0.9F, 0.7F, -2.5F, 0.5F, 1.0F, 1.0F)
				.texOffs(27, 35).addBox(0.3F, 0.7F, -2.5F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -4.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(30, 35).addBox(-0.275F, -0.9F, -0.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(8, 35).addBox(-0.525F, -1.5F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.95F, -1.0F, -1.4F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(32, 35).addBox(-0.275F, -0.9F, -0.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(12, 35).addBox(-0.525F, -1.5F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.95F, -1.0F, -1.4F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p5 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-0.25F, -0.25F, -3.6F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(-1.2F, -0.3F, -1.7F, -0.6632F, 0.4189F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_antenna_mid", CubeListBuilder.create()
				.texOffs(22, 22).addBox(-0.19F, -0.18F, -4.5F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, -0.4538F, 0.1396F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_antenna_tip", CubeListBuilder.create()
				.texOffs(32, 22).addBox(-0.14F, -0.13F, -4.5F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.4F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p8 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(9, 27).addBox(-0.25F, -0.25F, -3.6F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(1.2F, -0.3F, -1.7F, -0.6632F, -0.4189F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_antenna_mid", CubeListBuilder.create()
				.texOffs(42, 22).addBox(-0.19F, -0.18F, -4.5F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, -0.4538F, -0.1396F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_antenna_tip", CubeListBuilder.create()
				.texOffs(52, 22).addBox(-0.14F, -0.13F, -4.5F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.4F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(15, 9).addBox(-1.875F, -1.5F, -0.3F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tail_a", CubeListBuilder.create()
				.texOffs(32, 16).addBox(-1.75F, -1.4F, -0.3F, 3.5F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.3F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("tail_b", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.6F, -1.28F, -0.3F, 3.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.3F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tail_c", CubeListBuilder.create()
				.texOffs(11, 22).addBox(-1.375F, -1.1F, -0.3F, 3.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.3F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fan0", CubeListBuilder.create()
				.texOffs(18, 27).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p14.addOrReplaceChild("fan1", CubeListBuilder.create()
				.texOffs(27, 27).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(-1.0F, 0.0F, 1.6F, 0.0F, -0.4538F, 0.0F));
		PartDefinition p17 = p14.addOrReplaceChild("fan2", CubeListBuilder.create()
				.texOffs(36, 27).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(1.0F, 0.0F, 1.6F, 0.0F, 0.4538F, 0.0F));
		PartDefinition p18 = p14.addOrReplaceChild("fan3", CubeListBuilder.create()
				.texOffs(45, 27).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 0.0F, 1.6F, 0.0F, -0.9425F, 0.0F));
		PartDefinition p19 = p14.addOrReplaceChild("fan4", CubeListBuilder.create()
				.texOffs(54, 27).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 0.0F, 1.6F, 0.0F, 0.9425F, 0.0F));
		PartDefinition p20 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(40, 9).addBox(-0.65F, -0.6F, -3.4F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 0.3F, -4.4F, 0.1047F, 0.7679F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.175F, -1.595F, -3.5F, 4.5F, 3.0F, 4.0F)
				.texOffs(28, 9).addBox(-1.9937F, -1.0875F, -6.9F, 2.0F, 2.0F, 4.0F)
				.texOffs(16, 35).addBox(-1.1975F, -0.4F, -7.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(51, 9).addBox(-0.4887F, -0.87F, -3.6F, 1.5F, 1.5F, 4.0F)
				.texOffs(50, 37).addBox(-0.1F, -0.35F, -1.0F, 0.5F, 0.5F, 0.5F)
				.texOffs(52, 37).addBox(-0.1F, -0.35F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(54, 37).addBox(-0.1F, -0.35F, -2.8F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.2325F, -0.1F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.65F, -0.6F, -3.4F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 0.3F, -4.4F, 0.1047F, -0.7679F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.65F, -1.21F, -3.5F, 3.5F, 2.5F, 4.0F)
				.texOffs(11, 16).addBox(0.0275F, -0.825F, -6.9F, 1.5F, 1.5F, 4.0F)
				.texOffs(20, 35).addBox(0.205F, -0.4F, -7.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(22, 16).addBox(-0.7225F, -0.66F, -3.6F, 1.0F, 1.5F, 4.0F)
				.texOffs(56, 37).addBox(-0.4F, -0.35F, -1.0F, 0.5F, 0.5F, 0.5F)
				.texOffs(58, 37).addBox(-0.4F, -0.35F, -1.9F, 0.5F, 0.5F, 0.5F)
				.texOffs(60, 37).addBox(-0.4F, -0.35F, -2.8F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-0.935F, -0.1F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.8F, -2.75F, 0.0F, -0.4538F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(5, 32).addBox(-2.82F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(34, 35).addBox(-4.3785F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.8F, -1.25F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(13, 32).addBox(-3.02F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(44, 35).addBox(-4.488F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.8F, 0.25F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(21, 32).addBox(-3.02F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(54, 35).addBox(-4.488F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p35 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.8F, 1.75F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p36 = p35.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(29, 32).addBox(-2.82F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p37 = p36.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-4.3785F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p38 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.8F, -2.75F, 0.0F, 0.4538F, 0.0F));
		PartDefinition p39 = p38.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(37, 32).addBox(0.0F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p40 = p39.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(10, 37).addBox(-0.2F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p41 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.8F, -1.25F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p42 = p41.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(45, 32).addBox(0.0F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p43 = p42.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(20, 37).addBox(-0.2F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p44 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.8F, 0.25F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p45 = p44.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(53, 32).addBox(0.0F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p46 = p45.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(30, 37).addBox(-0.2F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p47 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.8F, 1.75F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p48 = p47.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(0, 35).addBox(0.0F, -0.375F, -0.375F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p49 = p48.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(40, 37).addBox(-0.2F, -0.275F, -0.275F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
