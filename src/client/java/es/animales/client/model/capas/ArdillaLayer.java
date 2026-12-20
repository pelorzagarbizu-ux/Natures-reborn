package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArdillaLayer {
	private ArdillaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 9).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(30, 9).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(0, 9).addBox(-2.5F, -2.0F, 2.0F, 5.0F, 4.0F, 3.0F)
				.texOffs(18, 0).addBox(-1.0F, -2.6F, -3.0F, 2.0F, 1.0F, 7.0F)
				.texOffs(0, 16).addBox(-3.2F, -1.0F, 2.2F, 1.0F, 3.0F, 3.0F)
				.texOffs(8, 16).addBox(2.2F, -1.0F, 2.2F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-2.0F, -5.0F, -1.0F, 4.0F, 5.0F, 3.0F)
				.texOffs(38, 16).addBox(-2.7F, -4.0F, 0.0F, 1.0F, 3.0F, 2.0F)
				.texOffs(44, 16).addBox(1.7F, -4.0F, 0.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 5.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_top", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -5.0F, -1.5F, 5.0F, 5.0F, 4.0F)
				.texOffs(28, 22).addBox(-1.5F, -5.8F, -0.5F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 9).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 4.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, -0.3F, -5.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(16, 22).addBox(-2.7F, -0.4F, -3.2F, 1.0F, 2.0F, 2.0F)
				.texOffs(22, 22).addBox(1.7F, -0.4F, -3.2F, 1.0F, 2.0F, 2.0F)
				.texOffs(4, 26).addBox(-0.5F, 1.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 26).addBox(-2.3F, -1.4F, -2.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 26).addBox(1.3F, -1.4F, -2.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 22).addBox(-1.5F, -2.4F, -2.5F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.3F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 22).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(16, 26).addBox(-0.5F, -3.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, -2.0F, -1.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 22).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(16, 26).addBox(-0.5F, -3.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, -2.0F, -1.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("acorn", CubeListBuilder.create()
				.texOffs(8, 22).addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(50, 16).addBox(-1.5F, -1.5F, -1.8F, 3.0F, 1.0F, 3.0F)
				.texOffs(20, 26).addBox(-0.5F, -2.5F, -0.8F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(48, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(24, 26).addBox(-1.0F, 2.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 26).addBox(0.0F, 2.0F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(48, 22).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(24, 26).addBox(-1.0F, 2.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 26).addBox(0.0F, 2.0F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(28, 16).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(28, 26).addBox(-0.5F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 3.0F, -2.0F, 2.0F, 1.0F, 4.0F)
				.texOffs(24, 26).addBox(-1.0F, 3.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 26).addBox(0.0F, 3.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 20.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(28, 16).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(28, 26).addBox(-0.5F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 16).addBox(-1.0F, 3.0F, -2.0F, 2.0F, 1.0F, 4.0F)
				.texOffs(24, 26).addBox(-1.0F, 3.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(24, 26).addBox(0.0F, 3.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 20.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
