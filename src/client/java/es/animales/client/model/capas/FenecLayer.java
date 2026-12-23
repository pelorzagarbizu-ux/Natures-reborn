package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FenecLayer {
	private FenecLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.25F, -4.5F, 4.0F, 4.5F, 5.0F)
				.texOffs(18, 0).addBox(-1.95F, -2.1F, 0.0F, 4.0F, 4.0F, 4.5F)
				.texOffs(40, 18).addBox(-1.5F, -1.5F, -5.0F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 10).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 4.0F, -0.5585F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.375F, -1.4F, -0.25F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.384F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 0).addBox(-2.625F, -2.75F, -3.25F, 5.0F, 4.0F, 4.0F)
				.texOffs(48, 18).addBox(-0.95F, -0.4F, -5.0F, 2.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(47, 10).addBox(-1.5F, -4.75F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(24, 24).addBox(-0.95F, -5.75F, -0.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, -2.3F, -0.8F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(55, 10).addBox(-1.5F, -4.75F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(30, 24).addBox(-0.95F, -5.75F, -0.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.9F, -2.3F, -0.8F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-1.25F, 18.0F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(56, 18).addBox(-0.875F, 0.0F, -1.45F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 18).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(1.25F, 18.0F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.875F, 0.0F, -1.45F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(16, 10).addBox(-0.95F, -1.5F, -1.4F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-1.2F, 17.75F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 24).addBox(-0.875F, 0.0F, -1.45F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(26, 10).addBox(-0.95F, -1.5F, -1.4F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(1.2F, 17.75F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-0.875F, 0.0F, -1.45F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
