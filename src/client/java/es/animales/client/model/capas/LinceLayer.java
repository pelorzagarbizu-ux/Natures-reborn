package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LinceLayer {
	private LinceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.75F, -8.5F, 7.0F, 8.0F, 7.5F)
				.texOffs(0, 16).addBox(-3.25F, -3.5F, -1.0F, 6.5F, 7.0F, 4.5F)
				.texOffs(29, 0).addBox(-3.5F, -4.25F, 2.5F, 7.0F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 28).addBox(-1.25F, -1.25F, 0.0F, 2.5F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 7.5F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(85, 28).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(87, 0).addBox(-3.75F, -3.75F, -5.0F, 7.5F, 6.0F, 6.0F)
				.texOffs(60, 28).addBox(-1.75F, -0.25F, -7.0F, 3.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(72, 28).addBox(-1.5F, 0.25F, -2.5F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_beard", CubeListBuilder.create()
				.texOffs(50, 16).addBox(-1.0F, -1.5F, -2.25F, 1.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-3.9F, 1.5F, -2.0F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p7 = p4.addOrReplaceChild("left_beard", CubeListBuilder.create()
				.texOffs(61, 16).addBox(-0.5F, -1.5F, -2.25F, 1.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(3.9F, 1.5F, -2.0F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p8 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(95, 28).addBox(-1.25F, -2.5F, -0.5F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.4F, -2.2F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p9 = p8.addOrReplaceChild("right_tuft", CubeListBuilder.create()
				.texOffs(109, 28).addBox(-0.25F, -2.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(102, 28).addBox(-1.25F, -2.5F, -0.5F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.4F, -2.2F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p11 = p10.addOrReplaceChild("left_tuft", CubeListBuilder.create()
				.texOffs(111, 28).addBox(-0.25F, -2.0F, -0.25F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 16).addBox(-1.625F, -3.0F, -1.75F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(-2.0F, 13.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(112, 16).addBox(-1.875F, 0.0F, -2.25F, 4.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(36, 16).addBox(-1.625F, -3.0F, -1.75F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(2.0F, 13.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.875F, 0.0F, -2.25F, 4.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(55, 0).addBox(-1.625F, -3.0F, -2.25F, 3.0F, 8.5F, 5.0F),
			PartPose.offsetAndRotation(-2.0F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(92, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 28).addBox(-1.875F, 0.0F, -2.5F, 4.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(71, 0).addBox(-1.625F, -3.0F, -2.25F, 3.0F, 8.5F, 5.0F),
			PartPose.offsetAndRotation(2.0F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(102, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 28).addBox(-1.875F, 0.0F, -2.5F, 4.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
