package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GacelaLayer {
	private GacelaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -5.5F, 6.0F, 7.0F, 11.0F)
				.texOffs(0, 18).addBox(-2.0F, -4.1F, -4.0F, 4.0F, 1.0F, 8.0F)
				.texOffs(14, 35).addBox(-2.5F, -2.5F, -6.1F, 5.0F, 4.0F, 1.0F)
				.texOffs(0, 27).addBox(-2.0F, 3.1F, -3.5F, 4.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -4.5F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 18).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(0, 35).addBox(-1.5F, -2.5F, -4.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(38, 35).addBox(-2.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(38, 35).addBox(1.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(26, 35).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(22, 27).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 35).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -2.5F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 35).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -2.5F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -2.0F, -3.0F, -0.4363F, 0.0F, -0.1396F));
		PartDefinition p8 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(52, 27).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -2.0F, -3.0F, -0.4363F, 0.0F, 0.1396F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 35).addBox(-1.3F, -1.5F, -1.3F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(34, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F)
				.texOffs(8, 40).addBox(-1.0F, 10.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 13.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(46, 35).addBox(-1.3F, -1.5F, -1.3F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(34, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F)
				.texOffs(8, 40).addBox(-1.0F, 10.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 13.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(34, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F)
				.texOffs(8, 40).addBox(-1.0F, 10.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 13.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(34, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F)
				.texOffs(8, 40).addBox(-1.0F, 10.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 13.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
