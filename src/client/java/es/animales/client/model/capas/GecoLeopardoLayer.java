package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GecoLeopardoLayer {
	private GecoLeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.875F, -1.4F, -4.0F, 4.0F, 3.0F, 3.5F)
				.texOffs(18, 0).addBox(-2.25F, -1.75F, -1.0F, 4.5F, 4.0F, 3.5F)
				.texOffs(15, 8).addBox(-1.8F, -1.4F, 2.25F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-1.0F, -1.0F, -0.4F, 2.0F, 2.0F, 2.0F)
				.texOffs(49, 0).addBox(-1.5F, -1.4F, 1.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 4.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(26, 8).addBox(-1.2F, -1.1F, -0.1F, 2.5F, 2.0F, 2.5F)
				.texOffs(30, 18).addBox(-0.625F, -0.6F, 2.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.45F, -1.9F, -3.25F, 5.0F, 3.5F, 4.0F)
				.texOffs(9, 13).addBox(-1.8F, -0.1F, -4.4F, 3.5F, 1.5F, 2.0F)
				.texOffs(16, 18).addBox(-2.4F, -2.3F, -2.9F, 1.5F, 1.0F, 2.0F)
				.texOffs(23, 18).addBox(0.8F, -2.3F, -2.9F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-1.7F, -0.05F, -3.6F, 3.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(36, 8).addBox(-1.9988F, -0.6875F, -0.75F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, 20.25F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 13).addBox(-1.725F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.675F, -0.0625F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(48, 13).addBox(-2.2F, 0.0F, -1.4125F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.375F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(45, 8).addBox(-0.7887F, -0.6875F, -0.75F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.6F, 20.25F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 13).addBox(0.475F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.675F, -0.0625F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(56, 13).addBox(0.3F, 0.0F, -1.4125F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.375F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(54, 8).addBox(-2.1F, -0.77F, -0.84F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, 20.25F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 13).addBox(-1.8F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.675F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.25F, 0.0F, -1.67F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.375F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-0.89F, -0.77F, -0.84F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.6F, 20.25F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 13).addBox(0.4F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.675F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 18).addBox(0.25F, 0.0F, -1.67F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.375F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
