package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GavialLayer {
	private GavialLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-3.0F, -1.75F, -6.75F, 6.0F, 4.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.45F, -2.1F, -2.4F, 7.0F, 5.0F, 6.0F)
				.texOffs(22, 11).addBox(-3.0F, -1.75F, 3.0F, 6.0F, 4.0F, 4.5F)
				.texOffs(36, 25).addBox(-2.275F, -2.65F, -5.5F, 1.0F, 1.0F, 1.5F)
				.texOffs(41, 25).addBox(-2.275F, -2.65F, -3.3F, 1.0F, 1.0F, 1.5F)
				.texOffs(46, 25).addBox(-2.275F, -2.65F, -1.1F, 1.0F, 1.0F, 1.5F)
				.texOffs(51, 25).addBox(-2.275F, -2.65F, 1.1F, 1.0F, 1.0F, 1.5F)
				.texOffs(56, 25).addBox(-2.275F, -2.65F, 3.3F, 1.0F, 1.0F, 1.5F)
				.texOffs(61, 25).addBox(-2.275F, -2.65F, 5.5F, 1.0F, 1.0F, 1.5F)
				.texOffs(66, 25).addBox(1.525F, -2.65F, -5.5F, 1.0F, 1.0F, 1.5F)
				.texOffs(71, 25).addBox(1.525F, -2.65F, -3.3F, 1.0F, 1.0F, 1.5F)
				.texOffs(76, 25).addBox(1.525F, -2.65F, -1.1F, 1.0F, 1.0F, 1.5F)
				.texOffs(81, 25).addBox(1.525F, -2.65F, 1.1F, 1.0F, 1.0F, 1.5F)
				.texOffs(86, 25).addBox(1.525F, -2.65F, 3.3F, 1.0F, 1.0F, 1.5F)
				.texOffs(91, 25).addBox(1.525F, -2.65F, 5.5F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(71, 0).addBox(-2.05F, -1.5F, -0.5F, 4.0F, 3.5F, 6.0F)
				.texOffs(96, 25).addBox(-1.575F, -2.15F, 0.2F, 1.0F, 1.0F, 1.5F)
				.texOffs(101, 25).addBox(-1.575F, -2.15F, 2.4F, 1.0F, 1.0F, 1.5F)
				.texOffs(106, 25).addBox(-1.575F, -2.15F, 4.6F, 1.0F, 1.0F, 1.5F)
				.texOffs(111, 25).addBox(0.825F, -2.15F, 0.2F, 1.0F, 1.0F, 1.5F)
				.texOffs(116, 25).addBox(0.825F, -2.15F, 2.4F, 1.0F, 1.0F, 1.5F)
				.texOffs(121, 25).addBox(0.825F, -2.15F, 4.6F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(91, 0).addBox(-1.375F, -1.25F, -0.25F, 3.0F, 3.0F, 6.5F)
				.texOffs(0, 29).addBox(-0.375F, -2.4F, 0.3F, 1.0F, 1.5F, 1.5F)
				.texOffs(5, 29).addBox(-0.375F, -2.4F, 2.5F, 1.0F, 1.5F, 1.5F)
				.texOffs(10, 29).addBox(-0.375F, -2.4F, 4.7F, 1.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(43, 11).addBox(-0.75F, -1.1F, -0.25F, 1.5F, 2.5F, 6.5F)
				.texOffs(14, 25).addBox(-0.375F, -2.6F, 0.3F, 1.0F, 2.0F, 1.5F)
				.texOffs(19, 25).addBox(-0.375F, -2.6F, 2.5F, 1.0F, 2.0F, 1.5F)
				.texOffs(24, 25).addBox(-0.375F, -2.6F, 4.7F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(59, 11).addBox(-2.5F, -1.4F, -4.0F, 5.0F, 3.0F, 4.5F)
				.texOffs(76, 20).addBox(-1.625F, -0.75F, -5.75F, 3.0F, 2.0F, 2.0F)
				.texOffs(49, 0).addBox(-0.875F, -0.4F, -14.5F, 2.0F, 1.5F, 9.0F)
				.texOffs(86, 20).addBox(-1.2F, -0.5F, -15.75F, 2.5F, 2.0F, 2.0F)
				.texOffs(29, 25).addBox(-0.875F, -1.6F, -15.5F, 2.0F, 1.5F, 1.5F, new CubeDeformation(0.03F))
				.texOffs(95, 20).addBox(-2.475F, -2.6F, -3.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(103, 20).addBox(0.725F, -2.6F, -3.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.75F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(78, 11).addBox(-1.5F, -0.1F, -5.0F, 3.0F, 1.0F, 5.0F)
				.texOffs(26, 0).addBox(-0.8F, 0.0F, -14.5F, 1.5F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(28, 20).addBox(-2.6513F, -0.9625F, -1.05F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.6F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.275F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, -0.0375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 20).addBox(-2.925F, -0.15F, -2.188F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 20).addBox(-1.1113F, -0.9625F, -1.05F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.6F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(7, 25).addBox(0.525F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, -0.0375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(64, 20).addBox(0.175F, -0.15F, -2.188F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(94, 11).addBox(-2.8875F, -1.155F, -1.26F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-2.6F, 20.5F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(111, 20).addBox(-2.45F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-3.175F, -0.15F, -2.805F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(107, 11).addBox(-1.3475F, -1.155F, -1.26F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(2.6F, 20.5F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(119, 20).addBox(0.35F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 20).addBox(-0.075F, -0.15F, -2.805F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
