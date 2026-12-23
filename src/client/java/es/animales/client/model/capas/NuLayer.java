package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NuLayer {
	private NuLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.375F, -5.75F, -8.5F, 9.0F, 11.0F, 8.5F)
				.texOffs(35, 0).addBox(-3.875F, -4.75F, 0.0F, 8.0F, 9.0F, 8.5F)
				.texOffs(16, 32).addBox(-2.0F, -6.5F, -7.5F, 4.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(80, 20).addBox(-1.0F, 3.5F, -0.75F, 2.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 8.25F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-2.5F, -7.5F, -2.75F, 5.0F, 9.5F, 6.0F)
				.texOffs(51, 20).addBox(-0.75F, -7.5F, 3.0F, 1.5F, 9.0F, 2.0F)
				.texOffs(100, 20).addBox(-1.0F, -6.5F, -4.25F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, -7.0F, 1.2566F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-2.75F, -3.5F, -5.0F, 5.5F, 6.0F, 6.0F)
				.texOffs(58, 20).addBox(-2.375F, -1.0F, -10.5F, 5.0F, 4.0F, 6.0F)
				.texOffs(88, 20).addBox(-1.0F, 2.0F, -5.0F, 2.0F, 4.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(102, 32).addBox(-0.75F, -3.5F, -0.5F, 1.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -2.4F, 0.4F, 0.0F, 0.0F, -1.2915F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(107, 32).addBox(-0.75F, -3.5F, -0.5F, 1.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -2.4F, 0.4F, 0.0F, 0.0F, 1.2915F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(38, 32).addBox(-0.875F, -4.5F, -0.9F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-1.6F, -3.5F, -1.5F, 0.0F, -0.1396F, -1.7453F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(116, 32).addBox(-0.625F, -3.75F, -0.6F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, 0.0F, 0.0F, 1.8326F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(46, 32).addBox(-0.875F, -4.5F, -0.9F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(1.6F, -3.5F, -1.5F, 0.0F, 0.1396F, 1.7453F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(120, 32).addBox(-0.625F, -3.75F, -0.6F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, 0.0F, 0.0F, -1.8326F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(23, 20).addBox(-1.625F, -4.0F, -2.0F, 3.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(-2.8F, 13.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(108, 20).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(54, 32).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(37, 20).addBox(-1.625F, -4.0F, -2.0F, 3.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(2.8F, 13.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(116, 20).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(66, 32).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(90, 0).addBox(-1.625F, -4.0F, -2.25F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(-2.5F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(78, 32).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-1.625F, -4.0F, -2.25F, 3.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(2.5F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 32).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(90, 32).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
