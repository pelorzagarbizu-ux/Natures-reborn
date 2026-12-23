package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PavoRealLayer {
	private PavoRealLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-2.375F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(78, 23).addBox(-2.5F, -2.6F, -0.75F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 14.5F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 50).addBox(-1.75F, -0.75F, -0.25F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 3.75F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("train", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, -2.0F, 3.25F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("feather_0", CubeListBuilder.create()
				.texOffs(44, 33).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(84, 12).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.3F, 0.0F, 0.0F, -0.192F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("feather_1", CubeListBuilder.create()
				.texOffs(61, 33).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(0, 23).addBox(-1.825F, -0.1F, 6.5F, 3.5F, 0.5F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 0.21F, 0.0F, 0.0F, -0.1536F, 0.0F));
		PartDefinition p6 = p3.addOrReplaceChild("feather_2", CubeListBuilder.create()
				.texOffs(78, 33).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(87, 0).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -0.02F, 0.0F, 0.0F, -0.1152F, 0.0F));
		PartDefinition p7 = p3.addOrReplaceChild("feather_3", CubeListBuilder.create()
				.texOffs(95, 33).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(0, 12).addBox(-1.825F, -0.1F, 6.5F, 3.5F, 0.5F, 10.5F),
			PartPose.offsetAndRotation(0.0F, -0.11F, 0.0F, 0.0F, -0.0768F, 0.0F));
		PartDefinition p8 = p3.addOrReplaceChild("feather_4", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(29, 0).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 10.5F),
			PartPose.offsetAndRotation(0.0F, -0.34F, 0.0F, 0.0F, -0.0384F, 0.0F));
		PartDefinition p9 = p3.addOrReplaceChild("feather_5", CubeListBuilder.create()
				.texOffs(17, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(0, 0).addBox(-1.825F, -0.1F, 6.5F, 3.5F, 0.5F, 11.0F),
			PartPose.offsetAndRotation(0.0F, -0.43F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p3.addOrReplaceChild("feather_6", CubeListBuilder.create()
				.texOffs(34, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(58, 0).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 10.5F),
			PartPose.offsetAndRotation(0.0F, -0.34F, 0.0F, 0.0F, 0.0384F, 0.0F));
		PartDefinition p11 = p3.addOrReplaceChild("feather_7", CubeListBuilder.create()
				.texOffs(51, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(28, 12).addBox(-1.825F, -0.1F, 6.5F, 3.5F, 0.5F, 10.5F),
			PartPose.offsetAndRotation(0.0F, -0.11F, 0.0F, 0.0F, 0.0768F, 0.0F));
		PartDefinition p12 = p3.addOrReplaceChild("feather_8", CubeListBuilder.create()
				.texOffs(68, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(56, 12).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -0.02F, 0.0F, 0.0F, 0.1152F, 0.0F));
		PartDefinition p13 = p3.addOrReplaceChild("feather_9", CubeListBuilder.create()
				.texOffs(85, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(26, 23).addBox(-1.825F, -0.1F, 6.5F, 3.5F, 0.5F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 0.21F, 0.0F, 0.0F, 0.1536F, 0.0F));
		PartDefinition p14 = p3.addOrReplaceChild("feather_10", CubeListBuilder.create()
				.texOffs(102, 42).addBox(-0.75F, -0.1F, 0.0F, 1.5F, 0.5F, 7.0F)
				.texOffs(52, 23).addBox(-1.875F, -0.1F, 6.5F, 4.0F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.3F, 0.0F, 0.0F, 0.192F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 3.5F, 6.5F),
			PartPose.offsetAndRotation(-2.5F, -2.1F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(18, 33).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p17 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(113, 23).addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.5F, 6.5F),
			PartPose.offsetAndRotation(2.5F, -2.1F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(31, 33).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p19 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 50).addBox(-1.45F, -2.0F, -1.4F, 3.0F, 3.5F, 3.0F)
				.texOffs(48, 50).addBox(-1.05F, -5.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, -3.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 50).addBox(-1.75F, -2.75F, -1.75F, 3.5F, 3.0F, 3.0F)
				.texOffs(92, 50).addBox(-0.625F, -1.1F, -3.4F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(104, 50).addBox(-1.85F, -1.95F, 0.0F, 0.5F, 2.5F, 0.5F)
				.texOffs(114, 50).addBox(-1.95F, -2.7F, -0.1F, 0.5F, 1.0F, 0.5F)
				.texOffs(106, 50).addBox(-1.05F, -2.1F, 0.0F, 0.5F, 2.5F, 0.5F)
				.texOffs(116, 50).addBox(-1.15F, -2.85F, -0.1F, 0.5F, 1.0F, 0.5F)
				.texOffs(108, 50).addBox(-0.25F, -2.25F, 0.0F, 0.5F, 2.5F, 0.5F)
				.texOffs(118, 50).addBox(-0.35F, -3.0F, -0.1F, 0.5F, 1.0F, 0.5F)
				.texOffs(110, 50).addBox(0.55F, -2.1F, 0.0F, 0.5F, 2.5F, 0.5F)
				.texOffs(120, 50).addBox(0.45F, -2.85F, -0.1F, 0.5F, 1.0F, 0.5F)
				.texOffs(112, 50).addBox(1.35F, -1.95F, 0.0F, 0.5F, 2.5F, 0.5F)
				.texOffs(122, 50).addBox(1.25F, -2.7F, -0.1F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.75F, 0.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p22 = p20.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(98, 50).addBox(-0.5F, -0.1F, -1.6F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(56, 50).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 50).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 5.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(72, 50).addBox(-1.0F, 0.0F, -1.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(64, 50).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 17.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 50).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 5.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(82, 50).addBox(-1.0F, 0.0F, -1.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
