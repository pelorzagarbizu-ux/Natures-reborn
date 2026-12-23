package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TucanLayer {
	private TucanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-2.0F, -2.25F, -3.0F, 4.0F, 4.5F, 3.0F)
				.texOffs(19, 11).addBox(-2.25F, -2.4F, -0.5F, 4.5F, 5.0F, 4.0F)
				.texOffs(0, 28).addBox(-1.625F, -1.6F, 2.75F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 20).addBox(-1.25F, -0.4F, -0.25F, 2.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 3.75F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(-2.3F, -2.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 4.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(16, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(2.3F, -2.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(44, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 4.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 11).addBox(-1.875F, -3.75F, -2.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(47, 20).addBox(-1.625F, 0.1F, -1.75F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 20).addBox(-1.0F, -3.0F, -8.0F, 2.0F, 2.0F, 6.0F)
				.texOffs(10, 28).addBox(-0.875F, -2.75F, -10.25F, 2.0F, 2.0F, 2.5F)
				.texOffs(0, 33).addBox(-0.75F, -1.75F, -11.0F, 1.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 14.9F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.8F, -0.05F, -8.0F, 1.5F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(39, 28).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.2F, 19.75F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(55, 28).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 28).addBox(-1.0F, 0.0F, -1.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(47, 28).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.2F, 19.75F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(59, 28).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 28).addBox(-1.0F, 0.0F, -1.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
