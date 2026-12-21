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
				.texOffs(0, 0).addBox(-9.0F, -12.0F, -19.0F, 18.0F, 21.0F, 37.0F)
				.texOffs(80, 92).addBox(-8.0F, -11.0F, 18.0F, 16.0F, 18.0F, 3.0F)
				.texOffs(118, 92).addBox(-7.5F, -13.5F, -16.0F, 15.0F, 2.0F, 17.0F)
				.texOffs(98, 58).addBox(-8.5F, 7.0F, -15.0F, 17.0F, 3.0F, 31.0F)
				.texOffs(24, 92).addBox(-9.5F, -9.0F, -15.0F, 19.0F, 12.0F, 9.0F)
				.texOffs(110, 0).addBox(-8.0F, -12.6F, -17.5F, 16.0F, 1.0F, 34.0F)
				.texOffs(182, 92).addBox(-8.5F, -11.0F, -19.6F, 17.0F, 18.0F, 1.0F)
				.texOffs(0, 58).addBox(-8.0F, 8.6F, -17.0F, 16.0F, 1.0F, 33.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(70, 114).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 12.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 21.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(38, 130).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(194, 58).addBox(-6.0F, -8.0F, -9.0F, 12.0F, 13.0F, 9.0F)
				.texOffs(192, 114).addBox(-5.0F, -10.0F, -8.0F, 10.0F, 2.0F, 7.0F)
				.texOffs(238, 114).addBox(-3.0F, 1.0F, -11.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 130).addBox(-5.0F, -11.5F, -7.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 130).addBox(1.0F, -11.5F, -7.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(18, 130).addBox(-3.0F, 4.5F, -8.5F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(154, 114).addBox(-5.5F, -8.5F, -8.5F, 11.0F, 1.0F, 8.0F)
				.texOffs(54, 114).addBox(-6.4F, -2.0F, -8.0F, 1.0F, 6.0F, 7.0F)
				.texOffs(54, 114).addBox(5.4F, -2.0F, -8.0F, 1.0F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, -19.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(74, 114).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -9.5F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk2", CubeListBuilder.create()
				.texOffs(142, 114).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("trunk3", CubeListBuilder.create()
				.texOffs(226, 114).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(234, 114).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, 0.1396F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(234, 114).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, -0.1396F));
		PartDefinition p10 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(218, 92).addBox(-12.0F, -2.0F, 0.0F, 12.0F, 15.0F, 1.0F),
			PartPose.offsetAndRotation(-5.5F, -6.0F, -4.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p11 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 114).addBox(0.0F, -2.0F, 0.0F, 12.0F, 15.0F, 1.0F),
			PartPose.offsetAndRotation(5.5F, -6.0F, -4.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 92).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(90, 114).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.06F))
				.texOffs(118, 114).addBox(-3.0F, -0.5F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-5.5F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 92).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(90, 114).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.06F))
				.texOffs(118, 114).addBox(-3.0F, -0.5F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(5.5F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 92).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(90, 114).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.06F))
				.texOffs(26, 114).addBox(-3.5F, -0.8F, -3.5F, 7.0F, 8.0F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-5.5F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 92).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(90, 114).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.06F))
				.texOffs(26, 114).addBox(-3.5F, -0.8F, -3.5F, 7.0F, 8.0F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(5.5F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
