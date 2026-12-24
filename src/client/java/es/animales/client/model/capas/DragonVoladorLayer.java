package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class DragonVoladorLayer {
	private DragonVoladorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.375F, -1.1F, -3.5F, 3.0F, 2.5F, 4.0F)
				.texOffs(0, 9).addBox(-1.45F, -1.1F, 0.0F, 3.0F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_sail", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.15F, 0.0F, -2.5F, 0.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(-1.4F, -0.75F, -0.25F, 0.0F, 0.0F, 0.0698F));
		PartDefinition p3 = p2.addOrReplaceChild("right_sail_tip", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-0.2F, 0.0F, -2.5F, 0.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 2.7F, 0.0F, 0.0F, 0.0F, -3.0718F));
		PartDefinition p4 = p1.addOrReplaceChild("left_sail", CubeListBuilder.create()
				.texOffs(24, 0).addBox(0.0F, 0.0F, -2.5F, 0.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(1.4F, -0.75F, -0.25F, 0.0F, 0.0F, -0.0698F));
		PartDefinition p5 = p4.addOrReplaceChild("left_sail_tip", CubeListBuilder.create()
				.texOffs(36, 0).addBox(0.05F, 0.0F, -2.5F, 0.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 2.7F, 0.0F, 0.0F, 0.0F, 3.0718F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 9).addBox(-0.75F, -0.7F, -0.25F, 1.5F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.1F, 3.5F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(26, 9).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.05F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(38, 9).addBox(-0.35F, -0.35F, -0.25F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.05F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 9).addBox(-1.375F, -1.4F, -2.6F, 3.0F, 2.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(43, 16).addBox(-0.95F, -0.5F, -3.75F, 2.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("dewlap", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.125F, 0.0F, -1.0F, 0.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 1.117F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(4, 16).addBox(-0.95F, 0.05F, -3.1F, 2.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(31, 16).addBox(-1.4813F, -0.5225F, -0.57F, 2.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-1.25F, 21.0F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-1.275F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.0725F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 16).addBox(-1.7F, 0.0F, -1.3475F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(37, 16).addBox(-0.6012F, -0.5225F, -0.57F, 2.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(1.25F, 21.0F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 21).addBox(0.325F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.0725F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(57, 16).addBox(0.2F, 0.0F, -1.3475F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(15, 16).addBox(-1.5825F, -0.605F, -0.66F, 2.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-1.25F, 21.0F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 21).addBox(-1.35F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-1.75F, 0.0F, -1.455F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(23, 16).addBox(-0.7025F, -0.605F, -0.66F, 2.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(1.25F, 21.0F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 21).addBox(0.25F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(7, 21).addBox(0.15F, 0.0F, -1.455F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
