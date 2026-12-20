package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoLayer {
	private LeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-2.5F, -2.5F, -5.5F, 5.0F, 5.0F, 11.0F)
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -6.0F, 6.0F, 6.0F, 12.0F)
				.texOffs(20, 18).addBox(-2.5F, -3.0F, -5.5F, 5.0F, 5.0F, 4.0F)
				.texOffs(58, 18).addBox(-2.5F, -2.5F, 2.5F, 5.0F, 5.0F, 3.0F)
				.texOffs(102, 18).addBox(-1.5F, -2.5F, -7.0F, 3.0F, 4.0F, 2.0F)
				.texOffs(38, 18).addBox(-1.5F, 2.5F, -3.5F, 3.0F, 1.0F, 7.0F)
				.texOffs(112, 18).addBox(-3.5F, -2.0F, 2.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(112, 18).addBox(2.5F, -2.0F, 2.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(120, 18).addBox(-3.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(120, 18).addBox(2.5F, -2.0F, -5.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(0, 28).addBox(-1.5F, -3.5F, -2.2F, 3.0F, 1.0F, 4.0F)
				.texOffs(62, 28).addBox(-2.0F, 2.0F, -6.0F, 4.0F, 1.0F, 2.0F)
				.texOffs(104, 28).addBox(-1.5F, 3.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 28).addBox(0.5F, 3.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 28).addBox(-1.5F, 3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 28).addBox(0.5F, 3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 28).addBox(-1.5F, 3.0F, 1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 28).addBox(0.5F, 3.0F, 1.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 8.0F)
				.texOffs(54, 28).addBox(-1.0F, -1.0F, 8.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(68, 0).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(74, 18).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(86, 28).addBox(-1.0F, -1.5F, -5.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(44, 28).addBox(-1.0F, 0.5F, -4.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(108, 28).addBox(-0.5F, -2.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(112, 28).addBox(-2.0F, -1.0F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(112, 28).addBox(1.0F, -1.0F, -4.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(92, 28).addBox(-3.0F, 1.5F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(92, 28).addBox(2.0F, 1.5F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(116, 28).addBox(-0.5F, -1.5F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(74, 28).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 1.0F, 2.0F)
				.texOffs(120, 28).addBox(-2.5F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(120, 28).addBox(1.5F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 18).addBox(-2.5F, -2.5F, -4.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(28, 28).addBox(-3.0F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(28, 28).addBox(2.0F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(124, 28).addBox(-1.0F, 0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(124, 28).addBox(0.0F, 0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(98, 28).addBox(-4.0F, -1.0F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(98, 28).addBox(2.0F, -1.0F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(98, 28).addBox(-4.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(98, 28).addBox(2.0F, 0.0F, -3.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 33).addBox(-2.0F, -3.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(4, 33).addBox(1.0F, -3.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 33).addBox(-2.0F, -4.0F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 33).addBox(1.0F, -4.0F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(36, 28).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(14, 28).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(12, 33).addBox(-1.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-1.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 17.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(36, 28).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(14, 28).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(12, 33).addBox(-1.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-1.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 17.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(36, 28).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(14, 28).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(12, 33).addBox(-1.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-1.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 17.5F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(36, 28).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(14, 28).addBox(-1.5F, 5.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(12, 33).addBox(-1.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-1.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(0.5F, 5.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 17.5F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
