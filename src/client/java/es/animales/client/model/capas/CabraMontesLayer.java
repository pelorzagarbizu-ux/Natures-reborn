package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CabraMontesLayer {
	private CabraMontesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.5F, -6.5F, 8.0F, 9.0F, 7.0F)
				.texOffs(30, 0).addBox(-3.8F, -4.0F, 0.5F, 7.0F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(52, 37).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -3.5F, 7.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F))
				.texOffs(0, 27).addBox(-2.5F, -3.5F, -2.5F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -6.0F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(24, 37).addBox(-1.5F, -1.0F, -7.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(36, 37).addBox(-1.0F, 2.2F, -6.5F, 2.0F, 3.0F, 2.0F)
				.texOffs(58, 37).addBox(-1.0F, 4.6F, -6.2F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(-1.6F, -2.5F, -2.4F, -0.9599F, 0.0F, -0.1745F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(44, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, 0.2618F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_far", CubeListBuilder.create()
				.texOffs(48, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.5236F, 0.0F, 0.1396F));
		PartDefinition p8 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(1.6F, -2.5F, -2.4F, -0.9599F, 0.0F, 0.1745F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(44, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, -0.2618F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_far", CubeListBuilder.create()
				.texOffs(48, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.5236F, 0.0F, -0.1396F));
		PartDefinition p11 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -1.8F, 0.6F, 0.0F, -0.2094F, -0.9599F));
		PartDefinition p12 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -1.8F, 0.6F, 0.0F, 0.2094F, 0.9599F));
		PartDefinition p13 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 27).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(36, 27).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(8, 37).addBox(-1.8F, 7.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 27).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(36, 27).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(8, 37).addBox(-1.8F, 7.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 16).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(48, 27).addBox(-1.5F, 4.0F, -1.1F, 3.0F, 4.0F, 3.0F)
				.texOffs(8, 37).addBox(-1.8F, 7.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.6F, 15.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(22, 16).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(48, 27).addBox(-1.5F, 4.0F, -1.1F, 3.0F, 4.0F, 3.0F)
				.texOffs(8, 37).addBox(-1.8F, 7.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.6F, 15.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
