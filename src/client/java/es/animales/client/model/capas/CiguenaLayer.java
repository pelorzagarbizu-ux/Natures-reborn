package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiguenaLayer {
	private CiguenaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(45, 13).addBox(-2.375F, -2.5F, -4.25F, 5.0F, 5.0F, 3.5F)
				.texOffs(17, 13).addBox(-2.625F, -2.75F, -1.25F, 5.0F, 5.5F, 5.0F)
				.texOffs(33, 25).addBox(-1.875F, -2.0F, 3.25F, 4.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 5.0F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.0F, 8.5F),
			PartPose.offsetAndRotation(-2.6F, -2.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(19, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 8.5F),
			PartPose.offsetAndRotation(2.6F, -2.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 13).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.3F, -3.75F, -1.25F, 2.5F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.25F, -3.75F, 0.384F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(25, 25).addBox(-1.05F, -4.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-1.75F, -2.75F, -2.0F, 3.5F, 3.0F, 4.0F)
				.texOffs(0, 38).addBox(-0.8F, -1.1F, -4.5F, 1.5F, 1.0F, 3.0F)
				.texOffs(45, 25).addBox(-0.55F, -0.95F, -8.75F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -3.75F, 0.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(9, 38).addBox(-0.7F, -0.05F, -2.75F, 1.5F, 0.5F, 3.0F)
				.texOffs(12, 33).addBox(-0.45F, -0.1F, -6.75F, 1.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 33).addBox(-0.95F, -0.5F, -1.05F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 12.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 13).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 9.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 33).addBox(-1.2F, -0.15F, -1.9F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(30, 33).addBox(-0.95F, -0.5F, -1.05F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 12.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(41, 13).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 9.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(49, 33).addBox(-1.2F, -0.15F, -1.9F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
