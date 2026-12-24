package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LuciernagaLayer {
	private LuciernagaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-1.5F, -1.1F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(38, 7).addBox(-1.7F, -1.6F, -3.4F, 3.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 21.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 7).addBox(-1.5F, -0.9F, -1.5F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(19, 11).addBox(-0.175F, -0.15F, -2.6F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(-0.7F, -0.9F, -1.0F, -0.6981F, 0.5585F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(25, 11).addBox(-0.175F, -0.15F, -2.6F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.7F, -0.9F, -1.0F, -0.6981F, -0.5585F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.375F, -0.9F, 0.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(10, 11).addBox(-1.2F, -0.75F, 1.75F, 2.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 1.4F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("glow", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.475F, -1.0F, -0.3F, 3.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_elytron", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.9F, -0.35F, 0.0F, 2.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-0.1F, -1.35F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_elytron", CubeListBuilder.create()
				.texOffs(16, 0).addBox(0.0F, -0.35F, 0.0F, 2.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.1F, -1.35F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-6.0F, -0.1F, -1.6F, 6.0F, 0.0F, 3.5F),
			PartPose.offsetAndRotation(-0.4F, -1.0F, -0.4F, 0.0F, 1.4312F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(19, 7).addBox(0.0F, -0.1F, -1.6F, 6.0F, 0.0F, 3.5F),
			PartPose.offsetAndRotation(0.4F, -1.0F, -0.4F, 0.0F, -1.4312F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.2F, 0.5F, -1.1F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(24, 15).addBox(-1.64F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(31, 11).addBox(-2.6469F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.2F, 0.5F, -0.15F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-1.74F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(38, 11).addBox(-2.6976F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.2F, 0.5F, 0.8F, 0.0F, 0.6283F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(14, 15).addBox(-1.94F, -0.225F, -0.225F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(45, 11).addBox(-2.7989F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.2F, 0.5F, -1.1F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(32, 15).addBox(0.0F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(52, 11).addBox(-0.2F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.2F, 0.5F, -0.15F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(36, 15).addBox(0.0F, -0.225F, -0.225F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.2F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.2F, 0.5F, 0.8F, 0.0F, -0.6283F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(19, 15).addBox(0.0F, -0.225F, -0.225F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(7, 15).addBox(-0.2F, -0.175F, -0.175F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
