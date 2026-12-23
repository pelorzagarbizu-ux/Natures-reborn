package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AvestruzLayer {
	private AvestruzLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-3.75F, -3.5F, -6.5F, 7.5F, 7.5F, 5.0F)
				.texOffs(0, 0).addBox(-4.625F, -4.25F, -2.5F, 9.0F, 9.0F, 6.5F)
				.texOffs(25, 16).addBox(-3.875F, -3.5F, 3.25F, 8.0F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.5F, -1.5F, -0.5F, 5.0F, 4.0F, 3.0F)
				.texOffs(28, 29).addBox(-3.0F, -0.75F, 1.75F, 6.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 6.0F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 6.0F, 9.5F),
			PartPose.offsetAndRotation(-4.6F, -3.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(73, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 5.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(52, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 6.0F, 9.5F),
			PartPose.offsetAndRotation(4.6F, -3.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(92, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 5.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(16, 29).addBox(-1.625F, -2.5F, -1.75F, 3.0F, 4.0F, 3.0F)
				.texOffs(112, 16).addBox(-1.05F, -7.75F, -1.1F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -6.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(88, 16).addBox(-0.95F, -6.75F, -0.95F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -7.25F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(96, 16).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 3.5F, 4.0F)
				.texOffs(70, 29).addBox(-1.5F, -0.9F, -4.25F, 3.0F, 1.0F, 2.5F)
				.texOffs(81, 29).addBox(-1.25F, -3.6F, -1.25F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(92, 29).addBox(-1.3F, -0.1F, -2.3F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 16).addBox(-1.625F, -0.5F, -1.875F, 3.0F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(-2.4F, 10.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(76, 16).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(44, 29).addBox(-1.2F, 0.0F, -2.55F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(62, 16).addBox(-1.625F, -0.5F, -1.875F, 3.0F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(2.4F, 10.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 16).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(57, 29).addBox(-1.2F, 0.0F, -2.55F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
