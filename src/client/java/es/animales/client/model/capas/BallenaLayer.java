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
				.texOffs(0, 0).addBox(-10.0F, -9.0F, -24.0F, 20.0F, 18.0F, 48.0F)
				.texOffs(0, 66).addBox(-9.0F, -9.6F, -22.0F, 18.0F, 1.0F, 44.0F)
				.texOffs(124, 66).addBox(-9.0F, 8.6F, -22.0F, 18.0F, 1.0F, 42.0F)
				.texOffs(168, 143).addBox(0.0F, -12.0F, 0.0F, 2.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 111).addBox(-9.0F, -7.0F, -18.0F, 18.0F, 14.0F, 18.0F)
				.texOffs(80, 143).addBox(-8.0F, -6.0F, -19.0F, 16.0F, 11.0F, 1.0F)
				.texOffs(202, 111).addBox(-6.0F, -7.5F, -18.0F, 12.0F, 1.0F, 14.0F)
				.texOffs(138, 111).addBox(-8.0F, 6.1F, -17.0F, 16.0F, 1.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -24.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(72, 111).addBox(-8.5F, -7.5F, 0.0F, 17.0F, 15.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 24.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(0, 143).addBox(-15.0F, -0.5F, 0.0F, 30.0F, 2.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(114, 143).addBox(-20.0F, 0.0F, -3.5F, 20.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(-10.0F, 7.0F, -12.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p6 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(114, 143).addBox(0.0F, 0.0F, -3.5F, 20.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(10.0F, 7.0F, -12.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
