package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AguilaLayer {
	private AguilaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(108, 0).addBox(-2.875F, -3.1F, -4.75F, 6.0F, 6.5F, 4.0F)
				.texOffs(84, 0).addBox(-3.375F, -3.4F, -1.25F, 7.0F, 7.0F, 5.0F)
				.texOffs(33, 18).addBox(-2.5F, -2.5F, 3.5F, 5.0F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 15.75F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-2.0F, -0.6F, -0.5F, 4.0F, 1.0F, 3.5F)
				.texOffs(72, 18).addBox(-2.5F, -0.45F, 2.5F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.25F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 6.5F, 11.0F),
			PartPose.offsetAndRotation(-3.4F, -3.4F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 7.5F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 6.5F, 11.0F),
			PartPose.offsetAndRotation(3.4F, -3.4F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(66, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 7.5F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(17, 18).addBox(-2.125F, -3.0F, -2.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.9F, -3.1F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -3.25F, -2.4F, 4.0F, 4.0F, 4.5F)
				.texOffs(23, 27).addBox(-2.15F, -3.4F, -2.8F, 1.5F, 1.0F, 3.0F)
				.texOffs(32, 27).addBox(0.65F, -3.4F, -2.8F, 1.5F, 1.0F, 3.0F)
				.texOffs(41, 27).addBox(-0.75F, -1.25F, -4.1F, 1.5F, 1.5F, 2.0F)
				.texOffs(62, 27).addBox(-0.5F, -1.0F, -4.9F, 1.0F, 1.0F, 1.0F)
				.texOffs(66, 27).addBox(-0.375F, 0.0F, -4.85F, 1.0F, 1.0F, 1.0F)
				.texOffs(14, 27).addBox(-1.5F, -2.25F, 1.5F, 3.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -0.4F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(56, 27).addBox(-0.55F, -0.05F, -1.75F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 18).addBox(-1.375F, -0.5F, -1.625F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 18.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 27).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(105, 18).addBox(-1.45F, 0.0F, -2.4F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(60, 18).addBox(-1.375F, -0.5F, -1.625F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 18.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.45F, 0.0F, -2.4F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
