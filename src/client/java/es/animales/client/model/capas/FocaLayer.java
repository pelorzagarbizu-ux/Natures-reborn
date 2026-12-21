package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FocaLayer {
	private FocaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.2F, -3.0F, -6.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.7F, -3.8F, -1.5F, 8.0F, 7.0F, 6.0F)
				.texOffs(42, 13).addBox(-1.5F, 2.6F, -5.0F, 3.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("rear", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.7F, -2.7F, 0.0F, 6.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 23).addBox(-3.5F, 0.0F, 0.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(34, 23).addBox(0.5F, 0.0F, 0.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(48, 23).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.8F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_flipper", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.0F, 0.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.33F)),
			PartPose.offsetAndRotation(-3.5F, 1.5F, -3.5F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p5 = p1.addOrReplaceChild("left_flipper", CubeListBuilder.create()
				.texOffs(0, 23).addBox(0.0F, 0.0F, -1.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, 1.5F, -3.5F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p6 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(8, 23).addBox(-2.0F, -1.5F, -1.0F, 4.0F, 4.0F, 2.0F)
				.texOffs(22, 13).addBox(-2.7F, -2.7F, -5.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 30).addBox(-1.5F, -0.2F, -7.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(10, 30).addBox(-4.0F, 0.5F, -6.5F, 8.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 17.3F, -6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
