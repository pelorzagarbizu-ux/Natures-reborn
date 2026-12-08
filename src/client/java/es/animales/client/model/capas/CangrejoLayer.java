package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CangrejoLayer {
	private CangrejoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -2.0F, -3.5F, 8.0F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("eyes", CubeListBuilder.create()
				.texOffs(10, 10).addBox(-2.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(10, 10).addBox(1.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-3.5F, 0.0F, -3.0F, 0.0F, 0.4363F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_pincer_tip", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_leg_0", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.5F, -1.5F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p7 = p1.addOrReplaceChild("right_leg_1", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.5F, -0.2F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p8 = p1.addOrReplaceChild("right_leg_2", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.5F, 1.1F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p9 = p1.addOrReplaceChild("right_leg_3", CubeListBuilder.create()
				.texOffs(14, 10).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.5F, 2.4F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p10 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(3.5F, 0.0F, -3.0F, 0.0F, -0.4363F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("left_pincer_tip", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("left_leg_0", CubeListBuilder.create()
				.texOffs(14, 10).addBox(0.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.5F, -1.5F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p14 = p1.addOrReplaceChild("left_leg_1", CubeListBuilder.create()
				.texOffs(14, 10).addBox(0.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.5F, -0.2F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p15 = p1.addOrReplaceChild("left_leg_2", CubeListBuilder.create()
				.texOffs(14, 10).addBox(0.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.5F, 1.1F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p16 = p1.addOrReplaceChild("left_leg_3", CubeListBuilder.create()
				.texOffs(14, 10).addBox(0.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.5F, 2.4F, 0.0F, 0.0F, 0.6109F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
