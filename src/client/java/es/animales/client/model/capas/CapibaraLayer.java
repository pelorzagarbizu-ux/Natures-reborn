package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CapibaraLayer {
	private CapibaraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-4.75F, -5.0F, -7.5F, 9.5F, 9.5F, 7.5F)
				.texOffs(0, 0).addBox(-5.25F, -5.5F, 0.0F, 10.5F, 10.0F, 8.0F)
				.texOffs(58, 18).addBox(-3.5F, -6.0F, 1.0F, 7.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(71, 0).addBox(-3.5F, -4.5F, -5.0F, 7.0F, 8.0F, 6.5F)
				.texOffs(98, 0).addBox(-2.875F, -1.75F, -9.25F, 6.0F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 28).addBox(-0.875F, -1.25F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -4.2F, -0.6F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(60, 28).addBox(-0.875F, -1.25F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -4.2F, -0.6F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(32, 18).addBox(-1.625F, -2.5F, -1.75F, 3.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(-2.9F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(83, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(45, 18).addBox(-1.625F, -2.5F, -1.75F, 3.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(2.9F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(93, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.75F, -3.0F, -2.25F, 3.5F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(-3.0F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(103, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(16, 18).addBox(-1.75F, -3.0F, -2.25F, 3.5F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(3.0F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(113, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
