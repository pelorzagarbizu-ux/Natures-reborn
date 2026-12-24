package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ZorroVoladorLayer {
	private ZorroVoladorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(17, 15).addBox(-2.0F, -1.9F, -2.75F, 4.0F, 4.0F, 3.0F)
				.texOffs(31, 15).addBox(-1.75F, -1.6F, -0.25F, 3.5F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, 0.25F, -1.0123F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(8, 22).addBox(-1.25F, -0.25F, -0.25F, 2.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-0.5F, 0.0F, 0.0F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(-2.0F, -1.75F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 5.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(43, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(2.0F, -1.75F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(14, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 5.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 15).addBox(-1.7812F, -2.945F, -1.6625F, 3.5F, 3.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, -1.6F, -3.9F, 2.0F, 2.0F, 2.0F)
				.texOffs(56, 22).addBox(-0.55F, -1.75F, -4.2F, 1.0F, 1.0F, 0.5F)
				.texOffs(0, 15).addBox(-2.3F, -0.3F, -2.1F, 4.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 16.9F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(17, 22).addBox(-0.7F, -1.3F, -0.4F, 1.5F, 1.5F, 1.0F)
				.texOffs(59, 22).addBox(-0.4F, -1.8F, -0.3F, 1.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.14F, -2.755F, -0.2F, -0.1396F, 0.0F, -0.1745F));
		PartDefinition p9 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(22, 22).addBox(-0.7F, -1.3F, -0.4F, 1.5F, 1.5F, 1.0F)
				.texOffs(0, 26).addBox(-0.4F, -1.8F, -0.3F, 1.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.14F, -2.755F, -0.2F, -0.1396F, 0.0F, 0.1745F));
		PartDefinition p10 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(39, 22).addBox(-0.875F, 0.0F, -1.1F, 2.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.38F, -1.425F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(27, 22).addBox(-0.6F, -0.5F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-0.9F, 21.6F, 0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 22).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 22).addBox(-0.625F, 0.0F, -0.45F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(31, 22).addBox(-0.6F, -0.5F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.9F, 21.6F, 0.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 22).addBox(-0.3F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 22).addBox(-0.625F, 0.0F, -0.45F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
