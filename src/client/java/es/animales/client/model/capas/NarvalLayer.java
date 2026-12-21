package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NarvalLayer {
	private NarvalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.0F, -8.0F, 9.0F, 8.0F, 16.0F)
				.texOffs(26, 24).addBox(-3.5F, -4.6F, -6.0F, 7.0F, 1.0F, 10.0F)
				.texOffs(60, 24).addBox(-3.5F, 3.6F, -6.0F, 7.0F, 1.0F, 10.0F)
				.texOffs(20, 36).addBox(-0.5F, -5.6F, 2.0F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-4.0F, -3.5F, -6.0F, 8.0F, 7.0F, 6.0F)
				.texOffs(54, 36).addBox(-3.0F, -5.0F, -5.0F, 6.0F, 2.0F, 4.0F)
				.texOffs(110, 36).addBox(-3.0F, -2.5F, -7.0F, 6.0F, 4.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(0, 36).addBox(-3.5F, -3.0F, -1.0F, 7.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tusk", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-1.0F, -1.0F, -14.0F, 2.0F, 2.0F, 14.0F)
				.texOffs(94, 24).addBox(-0.5F, -0.5F, -24.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(-1.5F, 1.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 6.0F, 6.0F)
				.texOffs(38, 36).addBox(-2.5F, -2.0F, 6.0F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(74, 36).addBox(-6.0F, -0.5F, 0.0F, 5.0F, 1.0F, 5.0F)
				.texOffs(74, 36).addBox(1.0F, -0.5F, 0.0F, 5.0F, 1.0F, 5.0F)
				.texOffs(0, 45).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(94, 36).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(8, 45).addBox(-5.0F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-4.5F, 2.0F, -4.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p7 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(94, 36).addBox(0.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(8, 45).addBox(4.0F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(4.5F, 2.0F, -4.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
