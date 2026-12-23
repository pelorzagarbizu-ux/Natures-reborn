package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LiebreArticaLayer {
	private LiebreArticaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-2.375F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 0).addBox(-2.875F, -3.4F, -0.25F, 6.0F, 6.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.25F, -1.25F, -0.25F, 2.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.0F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 12).addBox(-2.25F, -2.75F, -3.75F, 4.5F, 5.0F, 4.5F)
				.texOffs(9, 28).addBox(-1.375F, -0.25F, -5.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 13.75F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(38, 12).addBox(-0.875F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(-1.15F, -2.5F, -0.4F, 0.0F, 0.0F, -0.1571F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(44, 12).addBox(-0.875F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(1.15F, -2.5F, -0.4F, 0.0F, 0.0F, 0.1571F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 22).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-1.35F, 17.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 22).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 28).addBox(-0.875F, 0.0F, -1.9F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 22).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(1.35F, 17.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 22).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 28).addBox(-0.875F, 0.0F, -1.9F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(23, 0).addBox(-1.2F, -2.25F, -2.25F, 2.5F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(-2.1F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 22).addBox(-0.8F, -1.0F, -1.0F, 1.5F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 12).addBox(-1.05F, 0.0F, -3.5F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-1.2F, -2.25F, -2.25F, 2.5F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(2.1F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 22).addBox(-0.8F, -1.0F, -1.0F, 1.5F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.05F, 0.0F, -3.5F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
