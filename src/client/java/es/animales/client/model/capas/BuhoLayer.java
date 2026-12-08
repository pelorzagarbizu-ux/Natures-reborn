package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BuhoLayer {
	private BuhoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -4.0F, -2.5F, 6.0F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(-3.0F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(22, 0).addBox(0.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(3.0F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 2.5F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-3.5F, -5.0F, -2.5F, 7.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(28, 13).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_tuft", CubeListBuilder.create()
				.texOffs(58, 0).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, -5.0F, -0.5F, -0.1745F, 0.0F, -0.3491F));
		PartDefinition p8 = p5.addOrReplaceChild("left_tuft", CubeListBuilder.create()
				.texOffs(58, 0).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, -5.0F, -0.5F, -0.1745F, 0.0F, 0.3491F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(10, 13).addBox(-1.0F, 2.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(10, 13).addBox(-1.0F, 2.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
