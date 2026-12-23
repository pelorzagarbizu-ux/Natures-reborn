package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraEscamasLayer {
	private ArmaduraEscamasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.8F, -9.1F, -4.7F, 9.5F, 9.5F, 9.5F)
				.texOffs(35, 19).addBox(-3.8F, -10.1F, -3.6F, 7.5F, 1.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("q79", CubeListBuilder.create()
				.texOffs(188, 30).addBox(-3.7F, -1.9F, -3.8F, 7.5F, 2.5F, 4.5F)
				.texOffs(23, 38).addBox(-2.8F, -1.7F, -8.0F, 5.5F, 2.0F, 4.5F)
				.texOffs(91, 38).addBox(-2.3F, -1.6F, -10.4F, 4.5F, 2.0F, 2.5F)
				.texOffs(149, 45).addBox(-1.5F, -2.1F, -10.2F, 3.0F, 1.0F, 2.0F)
				.texOffs(189, 49).addBox(-1.1F, -2.3F, -9.9F, 0.5F, 0.5F, 1.0F)
				.texOffs(192, 49).addBox(0.5F, -2.3F, -9.9F, 0.5F, 0.5F, 1.0F)
				.texOffs(155, 0).addBox(-2.1F, 0.3F, -9.8F, 4.0F, 0.5F, 10.0F)
				.texOffs(72, 49).addBox(-2.3F, 0.3F, -10.3F, 4.5F, 1.5F, 0.0F)
				.texOffs(142, 30).addBox(-2.75F, 0.3F, -8.0F, 0.0F, 1.5F, 6.0F)
				.texOffs(154, 30).addBox(2.65F, 0.3F, -8.0F, 0.0F, 1.5F, 6.0F)
				.texOffs(40, 49).addBox(-2.3F, 0.2F, -10.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(44, 49).addBox(1.5F, 0.2F, -10.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.2F, -4.2F, -0.12F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("q80", CubeListBuilder.create()
				.texOffs(105, 38).addBox(-1.2F, -1.7F, -1.2F, 2.5F, 2.0F, 3.0F)
				.texOffs(81, 49).addBox(-0.85F, -1.3F, -1.45F, 1.5F, 1.5F, 0.5F)
				.texOffs(207, 49).addBox(-0.25F, -1.3F, -1.6F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-2.7F, -9.8F, -4.6F, 0.0F, -0.15F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("q81", CubeListBuilder.create()
				.texOffs(116, 38).addBox(-1.2F, -1.7F, -1.2F, 2.5F, 2.0F, 3.0F)
				.texOffs(85, 49).addBox(-0.85F, -1.3F, -1.45F, 1.5F, 1.5F, 0.5F)
				.texOffs(209, 49).addBox(-0.25F, -1.3F, -1.6F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(2.7F, -9.8F, -4.6F, 0.0F, 0.15F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("q82", CubeListBuilder.create()
				.texOffs(231, 0).addBox(-0.6F, 0.0F, -5.4F, 1.0F, 2.0F, 8.5F)
				.texOffs(57, 38).addBox(-0.05F, -1.2F, -5.2F, 0.0F, 1.5F, 5.5F)
				.texOffs(110, 30).addBox(-0.5F, 1.6F, -4.8F, 1.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(-4.9F, -3.4F, -1.4F, 0.16F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("q83", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.6F, 0.0F, -5.4F, 1.0F, 2.0F, 8.5F)
				.texOffs(68, 38).addBox(-0.05F, -1.2F, -5.2F, 0.0F, 1.5F, 5.5F)
				.texOffs(126, 30).addBox(-0.5F, 1.6F, -4.8F, 1.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(4.9F, -3.4F, -1.4F, 0.16F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("q84", CubeListBuilder.create()
				.texOffs(237, 38).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(89, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -9.7F, -1.6F, -0.35F, 0.0F, -0.16F));
		PartDefinition p9 = p1.addOrReplaceChild("q85", CubeListBuilder.create()
				.texOffs(244, 38).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(93, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -9.7F, -1.6F, -0.35F, 0.0F, 0.16F));
		PartDefinition p10 = p1.addOrReplaceChild("q86", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(97, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -9.7F, 1.0F, -0.35F, 0.0F, -0.16F));
		PartDefinition p11 = p1.addOrReplaceChild("q87", CubeListBuilder.create()
				.texOffs(7, 45).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(101, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -9.7F, 1.0F, -0.35F, 0.0F, 0.16F));
		PartDefinition p12 = p1.addOrReplaceChild("q88", CubeListBuilder.create()
				.texOffs(14, 45).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(105, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -9.7F, 3.6F, -0.35F, 0.0F, -0.16F));
		PartDefinition p13 = p1.addOrReplaceChild("q89", CubeListBuilder.create()
				.texOffs(21, 45).addBox(-0.75F, -1.5F, -1.0F, 1.5F, 1.5F, 2.0F)
				.texOffs(109, 49).addBox(-0.45F, -2.2F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -9.7F, 3.6F, -0.35F, 0.0F, 0.16F));
		PartDefinition p14 = p1.addOrReplaceChild("q90", CubeListBuilder.create()
				.texOffs(28, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(113, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -7.0F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("q91", CubeListBuilder.create()
				.texOffs(35, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(117, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -7.0F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p16 = p1.addOrReplaceChild("q92", CubeListBuilder.create()
				.texOffs(42, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(121, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -4.4F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p17 = p1.addOrReplaceChild("q93", CubeListBuilder.create()
				.texOffs(49, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(125, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -4.4F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p18 = p1.addOrReplaceChild("q94", CubeListBuilder.create()
				.texOffs(56, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(129, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -1.8F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p19 = p1.addOrReplaceChild("q95", CubeListBuilder.create()
				.texOffs(63, 45).addBox(-0.8F, -1.3F, -0.95F, 1.5F, 1.5F, 2.0F)
				.texOffs(133, 49).addBox(-0.48F, -2.0F, -0.475F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -1.8F, 4.7F, -1.5F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-4.7F, -0.7F, -2.9F, 9.5F, 13.0F, 6.0F)
				.texOffs(19, 19).addBox(-3.4F, 1.0F, -3.3F, 7.0F, 9.5F, 1.0F)
				.texOffs(172, 19).addBox(-4.95F, 10.4F, -3.2F, 10.0F, 1.5F, 6.5F)
				.texOffs(70, 45).addBox(-1.2F, 10.0F, -3.8F, 2.5F, 2.5F, 1.0F)
				.texOffs(205, 19).addBox(-4.9F, -1.2F, -3.3F, 10.0F, 1.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("q96", CubeListBuilder.create()
				.texOffs(173, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(222, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-2.2F, 0.8F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p22 = p20.addOrReplaceChild("q97", CubeListBuilder.create()
				.texOffs(181, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(227, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(2.2F, 0.8F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p23 = p20.addOrReplaceChild("q98", CubeListBuilder.create()
				.texOffs(189, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(232, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-2.2F, 3.4F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p24 = p20.addOrReplaceChild("q99", CubeListBuilder.create()
				.texOffs(197, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(237, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(2.2F, 3.4F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p25 = p20.addOrReplaceChild("q100", CubeListBuilder.create()
				.texOffs(205, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(242, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-2.2F, 6.0F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p26 = p20.addOrReplaceChild("q101", CubeListBuilder.create()
				.texOffs(213, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(247, 45).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(2.2F, 6.0F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p27 = p20.addOrReplaceChild("q102", CubeListBuilder.create()
				.texOffs(221, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(0, 49).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(-2.2F, 8.6F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p28 = p20.addOrReplaceChild("q103", CubeListBuilder.create()
				.texOffs(229, 38).addBox(-0.9F, -1.7F, -1.1F, 2.0F, 1.5F, 2.0F)
				.texOffs(5, 49).addBox(-0.54F, -2.4F, -0.55F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(2.2F, 8.6F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p29 = p20.addOrReplaceChild("q104", CubeListBuilder.create()
				.texOffs(159, 45).addBox(-0.7F, -1.2F, -0.9F, 1.5F, 1.0F, 2.0F)
				.texOffs(137, 49).addBox(-0.42F, -1.9F, -0.45F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p30 = p20.addOrReplaceChild("q105", CubeListBuilder.create()
				.texOffs(166, 45).addBox(-0.7F, -1.2F, -0.9F, 1.5F, 1.0F, 2.0F)
				.texOffs(141, 49).addBox(-0.42F, -1.9F, -0.45F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.6F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p31 = p20.addOrReplaceChild("q106", CubeListBuilder.create()
				.texOffs(173, 45).addBox(-0.7F, -1.2F, -0.9F, 1.5F, 1.0F, 2.0F)
				.texOffs(145, 49).addBox(-0.42F, -1.9F, -0.45F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 7.2F, 2.9F, -1.35F, 0.0F, 0.0F));
		PartDefinition p32 = p20.addOrReplaceChild("q113", CubeListBuilder.create()
				.texOffs(92, 30).addBox(-2.3F, -1.4F, 0.0F, 4.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 11.4F, 2.6F, 0.55F, 0.0F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("q107", CubeListBuilder.create()
				.texOffs(180, 45).addBox(-0.5F, -1.2F, -0.9F, 1.0F, 1.0F, 2.0F)
				.texOffs(195, 49).addBox(-0.3F, -1.9F, -0.45F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.2F, -1.3F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p32.addOrReplaceChild("q108", CubeListBuilder.create()
				.texOffs(186, 45).addBox(-0.5F, -1.2F, -0.9F, 1.0F, 1.0F, 2.0F)
				.texOffs(198, 49).addBox(-0.3F, -1.9F, -0.45F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.2F, -1.3F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p35 = p32.addOrReplaceChild("q112", CubeListBuilder.create()
				.texOffs(43, 38).addBox(-1.6F, -1.1F, 0.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.2F, -0.2F, 0.0F, 0.0F));
		PartDefinition p36 = p35.addOrReplaceChild("q109", CubeListBuilder.create()
				.texOffs(77, 45).addBox(-0.45F, -1.3F, -1.0F, 1.0F, 1.5F, 2.0F)
				.texOffs(201, 49).addBox(-0.27F, -2.0F, -0.5F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p37 = p35.addOrReplaceChild("q111", CubeListBuilder.create()
				.texOffs(79, 38).addBox(-0.95F, -0.8F, 0.0F, 2.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.25F, 0.0F, 0.0F));
		PartDefinition p38 = p37.addOrReplaceChild("q110", CubeListBuilder.create()
				.texOffs(192, 45).addBox(-0.4F, -1.1F, -1.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(204, 49).addBox(-0.24F, -1.8F, -0.5F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.7F, 1.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p39 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(69, 0).addBox(-3.2F, -2.72F, -2.665F, 5.5F, 8.0F, 5.5F)
				.texOffs(183, 0).addBox(-3.4F, 4.98F, -2.965F, 6.0F, 4.5F, 6.0F)
				.texOffs(166, 30).addBox(1.5F, 5.38F, -2.165F, 1.0F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p40 = p39.addOrReplaceChild("q114", CubeListBuilder.create()
				.texOffs(66, 19).addBox(-3.8F, -1.3F, -3.6F, 6.5F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(-0.4F, -2.82F, 0.035F, 0.0F, 0.0F, -0.16F));
		PartDefinition p41 = p39.addOrReplaceChild("q115", CubeListBuilder.create()
				.texOffs(120, 19).addBox(-3.7F, -1.0F, -3.4F, 6.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(-0.8F, -1.42F, 0.035F, 0.0F, 0.0F, -0.26F));
		PartDefinition p42 = p39.addOrReplaceChild("q116", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-3.5F, -1.0F, -3.1F, 5.5F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(-1.0F, 0.18F, 0.035F, 0.0F, 0.0F, -0.36F));
		PartDefinition p43 = p39.addOrReplaceChild("q117", CubeListBuilder.create()
				.texOffs(83, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(149, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, -4.02F, -1.965F, 0.0F, 0.0F, -0.3F));
		PartDefinition p44 = p39.addOrReplaceChild("q118", CubeListBuilder.create()
				.texOffs(89, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(153, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, -4.02F, 0.135F, 0.0F, 0.0F, -0.3F));
		PartDefinition p45 = p39.addOrReplaceChild("q119", CubeListBuilder.create()
				.texOffs(95, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(157, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, -4.02F, 2.235F, 0.0F, 0.0F, -0.3F));
		PartDefinition p46 = p39.addOrReplaceChild("q120", CubeListBuilder.create()
				.texOffs(119, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-3.3F, 5.98F, 0.035F, 0.0F, 0.0F, -1.15F));
		PartDefinition p47 = p39.addOrReplaceChild("q121", CubeListBuilder.create()
				.texOffs(124, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-3.3F, 7.28F, 0.035F, 0.0F, 0.0F, -1.25F));
		PartDefinition p48 = p39.addOrReplaceChild("q122", CubeListBuilder.create()
				.texOffs(129, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-3.3F, 8.58F, 0.035F, 0.0F, 0.0F, -1.35F));
		PartDefinition p49 = p39.addOrReplaceChild("q123", CubeListBuilder.create()
				.texOffs(48, 49).addBox(-0.4F, 0.0F, -0.8F, 1.0F, 2.0F, 1.0F)
				.texOffs(52, 49).addBox(-0.4F, 0.0F, 0.8F, 1.0F, 2.0F, 1.0F)
				.texOffs(56, 49).addBox(-0.4F, 0.0F, 2.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 9.18F, -1.365F, 0.0F, 0.0F, 0.1F));
		PartDefinition p50 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(113, 0).addBox(-2.6F, 5.58F, -2.765F, 5.0F, 7.0F, 5.5F)
				.texOffs(23, 30).addBox(-2.8F, 5.18F, -2.965F, 5.5F, 1.5F, 6.0F)
				.texOffs(212, 30).addBox(-2.65F, 10.98F, -2.965F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p51 = p50.addOrReplaceChild("q124", CubeListBuilder.create()
				.texOffs(127, 38).addBox(-1.7F, 0.0F, -0.7F, 3.5F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.58F, -2.765F, 0.0F, 0.0F, 0.0F));
		PartDefinition p52 = p50.addOrReplaceChild("q125", CubeListBuilder.create()
				.texOffs(145, 38).addBox(-2.5F, -0.2F, -1.8F, 5.0F, 2.0F, 2.0F)
				.texOffs(10, 49).addBox(-2.05F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F)
				.texOffs(15, 49).addBox(-0.45F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F)
				.texOffs(20, 49).addBox(1.15F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.18F, -2.765F, 0.12F, 0.0F, 0.0F));
		PartDefinition p53 = p50.addOrReplaceChild("q126", CubeListBuilder.create()
				.texOffs(198, 45).addBox(-0.65F, -1.1F, -0.8F, 1.5F, 1.0F, 1.5F)
				.texOffs(161, 49).addBox(-0.39F, -1.8F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.78F, 2.835F, -1.4F, 0.0F, 0.0F));
		PartDefinition p54 = p50.addOrReplaceChild("q127", CubeListBuilder.create()
				.texOffs(204, 45).addBox(-0.65F, -1.1F, -0.8F, 1.5F, 1.0F, 1.5F)
				.texOffs(165, 49).addBox(-0.39F, -1.8F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 8.68F, 2.835F, -1.4F, 0.0F, 0.0F));
		PartDefinition p55 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(91, 0).addBox(-2.2F, -2.7F, -2.7F, 5.5F, 8.0F, 5.5F)
				.texOffs(207, 0).addBox(-2.4F, 5.0F, -3.0F, 6.0F, 4.5F, 6.0F)
				.texOffs(177, 30).addBox(-2.3F, 5.4F, -2.2F, 1.0F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p56 = p55.addOrReplaceChild("q128", CubeListBuilder.create()
				.texOffs(93, 19).addBox(-2.6F, -1.3F, -3.6F, 6.5F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.4F, -2.8F, 0.0F, 0.0F, 0.0F, 0.16F));
		PartDefinition p57 = p55.addOrReplaceChild("q129", CubeListBuilder.create()
				.texOffs(146, 19).addBox(-2.3F, -1.0F, -3.4F, 6.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.8F, -1.4F, 0.0F, 0.0F, 0.0F, 0.26F));
		PartDefinition p58 = p55.addOrReplaceChild("q130", CubeListBuilder.create()
				.texOffs(46, 30).addBox(-1.9F, -1.0F, -3.1F, 5.5F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(1.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.36F));
		PartDefinition p59 = p55.addOrReplaceChild("q131", CubeListBuilder.create()
				.texOffs(101, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(169, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, -4.0F, -2.0F, 0.0F, 0.0F, 0.3F));
		PartDefinition p60 = p55.addOrReplaceChild("q132", CubeListBuilder.create()
				.texOffs(107, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(173, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, -4.0F, 0.1F, 0.0F, 0.0F, 0.3F));
		PartDefinition p61 = p55.addOrReplaceChild("q133", CubeListBuilder.create()
				.texOffs(113, 45).addBox(-0.7F, -1.9F, -0.8F, 1.5F, 2.0F, 1.5F)
				.texOffs(177, 49).addBox(-0.42F, -2.6F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, -4.0F, 2.2F, 0.0F, 0.0F, 0.3F));
		PartDefinition p62 = p55.addOrReplaceChild("q134", CubeListBuilder.create()
				.texOffs(134, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(3.3F, 6.0F, 0.0F, 0.0F, 0.0F, 1.15F));
		PartDefinition p63 = p55.addOrReplaceChild("q135", CubeListBuilder.create()
				.texOffs(139, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(3.3F, 7.3F, 0.0F, 0.0F, 0.0F, 1.25F));
		PartDefinition p64 = p55.addOrReplaceChild("q136", CubeListBuilder.create()
				.texOffs(144, 45).addBox(-0.4F, -1.5F, -0.8F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(3.3F, 8.6F, 0.0F, 0.0F, 0.0F, 1.35F));
		PartDefinition p65 = p55.addOrReplaceChild("q137", CubeListBuilder.create()
				.texOffs(60, 49).addBox(-0.4F, 0.0F, -0.8F, 1.0F, 2.0F, 1.0F)
				.texOffs(64, 49).addBox(-0.4F, 0.0F, 0.8F, 1.0F, 2.0F, 1.0F)
				.texOffs(68, 49).addBox(-0.4F, 0.0F, 2.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 9.2F, -1.4F, 0.0F, 0.0F, -0.1F));
		PartDefinition p66 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(134, 0).addBox(-2.6F, 5.6F, -2.8F, 5.0F, 7.0F, 5.5F)
				.texOffs(69, 30).addBox(-2.8F, 5.2F, -3.0F, 5.5F, 1.5F, 6.0F)
				.texOffs(0, 38).addBox(-2.65F, 11.0F, -3.0F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p67 = p66.addOrReplaceChild("q138", CubeListBuilder.create()
				.texOffs(136, 38).addBox(-1.7F, 0.0F, -0.7F, 3.5F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.6F, -2.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p68 = p66.addOrReplaceChild("q139", CubeListBuilder.create()
				.texOffs(159, 38).addBox(-2.5F, -0.2F, -1.8F, 5.0F, 2.0F, 2.0F)
				.texOffs(25, 49).addBox(-2.05F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F)
				.texOffs(30, 49).addBox(-0.45F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F)
				.texOffs(35, 49).addBox(1.15F, 0.6F, -3.0F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.2F, -2.8F, 0.12F, 0.0F, 0.0F));
		PartDefinition p69 = p66.addOrReplaceChild("q140", CubeListBuilder.create()
				.texOffs(210, 45).addBox(-0.65F, -1.1F, -0.8F, 1.5F, 1.0F, 1.5F)
				.texOffs(181, 49).addBox(-0.39F, -1.8F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.8F, 2.8F, -1.4F, 0.0F, 0.0F));
		PartDefinition p70 = p66.addOrReplaceChild("q141", CubeListBuilder.create()
				.texOffs(216, 45).addBox(-0.65F, -1.1F, -0.8F, 1.5F, 1.0F, 1.5F)
				.texOffs(185, 49).addBox(-0.39F, -1.8F, -0.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 8.7F, 2.8F, -1.4F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 64);
	}
}
