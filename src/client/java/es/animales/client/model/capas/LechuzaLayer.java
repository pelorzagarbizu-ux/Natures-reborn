package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LechuzaLayer {
	private LechuzaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.55F, -2.4F, -4.0F, 5.0F, 5.0F, 3.5F)
				.texOffs(41, 15).addBox(-2.8F, -2.6F, -1.0F, 5.5F, 5.0F, 5.0F)
				.texOffs(17, 29).addBox(-2.0F, -2.0F, 3.25F, 4.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.25F, 0.25F, -1.1519F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-1.625F, -0.45F, -0.5F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -1.75F, 4.25F, 0.5585F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.9F, 0.0F, 0.0F, 1.0F, 4.5F, 10.0F),
			PartPose.offsetAndRotation(-2.8F, -2.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(22, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.5F, 10.0F),
			PartPose.offsetAndRotation(2.8F, -2.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 15).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(17, 15).addBox(-3.375F, -5.25F, -2.6F, 7.0F, 6.0F, 5.0F)
				.texOffs(47, 29).addBox(-2.625F, -5.8F, -1.8F, 5.0F, 1.0F, 3.5F)
				.texOffs(57, 38).addBox(-0.4F, -2.4F, -3.15F, 1.0F, 1.5F, 1.0F)
				.texOffs(29, 29).addBox(-2.5F, 0.1F, -2.1F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.4F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("lids", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-2.05F, -0.6F, 0.0F, 1.5F, 1.5F, 0.5F)
				.texOffs(4, 43).addBox(0.45F, -0.6F, 0.0F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(8, 43).addBox(-0.3F, -0.1F, -0.5F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -1.1F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(13, 38).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 19.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(29, 38).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(37, 38).addBox(-1.05F, 0.0F, -1.6F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(21, 38).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 19.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 38).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 38).addBox(-1.05F, 0.0F, -1.6F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
