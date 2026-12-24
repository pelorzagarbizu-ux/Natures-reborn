package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GambaMantisLayer {
	private GambaMantisLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(15, 0).addBox(-1.625F, -1.75F, -3.6F, 3.0F, 3.0F, 4.0F)
				.texOffs(0, 0).addBox(-1.7F, -1.5F, 0.2F, 3.5F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(37, 7).addBox(-1.375F, -1.3F, -2.1F, 3.0F, 2.5F, 2.5F)
				.texOffs(57, 17).addBox(-0.75F, -1.1F, -2.9F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(10, 21).addBox(-0.35F, -1.4F, -0.35F, 0.5F, 1.5F, 0.5F)
				.texOffs(25, 17).addBox(-0.8F, -3.1F, -0.9F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.0F, -1.0F, -1.6F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(12, 21).addBox(-0.35F, -1.4F, -0.35F, 0.5F, 1.5F, 0.5F)
				.texOffs(31, 17).addBox(-0.8F, -3.1F, -0.9F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.0F, -1.0F, -1.6F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p5 = p2.addOrReplaceChild("right_scale", CubeListBuilder.create()
				.texOffs(37, 17).addBox(-0.875F, -0.12F, -3.0F, 2.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(-1.2F, 0.3F, -2.0F, 0.0F, 0.6981F, -0.1745F));
		PartDefinition p6 = p2.addOrReplaceChild("left_scale", CubeListBuilder.create()
				.texOffs(47, 17).addBox(-0.875F, -0.12F, -3.0F, 2.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(1.2F, 0.3F, -2.0F, 0.0F, -0.6981F, 0.1745F));
		PartDefinition p7 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(29, 0).addBox(-0.175F, -0.15F, -5.0F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(-0.5F, -0.5F, -2.2F, -0.5934F, 0.3491F, 0.0F));
		PartDefinition p8 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.175F, -0.15F, -5.0F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.5F, -0.5F, -2.2F, -0.5934F, -0.3491F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(13, 7).addBox(-1.8F, -1.296F, -0.3F, 3.5F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tail_a", CubeListBuilder.create()
				.texOffs(51, 0).addBox(-1.875F, -1.35F, -0.3F, 4.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.2F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("tail_b", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.875F, -1.35F, -0.3F, 4.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.2F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tail_c", CubeListBuilder.create()
				.texOffs(25, 7).addBox(-1.75F, -1.26F, -0.3F, 3.5F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.2F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("fan0", CubeListBuilder.create()
				.texOffs(28, 12).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p12.addOrReplaceChild("fan1", CubeListBuilder.create()
				.texOffs(37, 12).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(-1.2F, 0.0F, 1.6F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p15 = p12.addOrReplaceChild("fan2", CubeListBuilder.create()
				.texOffs(46, 12).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(1.2F, 0.0F, 1.6F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p16 = p12.addOrReplaceChild("fan3", CubeListBuilder.create()
				.texOffs(55, 12).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(-1.8F, 0.0F, 1.6F, 0.0F, -1.0821F, 0.0F));
		PartDefinition p17 = p12.addOrReplaceChild("fan4", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.75F, -0.25F, -0.2F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(1.8F, 0.0F, 1.6F, 0.0F, 1.0821F, 0.0F));
		PartDefinition p18 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(48, 7).addBox(-0.65F, -0.7F, -3.2F, 1.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(-1.75F, 1.0F, -3.6F, -0.384F, 0.1396F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(10, 12).addBox(-0.8F, -0.75F, -3.0F, 1.5F, 1.5F, 3.0F)
				.texOffs(9, 17).addBox(-1.05F, -1.0F, -0.75F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 2.234F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.25F, -0.25F, -1.9F, 0.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-0.65F, -0.7F, -3.2F, 1.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(1.75F, 1.0F, -3.6F, -0.384F, -0.1396F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(19, 12).addBox(-0.8F, -0.75F, -3.0F, 1.5F, 1.5F, 3.0F)
				.texOffs(17, 17).addBox(-1.05F, -1.0F, -0.75F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 2.234F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(5, 21).addBox(-0.25F, -0.25F, -1.9F, 0.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.4F, 0.8F, -1.0F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(22, 24).addBox(-2.4F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-4.5653F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.2F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p27 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.4F, 0.8F, 0.7F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-2.4F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p29 = p28.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(25, 21).addBox(-4.5653F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.2F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p30 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.4F, 0.8F, 2.4F, 0.0F, 0.384F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(34, 24).addBox(-2.4F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p32 = p31.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(36, 21).addBox(-4.5653F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.2F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p33 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.4F, 0.8F, -1.0F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p34 = p33.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(40, 24).addBox(0.0F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p35 = p34.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(47, 21).addBox(-0.2F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p36 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.4F, 0.8F, 0.7F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p37 = p36.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(46, 24).addBox(0.0F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p38 = p37.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.2F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p39 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.4F, 0.8F, 2.4F, 0.0F, -0.384F, 0.0F));
		PartDefinition p40 = p39.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(52, 24).addBox(0.0F, -0.35F, -0.35F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p41 = p40.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(11, 24).addBox(-0.2F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
