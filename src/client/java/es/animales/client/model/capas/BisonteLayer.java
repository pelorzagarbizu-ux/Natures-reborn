package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BisonteLayer {
	private BisonteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -7.0F, -9.0F, 12.0F, 13.0F, 10.0F)
				.texOffs(0, 23).addBox(-6.5F, -9.0F, -8.0F, 13.0F, 4.0F, 8.0F)
				.texOffs(44, 0).addBox(-5.0F, -5.0F, 1.0F, 10.0F, 10.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(58, 23).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 8.0F, 1.0F)
				.texOffs(94, 23).addBox(-1.0F, 7.0F, -0.5F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 12.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-4.0F, -4.0F, -6.0F, 8.0F, 8.0F, 6.0F)
				.texOffs(78, 23).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 4.0F, 2.0F)
				.texOffs(62, 23).addBox(-2.5F, 4.0F, -6.0F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -9.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(106, 23).addBox(-2.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(102, 23).addBox(-2.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(106, 23).addBox(0.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(102, 23).addBox(1.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 16.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 16.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 23).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
