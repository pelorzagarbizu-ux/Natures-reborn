package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ColibriLayer {
	private ColibriLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-1.3F, -1.4F, -1.75F, 2.5F, 3.0F, 2.0F)
				.texOffs(9, 6).addBox(-1.125F, -1.25F, 0.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, -0.733F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(17, 6).addBox(-1.1F, -0.3F, -0.25F, 1.0F, 0.5F, 3.0F)
				.texOffs(25, 6).addBox(0.1F, -0.3F, -0.25F, 1.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 2.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-0.5F, 0.0F, 0.0F, 0.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(-1.35F, -1.25F, -1.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(19, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(1.35F, -1.25F, -1.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(32, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -2.6F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(47, 0).addBox(-0.275F, -1.1F, -5.5F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 18.4F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 6).addBox(-0.25F, -0.05F, -3.9F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.55F, -1.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(33, 6).addBox(-0.45F, -0.5F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-0.6F, 21.75F, 0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(41, 6).addBox(-0.25F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(45, 6).addBox(-0.5F, 0.0F, -0.4F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(37, 6).addBox(-0.45F, -0.5F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.6F, 21.75F, 0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 6).addBox(-0.25F, -1.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(49, 6).addBox(-0.5F, 0.0F, -0.4F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
