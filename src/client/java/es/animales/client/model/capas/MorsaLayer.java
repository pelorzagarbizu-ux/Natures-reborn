package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MorsaLayer {
	private MorsaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-5.75F, -5.0F, -7.5F, 11.5F, 11.5F, 6.5F)
				.texOffs(0, 0).addBox(-6.5F, -5.75F, -1.5F, 13.0F, 13.0F, 7.0F)
				.texOffs(76, 0).addBox(-5.5F, -3.75F, 5.0F, 11.0F, 11.0F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(49, 20).addBox(-4.0F, -1.0F, 9.0F, 8.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(80, 39).addBox(-1.0F, -0.6F, -0.5F, 2.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 11.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-4.25F, -3.25F, -2.5F, 8.5F, 8.0F, 4.0F)
				.texOffs(25, 20).addBox(-3.5F, -4.0F, -4.5F, 7.0F, 6.0F, 5.0F)
				.texOffs(68, 32).addBox(-3.45F, 0.4F, -6.25F, 3.5F, 3.5F, 3.0F)
				.texOffs(81, 32).addBox(0.05F, 0.4F, -6.25F, 3.5F, 3.5F, 3.0F)
				.texOffs(70, 39).addBox(-1.375F, -0.4F, -6.0F, 3.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.75F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(40, 39).addBox(-0.625F, -0.75F, -0.6F, 1.0F, 4.5F, 1.0F)
				.texOffs(62, 39).addBox(-0.45F, 3.5F, -0.45F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.75F, 3.25F, -5.1F, 0.1047F, 0.0F, 0.0698F));
		PartDefinition p5 = p3.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(44, 39).addBox(-0.625F, -0.75F, -0.6F, 1.0F, 4.5F, 1.0F)
				.texOffs(66, 39).addBox(-0.45F, 3.5F, -0.45F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.75F, 3.25F, -5.1F, 0.1047F, 0.0F, -0.0698F));
		PartDefinition p6 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(48, 39).addBox(-1.7F, -0.25F, -3.4F, 3.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(71, 20).addBox(-1.875F, -2.5F, -2.25F, 3.0F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(-5.0F, 17.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(101, 20).addBox(-2.15F, -1.0F, -2.0F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(94, 32).addBox(-4.625F, 0.0F, -2.85F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(86, 20).addBox(-0.875F, -2.5F, -2.25F, 3.0F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(5.0F, 17.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(113, 20).addBox(0.05F, -1.0F, -2.0F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-0.125F, 0.0F, -2.85F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(40, 32).addBox(-1.575F, -2.0F, -2.0F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(-3.75F, 20.5F, 8.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 39).addBox(-1.725F, -1.0F, -1.5F, 2.0F, 2.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-3.5F, 0.0F, -3.6F, 4.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(54, 32).addBox(-1.175F, -2.0F, -2.0F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(3.75F, 20.5F, 8.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 39).addBox(-0.525F, -1.0F, -1.5F, 2.0F, 2.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 32).addBox(-0.5F, 0.0F, -3.6F, 4.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
