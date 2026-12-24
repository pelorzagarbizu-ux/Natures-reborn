package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KuduLayer {
	private KuduLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.25F, -5.0F, -7.5F, 6.5F, 9.0F, 8.0F)
				.texOffs(57, 0).addBox(-3.125F, -4.0F, -0.25F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(29, 0).addBox(-0.5F, -6.0F, -6.9F, 1.0F, 1.5F, 13.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(97, 17).addBox(-0.6F, 0.0F, -0.4F, 1.0F, 5.0F, 1.0F)
				.texOffs(56, 29).addBox(-0.75F, 4.6F, -0.5F, 1.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, 6.75F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(83, 0).addBox(-1.55F, -8.0F, -1.75F, 3.0F, 10.0F, 4.0F)
				.texOffs(64, 17).addBox(-0.45F, -8.0F, 1.9F, 1.0F, 9.0F, 1.0F)
				.texOffs(68, 17).addBox(-0.45F, -5.5F, -2.5F, 1.0F, 7.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.75F, -6.4F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-2.0F, -2.9F, -3.75F, 4.0F, 4.5F, 5.0F)
				.texOffs(72, 17).addBox(-1.375F, -1.0F, -7.0F, 3.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -7.4F, -0.3F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(101, 17).addBox(-1.05F, 0.1F, -3.5F, 2.0F, 1.0F, 4.0F)
				.texOffs(61, 29).addBox(-0.45F, 0.9F, -3.0F, 1.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(85, 17).addBox(-0.7F, -3.6F, -0.65F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(-1.1F, -2.7F, -0.2F, -0.5934F, 0.0F, -0.6632F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_2", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.575F, -3.6F, -0.55F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.384F, 0.0F, 1.0123F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_3", CubeListBuilder.create()
				.texOffs(4, 29).addBox(-0.475F, -3.4F, -0.45F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.5934F, 0.0F, 0.1396F));
		PartDefinition p9 = p8.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(52, 29).addBox(-0.35F, -3.1F, -0.35F, 0.5F, 3.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.2F, 0.0F, -0.1745F, 0.0F, -0.7679F));
		PartDefinition p10 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(91, 17).addBox(-0.7F, -3.6F, -0.65F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(1.1F, -2.7F, -0.2F, -0.5934F, 0.0F, 0.6632F));
		PartDefinition p11 = p10.addOrReplaceChild("left_horn_2", CubeListBuilder.create()
				.texOffs(8, 29).addBox(-0.575F, -3.6F, -0.55F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.384F, 0.0F, -1.0123F));
		PartDefinition p12 = p11.addOrReplaceChild("left_horn_3", CubeListBuilder.create()
				.texOffs(12, 29).addBox(-0.475F, -3.4F, -0.45F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.5934F, 0.0F, -0.1396F));
		PartDefinition p13 = p12.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(54, 29).addBox(-0.35F, -3.1F, -0.35F, 0.5F, 3.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.2F, 0.0F, -0.1745F, 0.0F, 0.7679F));
		PartDefinition p14 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(113, 17).addBox(-1.125F, -3.4F, -0.5F, 2.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, -1.9F, 0.3F, 0.0F, 0.2443F, -1.0123F));
		PartDefinition p15 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(119, 17).addBox(-1.125F, -3.4F, -0.5F, 2.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(1.9F, -1.9F, 0.3F, 0.0F, -0.2443F, 1.0123F));
		PartDefinition p16 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 17).addBox(-1.25F, -3.0F, -1.6F, 2.5F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 10.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 17).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 9.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.75F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 29).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(53, 17).addBox(-1.25F, -3.0F, -1.6F, 2.5F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 10.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 9.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.75F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(25, 29).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(97, 0).addBox(-1.375F, -3.4F, -2.0F, 3.0F, 7.0F, 4.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-1.75F, 10.5F, 5.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 10.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.45F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 29).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(112, 0).addBox(-1.375F, -3.4F, -2.0F, 3.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(1.75F, 10.5F, 5.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 17).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 10.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.45F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(43, 29).addBox(-1.05F, 0.0F, -1.25F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
