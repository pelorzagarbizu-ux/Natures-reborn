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
				.texOffs(0, 0).addBox(-9.0F, -12.0F, -19.0F, 18.0F, 21.0F, 36.0F)
				.texOffs(42, 57).addBox(-8.0F, -11.0F, 17.0F, 16.0F, 19.0F, 4.0F)
				.texOffs(138, 57).addBox(-7.5F, -14.0F, -17.0F, 15.0F, 2.0F, 18.0F)
				.texOffs(108, 0).addBox(-8.0F, 9.0F, -15.0F, 16.0F, 2.0F, 29.0F)
				.texOffs(198, 0).addBox(-9.5F, -10.0F, -17.0F, 19.0F, 15.0F, 10.0F)
				.texOffs(82, 57).addBox(-9.4F, -9.0F, 7.0F, 19.0F, 13.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(100, 80).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 12.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 21.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(36, 96).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 57).addBox(-6.0F, -8.0F, -9.0F, 12.0F, 14.0F, 9.0F)
				.texOffs(148, 80).addBox(-5.0F, -10.0F, -8.0F, 10.0F, 2.0F, 7.0F)
				.texOffs(214, 80).addBox(-5.0F, -12.0F, -7.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(214, 80).addBox(1.0F, -12.0F, -7.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(182, 80).addBox(-3.5F, 0.0F, -11.0F, 7.0F, 6.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -6.0F, -19.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(80, 80).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -10.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk2", CubeListBuilder.create()
				.texOffs(104, 80).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("trunk3", CubeListBuilder.create()
				.texOffs(202, 80).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(234, 80).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(-4.5F, 4.0F, -9.0F, 0.6109F, 0.0F, 0.1745F));
		PartDefinition p9 = p8.addOrReplaceChild("right_tusk_b", CubeListBuilder.create()
				.texOffs(242, 80).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p10 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(234, 80).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(4.5F, 4.0F, -9.0F, 0.6109F, 0.0F, -0.1745F));
		PartDefinition p11 = p10.addOrReplaceChild("left_tusk_b", CubeListBuilder.create()
				.texOffs(242, 80).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p12 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(204, 57).addBox(-13.0F, -3.0F, 0.0F, 13.0F, 15.0F, 1.0F)
				.texOffs(44, 96).addBox(-11.0F, -5.0F, 0.0F, 9.0F, 2.0F, 1.0F)
				.texOffs(0, 96).addBox(-10.0F, 12.0F, 0.0F, 8.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-5.5F, -6.0F, -4.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p13 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 80).addBox(0.0F, -3.0F, 0.0F, 13.0F, 15.0F, 1.0F)
				.texOffs(64, 96).addBox(2.0F, -5.0F, 0.0F, 9.0F, 2.0F, 1.0F)
				.texOffs(18, 96).addBox(2.0F, 12.0F, 0.0F, 8.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(5.5F, -6.0F, -4.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(28, 80).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(56, 80).addBox(-3.0F, 4.0F, -3.0F, 6.0F, 8.0F, 6.0F)
				.texOffs(120, 80).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(84, 96).addBox(-2.8F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(-0.75F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(1.3F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-5.5F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(28, 80).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(56, 80).addBox(-3.0F, 4.0F, -3.0F, 6.0F, 8.0F, 6.0F)
				.texOffs(120, 80).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(84, 96).addBox(-2.8F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(-0.75F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(1.3F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(5.5F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(28, 80).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(56, 80).addBox(-3.0F, 4.0F, -3.0F, 6.0F, 8.0F, 6.0F)
				.texOffs(120, 80).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(84, 96).addBox(-2.8F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(-0.75F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(1.3F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-5.5F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(28, 80).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(56, 80).addBox(-3.0F, 4.0F, -3.0F, 6.0F, 8.0F, 6.0F)
				.texOffs(120, 80).addBox(-3.5F, 12.0F, -3.5F, 7.0F, 4.0F, 7.0F)
				.texOffs(84, 96).addBox(-2.8F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(-0.75F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(84, 96).addBox(1.3F, 14.0F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(5.5F, 8.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 128);
	}
}
