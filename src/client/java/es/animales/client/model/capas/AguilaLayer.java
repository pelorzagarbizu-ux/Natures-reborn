package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AguilaLayer {
	private AguilaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-2.5F, -2.5F, -4.5F, 5.0F, 5.0F, 4.0F)
				.texOffs(18, 11).addBox(-2.2F, -2.4F, -0.5F, 4.0F, 5.0F, 4.0F)
				.texOffs(78, 11).addBox(-1.9F, -2.2F, 3.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(34, 11).addBox(-2.7F, -3.0F, -3.0F, 5.0F, 1.0F, 7.0F)
				.texOffs(58, 11).addBox(-2.0F, 2.4F, -3.5F, 4.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(52, 0).addBox(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 8.0F)
				.texOffs(76, 20).addBox(0.0F, -1.0F, -1.0F, 7.0F, 1.0F, 3.0F)
				.texOffs(22, 20).addBox(1.0F, -1.0F, 2.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(20, 30).addBox(0.0F, -0.5F, 7.0F, 7.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.6F, -1.6F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 10.0F)
				.texOffs(92, 30).addBox(3.0F, 0.0F, -1.0F, 6.0F, 1.0F, 2.0F)
				.texOffs(64, 26).addBox(3.0F, 0.0F, 1.0F, 8.0F, 1.0F, 2.0F)
				.texOffs(84, 26).addBox(3.0F, 0.0F, 3.0F, 8.0F, 1.0F, 2.0F)
				.texOffs(38, 30).addBox(3.0F, 0.0F, 5.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(0, 33).addBox(3.0F, 0.0F, 7.0F, 5.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 8.0F)
				.texOffs(96, 20).addBox(-7.0F, -1.0F, -1.0F, 7.0F, 1.0F, 3.0F)
				.texOffs(42, 20).addBox(-7.0F, -1.0F, 2.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(56, 30).addBox(-7.0F, -0.5F, 7.0F, 7.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.6F, -1.6F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 10.0F)
				.texOffs(108, 30).addBox(-9.0F, 0.0F, -1.0F, 6.0F, 1.0F, 2.0F)
				.texOffs(104, 26).addBox(-11.0F, 0.0F, 1.0F, 8.0F, 1.0F, 2.0F)
				.texOffs(0, 30).addBox(-11.0F, 0.0F, 3.0F, 8.0F, 1.0F, 2.0F)
				.texOffs(74, 30).addBox(-10.0F, 0.0F, 5.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(14, 33).addBox(-8.0F, 0.0F, 7.0F, 5.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 26).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F)
				.texOffs(0, 20).addBox(-3.0F, 0.0F, 3.0F, 6.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 6.3F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(92, 11).addBox(-1.5F, -2.5F, -3.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(30, 26).addBox(-2.0F, -2.9F, -3.0F, 4.0F, 1.0F, 3.0F)
				.texOffs(62, 20).addBox(-2.0F, -1.9F, -0.5F, 4.0F, 2.0F, 3.0F)
				.texOffs(0, 26).addBox(-2.5F, -0.1F, -0.3F, 5.0F, 1.0F, 3.0F)
				.texOffs(28, 33).addBox(-1.0F, -1.6F, -4.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(44, 26).addBox(-1.0F, -1.6F, -6.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(40, 33).addBox(-1.0F, 0.4F, -6.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(34, 33).addBox(-0.5F, 0.4F, -5.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.2F, -4.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(106, 11).addBox(-1.5F, -2.2F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(60, 26).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(52, 26).addBox(-2.1F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(52, 26).addBox(-0.5F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(52, 26).addBox(1.1F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(52, 26).addBox(-0.5F, 4.0F, 0.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(46, 33).addBox(-2.1F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(-0.5F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(1.1F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(-0.5F, 4.0F, 2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(106, 11).addBox(-1.5F, -2.2F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(60, 26).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(52, 26).addBox(-2.1F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(52, 26).addBox(-0.5F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(52, 26).addBox(1.1F, 4.0F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(52, 26).addBox(-0.5F, 4.0F, 0.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(46, 33).addBox(-2.1F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(46, 33).addBox(-0.5F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(1.1F, 4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 33).addBox(-0.5F, 4.0F, 2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
