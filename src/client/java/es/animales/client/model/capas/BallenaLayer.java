package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BallenaLayer {
	private BallenaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-10.0F, -9.0F, -16.0F, 20.0F, 18.0F, 32.0F)
				.texOffs(172, 0).addBox(-9.0F, -10.0F, -13.0F, 18.0F, 1.0F, 24.0F)
				.texOffs(52, 50).addBox(-8.0F, 9.0F, -12.0F, 16.0F, 1.0F, 22.0F)
				.texOffs(204, 74).addBox(-1.0F, -13.0F, 6.0F, 2.0F, 3.0F, 6.0F)
				.texOffs(18, 90).addBox(-1.0F, -15.0F, 7.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-9.0F, -7.0F, -16.0F, 18.0F, 14.0F, 16.0F)
				.texOffs(92, 74).addBox(-8.0F, -6.0F, -17.0F, 16.0F, 11.0F, 1.0F)
				.texOffs(44, 74).addBox(-6.0F, -8.0F, -15.0F, 12.0F, 1.0F, 12.0F)
				.texOffs(0, 74).addBox(-9.0F, -6.0F, -2.0F, 18.0F, 12.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, -16.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(168, 50).addBox(-8.0F, 0.0F, -15.0F, 16.0F, 2.0F, 15.0F, new CubeDeformation(0.03F))
				.texOffs(28, 90).addBox(-2.0F, 2.0F, -16.0F, 4.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 50).addBox(-8.0F, -7.0F, 0.0F, 16.0F, 14.0F, 10.0F)
				.texOffs(128, 50).addBox(-6.0F, -5.0F, 10.0F, 12.0F, 10.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(126, 74).addBox(-15.0F, -1.0F, 0.0F, 13.0F, 2.0F, 9.0F)
				.texOffs(126, 74).addBox(2.0F, -1.0F, 0.0F, 13.0F, 2.0F, 9.0F)
				.texOffs(0, 90).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 17.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(170, 74).addBox(-10.0F, 0.0F, -3.0F, 10.0F, 2.0F, 7.0F)
				.texOffs(220, 74).addBox(-20.0F, 0.0F, -2.0F, 10.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-10.0F, 7.0F, -9.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p7 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(170, 74).addBox(0.0F, 0.0F, -3.0F, 10.0F, 2.0F, 7.0F)
				.texOffs(220, 74).addBox(10.0F, 0.0F, -2.0F, 10.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(10.0F, 7.0F, -9.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 256, 128);
	}
}
