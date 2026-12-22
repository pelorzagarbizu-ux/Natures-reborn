package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MapacheLayer {
	private MapacheLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(46, 10).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(24, 0).addBox(-3.5F, -3.3F, 2.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(0, 0).addBox(-1.5F, -3.9F, -4.0F, 3.0F, 1.0F, 9.0F)
				.texOffs(20, 10).addBox(-2.5F, 2.7F, -4.0F, 5.0F, 1.0F, 8.0F)
				.texOffs(24, 29).addBox(-3.7F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(24, 29).addBox(2.7F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(50, 20).addBox(-4.2F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(50, 20).addBox(3.2F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(32, 29).addBox(-2.6F, -1.4F, 0.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(32, 29).addBox(1.6F, -1.4F, 0.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 5.5F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(36, 20).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(40, 29).addBox(-1.5F, -1.5F, 4.0F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 20).addBox(-3.0F, -2.5F, -3.0F, 6.0F, 5.0F, 3.0F)
				.texOffs(12, 35).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(50, 35).addBox(-1.0F, 0.2F, -6.0F, 2.0F, 1.0F, 1.0F)
				.texOffs(58, 29).addBox(-3.6F, -0.5F, -2.6F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(58, 29).addBox(2.6F, -0.5F, -2.6F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(30, 35).addBox(-4.0F, 1.5F, -2.2F, 1.0F, 2.0F, 2.0F)
				.texOffs(30, 35).addBox(3.0F, 1.5F, -2.2F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.5F, -3.3F, -2.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(44, 35).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(0, 39).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -2.5F, -1.5F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(44, 35).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(0, 39).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -2.5F, -1.5F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(50, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(22, 35).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(56, 35).addBox(-1.0F, 5.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(50, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(22, 35).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(56, 35).addBox(-1.0F, 5.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(36, 35).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(12, 29).addBox(-1.0F, 4.0F, -3.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(56, 35).addBox(-1.0F, 5.0F, -4.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(36, 35).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(12, 29).addBox(-1.0F, 4.0F, -3.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(56, 35).addBox(-1.0F, 5.0F, -4.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
