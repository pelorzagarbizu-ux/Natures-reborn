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
				.texOffs(0, 0).addBox(-5.0F, -2.0F, -4.0F, 10.0F, 3.0F, 8.0F)
				.texOffs(36, 11).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 1.0F, 6.0F)
				.texOffs(0, 11).addBox(-5.0F, 1.0F, -4.0F, 10.0F, 1.0F, 8.0F)
				.texOffs(22, 27).addBox(-4.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 27).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 1.0F, 1.0F)
				.texOffs(22, 27).addBox(3.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("eyes", CubeListBuilder.create()
				.texOffs(50, 20).addBox(-2.5F, -3.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(50, 20).addBox(1.5F, -3.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(42, 20).addBox(-3.0F, -4.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(42, 20).addBox(1.0F, -4.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("mouth", CubeListBuilder.create()
				.texOffs(54, 20).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-4.5F, 0.0F, -3.0F, 0.0F, 0.4363F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(26, 20).addBox(1.0F, -1.0F, -7.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_pincer_tip", CubeListBuilder.create()
				.texOffs(34, 20).addBox(-2.0F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_leg_0", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, -2.0F, 0.0F, 0.2094F, -0.5236F));
		PartDefinition p8 = p7.addOrReplaceChild("right_shin_0", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p9 = p1.addOrReplaceChild("right_leg_1", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, -0.5F, 0.0F, 0.0698F, -0.5236F));
		PartDefinition p10 = p9.addOrReplaceChild("right_shin_1", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p11 = p1.addOrReplaceChild("right_leg_2", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, 1.0F, 0.0F, -0.0698F, -0.5236F));
		PartDefinition p12 = p11.addOrReplaceChild("right_shin_2", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p13 = p1.addOrReplaceChild("right_leg_3", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, 2.5F, 0.0F, -0.2094F, -0.5236F));
		PartDefinition p14 = p13.addOrReplaceChild("right_shin_3", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p15 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(4.5F, 0.0F, -3.0F, 0.0F, -0.4363F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(26, 20).addBox(-2.0F, -1.0F, -7.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("left_pincer_tip", CubeListBuilder.create()
				.texOffs(34, 20).addBox(1.0F, -1.0F, -3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p1.addOrReplaceChild("left_leg_0", CubeListBuilder.create()
				.texOffs(0, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, -2.0F, 0.0F, -0.2094F, 0.5236F));
		PartDefinition p19 = p18.addOrReplaceChild("left_shin_0", CubeListBuilder.create()
				.texOffs(8, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p20 = p1.addOrReplaceChild("left_leg_1", CubeListBuilder.create()
				.texOffs(0, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, -0.5F, 0.0F, -0.0698F, 0.5236F));
		PartDefinition p21 = p20.addOrReplaceChild("left_shin_1", CubeListBuilder.create()
				.texOffs(8, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p22 = p1.addOrReplaceChild("left_leg_2", CubeListBuilder.create()
				.texOffs(0, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, 1.0F, 0.0F, 0.0698F, 0.5236F));
		PartDefinition p23 = p22.addOrReplaceChild("left_shin_2", CubeListBuilder.create()
				.texOffs(8, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p24 = p1.addOrReplaceChild("left_leg_3", CubeListBuilder.create()
				.texOffs(0, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, 2.5F, 0.0F, 0.2094F, 0.5236F));
		PartDefinition p25 = p24.addOrReplaceChild("left_shin_3", CubeListBuilder.create()
				.texOffs(8, 27).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
