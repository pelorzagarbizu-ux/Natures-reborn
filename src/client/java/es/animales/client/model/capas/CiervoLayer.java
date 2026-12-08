package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiervoLayer {
	private CiervoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.5F, -7.5F, 8.0F, 9.0F, 15.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 47).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 7.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-2.5F, -8.0F, -3.5F, 5.0F, 8.0F, 5.0F)
				.texOffs(0, 37).addBox(-3.0F, -7.0F, -3.5F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(0.0F, 6.0F, -6.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-2.5F, -2.5F, -6.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(36, 37).addBox(-1.5F, -0.5F, -10.0F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(50, 37).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, -3.0F, 0.0F, 0.0F, -0.7854F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(50, 37).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, -3.0F, 0.0F, 0.0F, 0.7854F));
		PartDefinition p7 = p4.addOrReplaceChild("antlers", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(32, 37).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.5F, -2.5F, -0.3491F, 0.0F, -0.4363F));
		PartDefinition p9 = p8.addOrReplaceChild("right_antler_t1", CubeListBuilder.create()
				.texOffs(56, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("right_antler_t2", CubeListBuilder.create()
				.texOffs(56, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.5236F, 0.0F, -0.3491F));
		PartDefinition p11 = p8.addOrReplaceChild("right_antler_t3", CubeListBuilder.create()
				.texOffs(8, 47).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, -0.1745F, 0.0F, 0.5236F));
		PartDefinition p12 = p7.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(32, 37).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.5F, -2.5F, -0.3491F, 0.0F, 0.4363F));
		PartDefinition p13 = p12.addOrReplaceChild("left_antler_t1", CubeListBuilder.create()
				.texOffs(56, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p14 = p12.addOrReplaceChild("left_antler_t2", CubeListBuilder.create()
				.texOffs(56, 37).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.5236F, 0.0F, 0.3491F));
		PartDefinition p15 = p12.addOrReplaceChild("left_antler_t3", CubeListBuilder.create()
				.texOffs(8, 47).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, -0.1745F, 0.0F, -0.5236F));
		PartDefinition p16 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(12, 47).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, 12.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(12, 47).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, 12.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(20, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(12, 47).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(20, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
				.texOffs(12, 47).addBox(-1.0F, 11.0F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, 12.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
