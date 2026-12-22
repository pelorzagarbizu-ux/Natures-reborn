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
				.texOffs(24, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(72, 0).addBox(-3.5F, -3.5F, -1.0F, 7.0F, 7.0F, 3.0F)
				.texOffs(0, 0).addBox(-4.0F, -3.8F, 2.0F, 8.0F, 7.0F, 4.0F)
				.texOffs(46, 0).addBox(-2.0F, -4.4F, -4.0F, 4.0F, 1.0F, 9.0F)
				.texOffs(92, 0).addBox(-3.0F, 2.2F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(12, 20).addBox(-4.2F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(12, 20).addBox(3.2F, -2.2F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(110, 11).addBox(-4.7F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(110, 11).addBox(3.7F, -1.2F, 2.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 11).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(20, 20).addBox(-2.6F, -1.4F, 0.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(20, 20).addBox(1.6F, -1.4F, 0.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 5.5F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(96, 11).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(48, 20).addBox(-1.5F, -1.5F, 4.0F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-4.0F, -3.5F, -3.0F, 8.0F, 6.0F, 3.0F)
				.texOffs(64, 20).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 2.0F, 2.0F)
				.texOffs(6, 26).addBox(-1.5F, 0.2F, -6.0F, 3.0F, 1.0F, 1.0F)
				.texOffs(58, 20).addBox(-4.6F, -0.5F, -2.6F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(58, 20).addBox(3.6F, -0.5F, -2.6F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(108, 20).addBox(-5.0F, 1.5F, -2.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(108, 20).addBox(4.0F, 1.5F, -2.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(76, 20).addBox(-1.5F, -4.3F, -2.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(40, 11).addBox(-5.0F, -2.5F, -2.0F, 10.0F, 6.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(28, 20).addBox(-5.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(28, 20).addBox(3.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(100, 20).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(0, 26).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.2F, -3.5F, -1.5F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(100, 20).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(0, 26).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.2F, -3.5F, -1.5F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(36, 20).addBox(-1.5F, 3.0F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(114, 20).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.4F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(36, 20).addBox(-1.5F, 3.0F, -2.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(114, 20).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.4F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(64, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(88, 20).addBox(-1.5F, 3.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(80, 11).addBox(-1.5F, 4.0F, -3.5F, 3.0F, 2.0F, 5.0F)
				.texOffs(114, 20).addBox(-1.5F, 5.0F, -4.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.8F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(64, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(88, 20).addBox(-1.5F, 3.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(80, 11).addBox(-1.5F, 4.0F, -3.5F, 3.0F, 2.0F, 5.0F)
				.texOffs(114, 20).addBox(-1.5F, 5.0F, -4.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.8F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
