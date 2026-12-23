package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SalanganaLayer {
	private SalanganaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(26, 10).addBox(-1.625F, -1.6F, -2.5F, 3.0F, 3.5F, 2.5F)
				.texOffs(0, 10).addBox(-1.7F, -1.6F, -0.25F, 3.5F, 3.5F, 3.0F)
				.texOffs(53, 10).addBox(-1.25F, -1.1F, 2.25F, 2.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.4F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(37, 10).addBox(-1.525F, -0.3F, -0.25F, 1.0F, 0.5F, 3.0F)
				.texOffs(45, 10).addBox(0.275F, -0.3F, -0.25F, 1.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 3.1F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.6F, 0.0F, 0.0F, 0.5F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(-1.75F, -1.5F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 2.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(15, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(1.75F, -1.5F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 2.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(13, 10).addBox(-1.75F, -2.75F, -2.0F, 3.5F, 3.0F, 3.0F)
				.texOffs(27, 17).addBox(-0.5F, -0.75F, -2.6F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.4F, -1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.2F, -0.05F, -0.75F, 2.5F, 0.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.2F, -1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(9, 17).addBox(-0.625F, -0.5F, -0.625F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-0.8F, 21.9F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(31, 17).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(17, 17).addBox(-0.625F, 0.0F, -0.55F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(13, 17).addBox(-0.625F, -0.5F, -0.625F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.8F, 21.9F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 17).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-0.625F, 0.0F, -0.55F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
