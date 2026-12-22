package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ElefanteLayer {
	private ElefanteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-9.0F, -12.0F, -18.0F, 18.0F, 21.0F, 19.0F)
				.texOffs(74, 0).addBox(-8.5F, -11.0F, 1.0F, 17.0F, 20.0F, 18.0F)
				.texOffs(144, 0).addBox(-6.0F, -14.0F, -14.0F, 12.0F, 2.5F, 26.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(167, 40).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 12.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 19.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(50, 77).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-6.5F, -8.0F, -9.0F, 13.0F, 14.0F, 10.0F)
				.texOffs(206, 64).addBox(-4.5F, -10.5F, -7.5F, 9.0F, 3.0F, 7.0F)
				.texOffs(20, 77).addBox(-3.0F, 1.0F, -11.0F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 77).addBox(-2.5F, 5.0F, -8.5F, 5.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, -19.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(150, 40).addBox(-2.25F, -1.0F, -2.0F, 4.5F, 9.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -9.5F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk2", CubeListBuilder.create()
				.texOffs(72, 64).addBox(-1.75F, -0.25F, -1.75F, 3.5F, 8.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("trunk3", CubeListBuilder.create()
				.texOffs(238, 64).addBox(-1.25F, -0.25F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(38, 77).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 5.0F, 1.5F)
				.texOffs(94, 77).addBox(-0.5F, 4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, 0.1396F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(44, 77).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 5.0F, 1.5F)
				.texOffs(98, 77).addBox(-0.5F, 4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, -0.1396F));
		PartDefinition p10 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(171, 40).addBox(-12.0F, -2.0F, 0.0F, 12.0F, 12.0F, 1.0F)
				.texOffs(58, 77).addBox(-9.0F, 10.0F, 0.0F, 8.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-5.5F, -6.0F, -4.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p11 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(197, 40).addBox(0.0F, -2.0F, 0.0F, 12.0F, 12.0F, 1.0F)
				.texOffs(76, 77).addBox(1.0F, 10.0F, 0.0F, 8.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(5.5F, -6.0F, -4.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 40).addBox(-3.25F, -1.0F, -3.0F, 6.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(-5.4F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(223, 40).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(86, 64).addBox(-3.75F, 0.0F, -3.75F, 7.5F, 3.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(72, 40).addBox(-3.25F, -1.0F, -3.0F, 6.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(5.4F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 64).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(116, 64).addBox(-3.75F, 0.0F, -3.75F, 7.5F, 3.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(98, 40).addBox(-3.25F, -1.0F, -3.0F, 6.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(-5.1F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 64).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(146, 64).addBox(-3.75F, 0.0F, -3.75F, 7.5F, 3.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(124, 40).addBox(-3.25F, -1.0F, -3.0F, 6.5F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(5.1F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 64).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(176, 64).addBox(-3.75F, 0.0F, -3.75F, 7.5F, 3.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 128);
	}
}
