package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CaracalLayer {
	private CaracalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.125F, -3.5F, -8.0F, 6.0F, 7.0F, 7.5F)
				.texOffs(105, 0).addBox(-2.875F, -3.25F, -0.75F, 6.0F, 6.0F, 4.5F)
				.texOffs(27, 0).addBox(-3.125F, -3.9F, 2.75F, 6.0F, 7.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 11.75F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(71, 15).addBox(-0.875F, -0.9F, -0.25F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.75F, 7.75F, -0.733F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(58, 15).addBox(-0.8F, -0.8F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, 0.384F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-3.125F, -3.5F, -4.5F, 6.0F, 5.5F, 5.5F)
				.texOffs(37, 25).addBox(-1.625F, -0.25F, -6.25F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.25F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(25, 25).addBox(-1.375F, 0.25F, -2.25F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(13, 25).addBox(-1.125F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -3.2F, -1.6F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p7 = p6.addOrReplaceChild("right_tuft", CubeListBuilder.create()
				.texOffs(47, 25).addBox(-0.25F, -2.5F, -0.25F, 0.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p8 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(19, 25).addBox(-1.125F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -3.2F, -1.6F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p9 = p8.addOrReplaceChild("left_tuft", CubeListBuilder.create()
				.texOffs(49, 25).addBox(-0.25F, -2.5F, -0.25F, 0.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.45F, -3.0F, -1.6F, 3.0F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(-1.75F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 15).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(83, 15).addBox(-1.5F, -0.25F, -1.9F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(13, 15).addBox(-1.45F, -3.0F, -1.6F, 3.0F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(1.75F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 15).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(96, 15).addBox(-1.5F, -0.25F, -1.9F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.5F, -3.0F, -2.1F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(-1.75F, 13.0F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(109, 15).addBox(-1.5F, 0.0F, -2.1F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-1.5F, -3.0F, -2.1F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(1.75F, 13.0F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 15).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.5F, 0.0F, -2.1F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
