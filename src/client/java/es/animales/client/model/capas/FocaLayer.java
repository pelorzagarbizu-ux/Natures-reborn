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
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -6.0F, 7.0F, 7.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("rear", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 19).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_flipper", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-1.0F, 0.0F, -1.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-3.5F, 2.0F, -3.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p5 = p1.addOrReplaceChild("left_flipper", CubeListBuilder.create()
				.texOffs(20, 19).addBox(0.0F, 0.0F, -1.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, 2.0F, -3.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p6 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-2.5F, -2.5F, -4.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(48, 19).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(0, 29).addBox(-3.5F, 0.5F, -5.5F, 7.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
