package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NuLayer {
	private NuLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -8.0F, 9.0F, 10.0F, 8.0F)
				.texOffs(34, 0).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(72, 18).addBox(-3.0F, -6.5F, -7.0F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2F))
				.texOffs(62, 18).addBox(-1.5F, 4.0F, -1.0F, 3.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-2.5F, -3.5F, -5.0F, 5.0F, 8.0F, 6.0F)
				.texOffs(112, 0).addBox(-0.5F, -6.5F, -5.0F, 1.0F, 4.0F, 7.0F)
				.texOffs(34, 18).addBox(-1.0F, 4.0F, -5.0F, 2.0F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, -7.5F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(14, 18).addBox(-2.5F, -2.4F, -10.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(98, 18).addBox(-1.5F, -3.6F, -6.0F, 3.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -5.0F, 0.7679F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(44, 29).addBox(-4.0F, -0.8F, -0.8F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(-2.0F, -2.6F, -1.5F, 0.0F, -0.1396F, -0.1745F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(40, 29).addBox(0.0F, -3.5F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn_n", CubeListBuilder.create()
				.texOffs(8, 29).addBox(-1.0F, -0.8F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(-2.0F, -3.0F, -2.5F, 0.4363F, 0.4363F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_n_tip", CubeListBuilder.create()
				.texOffs(24, 29).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.5F, -0.2618F, 0.0F, -0.2094F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(44, 29).addBox(0.0F, -0.8F, -0.8F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(2.0F, -2.6F, -1.5F, 0.0F, 0.1396F, 0.1745F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(40, 29).addBox(-1.0F, -3.5F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p11 = p4.addOrReplaceChild("left_horn_n", CubeListBuilder.create()
				.texOffs(8, 29).addBox(-1.0F, -0.8F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)),
			PartPose.offsetAndRotation(2.0F, -3.0F, -2.5F, 0.4363F, -0.4363F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("left_horn_n_tip", CubeListBuilder.create()
				.texOffs(24, 29).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.5F, -0.2618F, 0.0F, 0.2094F));
		PartDefinition p13 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 29).addBox(-4.0F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, -0.8F, 0.0F, 0.0F, -0.2618F, -0.3142F));
		PartDefinition p14 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 29).addBox(0.0F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, -0.8F, 0.0F, 0.0F, 0.2618F, 0.3142F));
		PartDefinition p15 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(50, 18).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(116, 18).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(28, 29).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-2.8F, 13.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(50, 18).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(116, 18).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(28, 29).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(2.8F, 13.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(0, 29).addBox(-1.0F, 5.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(28, 29).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.8F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(0, 29).addBox(-1.0F, 5.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(28, 29).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.8F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
