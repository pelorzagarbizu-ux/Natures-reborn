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
				.texOffs(0, 0).addBox(-3.75F, -4.5F, -8.5F, 7.5F, 9.0F, 8.5F)
				.texOffs(32, 0).addBox(-3.5F, -4.0F, 0.0F, 7.0F, 8.0F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 31).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(63, 0).addBox(-2.0F, -10.0F, -2.0F, 4.0F, 11.5F, 4.5F)
				.texOffs(80, 0).addBox(-2.5F, -5.5F, -3.0F, 5.0F, 7.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -6.5F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(15, 18).addBox(-2.75F, -3.5F, -4.0F, 5.5F, 5.5F, 6.0F)
				.texOffs(104, 18).addBox(-1.75F, -1.0F, -8.0F, 3.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(50, 31).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.3F, -2.4F, 0.5F, 0.0F, 0.2618F, -1.0821F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 31).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.3F, -2.4F, 0.5F, 0.0F, -0.2618F, 1.0821F));
		PartDefinition p7 = p4.addOrReplaceChild("antlers", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(96, 18).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, -2.8F, -1.2F, -0.4189F, 0.0F, -0.4538F));
		PartDefinition p9 = p8.addOrReplaceChild("right_antler_t1", CubeListBuilder.create()
				.texOffs(62, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("right_antler_t2", CubeListBuilder.create()
				.texOffs(66, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
		PartDefinition p11 = p8.addOrReplaceChild("right_antler_up", CubeListBuilder.create()
				.texOffs(120, 18).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.4538F, 0.0F, 0.1396F));
		PartDefinition p12 = p11.addOrReplaceChild("right_antler_t3", CubeListBuilder.create()
				.texOffs(70, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.6981F, 0.0F, 0.1745F));
		PartDefinition p13 = p11.addOrReplaceChild("right_antler_t4", CubeListBuilder.create()
				.texOffs(74, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.2618F, 0.0F, -0.6109F));
		PartDefinition p14 = p7.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(100, 18).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, -2.8F, -1.2F, -0.4189F, 0.0F, 0.4538F));
		PartDefinition p15 = p14.addOrReplaceChild("left_antler_t1", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p16 = p14.addOrReplaceChild("left_antler_t2", CubeListBuilder.create()
				.texOffs(82, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
		PartDefinition p17 = p14.addOrReplaceChild("left_antler_up", CubeListBuilder.create()
				.texOffs(124, 18).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.4538F, 0.0F, -0.1396F));
		PartDefinition p18 = p17.addOrReplaceChild("left_antler_t3", CubeListBuilder.create()
				.texOffs(86, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.6981F, 0.0F, -0.1745F));
		PartDefinition p19 = p17.addOrReplaceChild("left_antler_t4", CubeListBuilder.create()
				.texOffs(90, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.2618F, 0.0F, 0.6109F));
		PartDefinition p20 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(38, 18).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(-2.3F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(64, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.25F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(51, 18).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(2.3F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 31).addBox(-1.25F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-1.5F, -4.0F, -2.25F, 3.0F, 8.0F, 4.5F),
			PartPose.offsetAndRotation(-2.2F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(80, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 31).addBox(-1.25F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5F, -4.0F, -2.25F, 3.0F, 8.0F, 4.5F),
			PartPose.offsetAndRotation(2.2F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(88, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(33, 31).addBox(-1.25F, 0.0F, -1.5F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
