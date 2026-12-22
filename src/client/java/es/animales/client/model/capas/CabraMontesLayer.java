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
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -6.5F, 9.0F, 10.0F, 7.0F)
				.texOffs(32, 0).addBox(-4.3F, -4.5F, 0.5F, 8.0F, 9.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 28).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 7.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-2.5F, -6.0F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.1F))
				.texOffs(0, 17).addBox(-3.0F, -3.5F, -3.0F, 6.0F, 5.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -6.0F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-3.0F, -3.5F, -4.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(104, 17).addBox(-2.0F, -1.0F, -7.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(118, 17).addBox(-1.5F, 2.2F, -6.5F, 3.0F, 3.0F, 2.0F)
				.texOffs(16, 28).addBox(-1.5F, 4.6F, -6.2F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(96, 17).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(-2.1F, -3.5F, -2.4F, -0.9599F, 0.0F, -0.1745F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(8, 28).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, 0.2618F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_far", CubeListBuilder.create()
				.texOffs(12, 28).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.5236F, 0.0F, 0.1396F));
		PartDefinition p8 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(96, 17).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(2.1F, -3.5F, -2.4F, -0.9599F, 0.0F, 0.1745F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(8, 28).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.7854F, 0.0F, -0.2618F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_far", CubeListBuilder.create()
				.texOffs(12, 28).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.5236F, 0.0F, -0.1396F));
		PartDefinition p11 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -2.8F, 0.6F, 0.0F, -0.2094F, -0.9599F));
		PartDefinition p12 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -2.8F, 0.6F, 0.0F, 0.2094F, 0.9599F));
		PartDefinition p13 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(44, 17).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(76, 17).addBox(-2.3F, 7.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.0F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(44, 17).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(76, 17).addBox(-2.3F, 7.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.0F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(60, 17).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 4.0F, 4.0F)
				.texOffs(76, 17).addBox(-2.3F, 7.0F, -2.6F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 15.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(60, 17).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 4.0F, 4.0F)
				.texOffs(76, 17).addBox(-2.3F, 7.0F, -2.6F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 15.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
