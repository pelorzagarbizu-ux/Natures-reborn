package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class IguanaMarinaLayer {
	private IguanaMarinaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -2.0F, -6.0F, 6.0F, 4.0F, 11.0F)
				.texOffs(16, 15).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 4.0F)
				.texOffs(38, 15).addBox(-3.5F, -1.5F, 0.0F, 7.0F, 3.0F, 4.0F)
				.texOffs(10, 31).addBox(-0.5F, -3.4F, -5.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(14, 31).addBox(-0.5F, -3.0F, -3.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 31).addBox(-0.5F, -3.4F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(14, 31).addBox(-0.5F, -3.0F, 1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 31).addBox(-0.5F, -3.4F, 3.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 6.0F)
				.texOffs(10, 31).addBox(-0.5F, -2.7F, 0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(14, 31).addBox(-0.5F, -2.4F, 2.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 31).addBox(-0.5F, -2.7F, 4.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 8.0F)
				.texOffs(14, 31).addBox(-0.5F, -1.9F, 1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 31).addBox(-0.5F, -1.9F, 3.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.0F, -2.5F, -3.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(28, 25).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(0, 31).addBox(-1.5F, -3.5F, -3.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(14, 31).addBox(-0.5F, -3.5F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(10, 31).addBox(-0.5F, -3.3F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.2F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(14, 25).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(18, 31).addBox(-1.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 31).addBox(0.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 21.0F, -4.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(18, 31).addBox(-1.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 31).addBox(0.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 21.0F, -4.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(18, 31).addBox(-1.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 31).addBox(0.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 21.0F, 3.5F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 25).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(38, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(18, 31).addBox(-1.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 31).addBox(0.0F, 1.8F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 21.0F, 3.5F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
