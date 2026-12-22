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
				.texOffs(24, 12).addBox(-3.0F, -4.0F, -2.5F, 6.0F, 4.0F, 5.0F)
				.texOffs(40, 21).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(42, 29).addBox(-2.0F, 3.0F, -1.5F, 4.0F, 1.0F, 3.0F)
				.texOffs(0, 29).addBox(-2.0F, -3.5F, -3.0F, 4.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(0, 0).addBox(-2.0F, 0.0F, -1.0F, 1.0F, 4.0F, 4.0F)
				.texOffs(0, 0).addBox(-1.0F, 7.0F, 0.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(0, 0).addBox(1.0F, 0.0F, -1.0F, 1.0F, 4.0F, 4.0F)
				.texOffs(0, 0).addBox(0.0F, 7.0F, 0.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 29).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 4.0F, 1.0F)
				.texOffs(28, 35).addBox(-2.5F, 3.0F, -0.5F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 2.5F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-3.5F, -5.0F, -2.5F, 7.0F, 5.0F, 5.0F)
				.texOffs(10, 29).addBox(-3.5F, -4.5F, -3.0F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(12, 35).addBox(-3.5F, -5.3F, -3.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(40, 35).addBox(-2.5F, -0.5F, -3.0F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(8, 35).addBox(-0.5F, 0.0F, -1.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_tuft", CubeListBuilder.create()
				.texOffs(36, 29).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, -5.0F, -0.5F, -0.1745F, 0.0F, -0.3491F));
		PartDefinition p8 = p5.addOrReplaceChild("left_tuft", CubeListBuilder.create()
				.texOffs(36, 29).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, -5.0F, -0.5F, -0.1745F, 0.0F, 0.3491F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(56, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.7F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 35).addBox(-0.5F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 35).addBox(0.7F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F)
				.texOffs(10, 39).addBox(-1.7F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 39).addBox(-0.5F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 39).addBox(0.7F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(56, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.7F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 35).addBox(-0.5F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 35).addBox(0.7F, 2.0F, -2.2F, 1.0F, 1.0F, 3.0F)
				.texOffs(10, 39).addBox(-1.7F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(10, 39).addBox(-0.5F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(10, 39).addBox(0.7F, 2.0F, -3.2F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-4.0F, -0.25F, -2.0F, 4.0F, 1.0F, 8.0F)
				.texOffs(52, 35).addBox(-4.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 14.4964F, -0.9872F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 8.0F)
				.texOffs(14, 39).addBox(-4.0F, 0.0F, -2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(20, 39).addBox(-4.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(26, 39).addBox(-4.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(32, 39).addBox(-4.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(38, 39).addBox(-4.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(44, 39).addBox(-4.0F, 0.02F, 3.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(50, 39).addBox(-4.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(56, 39).addBox(-4.0F, 0.02F, 5.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(0, 12).addBox(0.0F, -0.25F, -2.0F, 4.0F, 1.0F, 8.0F)
				.texOffs(0, 39).addBox(0.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 14.4964F, -0.9872F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(20, 21).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 8.0F)
				.texOffs(0, 41).addBox(2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(6, 41).addBox(2.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(12, 41).addBox(2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(18, 41).addBox(2.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(24, 41).addBox(2.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(30, 41).addBox(2.0F, 0.02F, 3.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(36, 41).addBox(2.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(42, 41).addBox(2.0F, 0.02F, 5.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
