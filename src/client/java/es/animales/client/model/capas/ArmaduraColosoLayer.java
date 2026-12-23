package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraColosoLayer {
	private ArmaduraColosoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.9F, -9.2F, -4.8F, 10.0F, 10.0F, 10.0F)
				.texOffs(72, 33).addBox(-3.7F, -10.3F, -4.2F, 7.5F, 1.5F, 8.5F)
				.texOffs(52, 79).addBox(-5.3F, -7.6F, -5.4F, 10.5F, 2.0F, 1.5F)
				.texOffs(52, 55).addBox(-1.1F, -11.0F, -3.4F, 2.0F, 1.0F, 8.0F)
				.texOffs(69, 72).addBox(-1.0F, -7.0F, -5.8F, 2.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("q151", CubeListBuilder.create()
				.texOffs(0, 72).addBox(-2.0F, -2.4F, -1.8F, 4.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -9.2F, -4.6F, 0.42F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("q150", CubeListBuilder.create()
				.texOffs(58, 72).addBox(-1.5F, -2.8F, -1.4F, 3.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -2.2F, 0.0F, 0.16F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("q149", CubeListBuilder.create()
				.texOffs(0, 79).addBox(-1.0F, -2.6F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, 0.0F, -0.28F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("q148", CubeListBuilder.create()
				.texOffs(87, 84).addBox(-0.55F, -2.4F, -0.6F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.0F, -0.28F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("q152", CubeListBuilder.create()
				.texOffs(56, 84).addBox(-1.1F, -1.6F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(25, 88).addBox(-0.6F, -2.8F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -10.2F, -1.0F, -0.1F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("q153", CubeListBuilder.create()
				.texOffs(50, 33).addBox(-0.9F, -0.6F, -2.6F, 1.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(-4.9F, -5.4F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("q154", CubeListBuilder.create()
				.texOffs(61, 33).addBox(-0.3F, -0.6F, -2.6F, 1.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(4.9F, -5.4F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("q157", CubeListBuilder.create()
				.texOffs(8, 79).addBox(-0.9F, -0.9F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(40, 79).addBox(-0.75F, 2.0F, -0.8F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-5.6F, 0.2F, -3.0F, -1.25F, -0.28F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("q156", CubeListBuilder.create()
				.texOffs(91, 84).addBox(-0.55F, 0.0F, -0.6F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, -0.5F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("q155", CubeListBuilder.create()
				.texOffs(53, 88).addBox(-0.35F, 0.0F, -0.35F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.5F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("q160", CubeListBuilder.create()
				.texOffs(16, 79).addBox(-0.9F, -0.9F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(46, 79).addBox(-0.75F, 2.0F, -0.8F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(5.6F, 0.2F, -3.0F, -1.25F, 0.28F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("q159", CubeListBuilder.create()
				.texOffs(95, 84).addBox(-0.55F, 0.0F, -0.6F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, -0.5F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("q158", CubeListBuilder.create()
				.texOffs(55, 88).addBox(-0.35F, 0.0F, -0.35F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.5F, 0.0F, 0.0F));
		PartDefinition p16 = p1.addOrReplaceChild("q161", CubeListBuilder.create()
				.texOffs(24, 79).addBox(-1.2F, -2.8F, -0.7F, 2.5F, 3.0F, 1.5F)
				.texOffs(29, 88).addBox(-0.65F, -2.2F, -0.9F, 1.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(-4.4F, -9.4F, 1.4F, -0.1F, -0.3F, -0.5F));
		PartDefinition p17 = p1.addOrReplaceChild("q162", CubeListBuilder.create()
				.texOffs(32, 79).addBox(-1.2F, -2.8F, -0.7F, 2.5F, 3.0F, 1.5F)
				.texOffs(33, 88).addBox(-0.65F, -2.2F, -0.9F, 1.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(4.4F, -9.4F, 1.4F, -0.1F, 0.3F, 0.5F));
		PartDefinition p18 = p1.addOrReplaceChild("q163", CubeListBuilder.create()
				.texOffs(76, 79).addBox(-4.5F, 0.0F, -0.4F, 9.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -1.4F, 4.4F, 0.3F, 0.0F, 0.0F));
		PartDefinition p19 = p1.addOrReplaceChild("q164", CubeListBuilder.create()
				.texOffs(97, 79).addBox(-4.0F, 0.0F, -0.4F, 8.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.8F, 0.45F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-4.9F, -0.9F, -3.1F, 10.0F, 13.0F, 6.0F)
				.texOffs(58, 45).addBox(-5.2F, 10.2F, -3.4F, 10.5F, 2.0F, 7.0F)
				.texOffs(47, 84).addBox(-1.7F, 9.7F, -4.2F, 3.5F, 3.0F, 1.0F)
				.texOffs(57, 88).addBox(-0.8F, 10.4F, -4.5F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("q165", CubeListBuilder.create()
				.texOffs(94, 64).addBox(-4.3F, 0.0F, -1.4F, 8.5F, 5.0F, 1.5F)
				.texOffs(0, 84).addBox(-3.4F, 4.6F, -1.1F, 7.0F, 2.0F, 1.5F)
				.texOffs(107, 84).addBox(-2.5F, 6.6F, -0.9F, 5.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.4F, -3.0F, -0.04F, 0.0F, 0.0F));
		PartDefinition p22 = p20.addOrReplaceChild("q166", CubeListBuilder.create()
				.texOffs(80, 84).addBox(-1.2F, -1.2F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(61, 88).addBox(-0.6F, -0.6F, -0.75F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 2.6F, -4.6F, 0.0F, 0.0F, 0.785F));
		PartDefinition p23 = p20.addOrReplaceChild("q167", CubeListBuilder.create()
				.texOffs(15, 72).addBox(-4.0F, 0.0F, -0.3F, 8.0F, 4.0F, 1.5F)
				.texOffs(17, 84).addBox(-3.5F, 4.2F, -0.3F, 7.0F, 3.0F, 1.0F)
				.texOffs(33, 84).addBox(-3.0F, 7.4F, -0.3F, 6.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p20.addOrReplaceChild("q168", CubeListBuilder.create()
				.texOffs(93, 45).addBox(-4.5F, -0.8F, -3.7F, 9.0F, 1.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-3.3F, -2.82F, -2.765F, 5.5F, 7.0F, 5.5F)
				.texOffs(0, 33).addBox(-3.6F, 4.38F, -3.165F, 6.0F, 5.0F, 6.5F)
				.texOffs(72, 55).addBox(-3.8F, 6.58F, -3.465F, 6.5F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("q169", CubeListBuilder.create()
				.texOffs(44, 20).addBox(-4.3F, -2.4F, -4.2F, 7.5F, 3.0F, 8.5F),
			PartPose.offsetAndRotation(-0.6F, -2.62F, 0.035F, 0.0F, 0.0F, -0.12F));
		PartDefinition p27 = p25.addOrReplaceChild("q170", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-4.2F, -1.0F, -3.8F, 7.0F, 2.5F, 7.5F),
			PartPose.offsetAndRotation(-1.0F, -0.62F, 0.035F, 0.0F, 0.0F, -0.24F));
		PartDefinition p28 = p25.addOrReplaceChild("q171", CubeListBuilder.create()
				.texOffs(0, 55).addBox(-3.9F, -1.0F, -3.4F, 6.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(-1.2F, 1.18F, 0.035F, 0.0F, 0.0F, -0.34F));
		PartDefinition p29 = p25.addOrReplaceChild("q173", CubeListBuilder.create()
				.texOffs(107, 72).addBox(-1.2F, -2.2F, -1.2F, 2.5F, 2.5F, 2.5F)
				.texOffs(64, 84).addBox(-0.9F, -4.2F, -0.9F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.4F, -4.62F, 0.035F, 0.0F, 0.0F, -0.5F));
		PartDefinition p30 = p29.addOrReplaceChild("q172", CubeListBuilder.create()
				.texOffs(99, 84).addBox(-0.5F, -2.4F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.35F));
		PartDefinition p31 = p25.addOrReplaceChild("q174", CubeListBuilder.create()
				.texOffs(37, 88).addBox(-0.6F, -1.4F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-3.7F, 5.38F, 0.035F, 0.0F, 0.0F, -1.4F));
		PartDefinition p32 = p25.addOrReplaceChild("q175", CubeListBuilder.create()
				.texOffs(41, 88).addBox(-0.6F, -1.4F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-3.7F, 8.38F, 0.035F, 0.0F, 0.0F, -1.4F));
		PartDefinition p33 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(72, 0).addBox(-2.7F, 5.38F, -2.865F, 5.5F, 7.0F, 6.0F)
				.texOffs(0, 64).addBox(-2.8F, 10.78F, -3.165F, 5.5F, 1.5F, 6.5F)
				.texOffs(48, 64).addBox(-2.85F, 5.18F, -3.065F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p33.addOrReplaceChild("q176", CubeListBuilder.create()
				.texOffs(34, 72).addBox(-2.3F, 0.0F, -1.0F, 4.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.98F, -2.765F, -0.05F, 0.0F, 0.0F));
		PartDefinition p35 = p33.addOrReplaceChild("q177", CubeListBuilder.create()
				.texOffs(75, 72).addBox(-2.7F, 0.0F, -2.0F, 5.5F, 2.5F, 2.5F)
				.texOffs(119, 84).addBox(-2.45F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F)
				.texOffs(0, 88).addBox(-0.7F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F)
				.texOffs(5, 88).addBox(1.05F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 9.58F, -2.565F, 0.0F, 0.0F, 0.0F));
		PartDefinition p36 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(22, 20).addBox(-2.3F, -2.8F, -2.8F, 5.5F, 7.0F, 5.5F)
				.texOffs(25, 33).addBox(-2.6F, 4.4F, -3.2F, 6.0F, 5.0F, 6.5F)
				.texOffs(99, 55).addBox(-2.8F, 6.6F, -3.5F, 6.5F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p37 = p36.addOrReplaceChild("q178", CubeListBuilder.create()
				.texOffs(76, 20).addBox(-3.1F, -2.4F, -4.2F, 7.5F, 3.0F, 8.5F),
			PartPose.offsetAndRotation(0.6F, -2.6F, 0.0F, 0.0F, 0.0F, 0.12F));
		PartDefinition p38 = p36.addOrReplaceChild("q179", CubeListBuilder.create()
				.texOffs(29, 45).addBox(-2.6F, -1.0F, -3.8F, 7.0F, 2.5F, 7.5F),
			PartPose.offsetAndRotation(1.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.24F));
		PartDefinition p39 = p36.addOrReplaceChild("q180", CubeListBuilder.create()
				.texOffs(26, 55).addBox(-2.1F, -1.0F, -3.4F, 6.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(1.2F, 1.2F, 0.0F, 0.0F, 0.0F, 0.34F));
		PartDefinition p40 = p36.addOrReplaceChild("q182", CubeListBuilder.create()
				.texOffs(117, 72).addBox(-1.2F, -2.2F, -1.2F, 2.5F, 2.5F, 2.5F)
				.texOffs(72, 84).addBox(-0.9F, -4.2F, -0.9F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.4F, -4.6F, 0.0F, 0.0F, 0.0F, 0.5F));
		PartDefinition p41 = p40.addOrReplaceChild("q181", CubeListBuilder.create()
				.texOffs(103, 84).addBox(-0.5F, -2.4F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.35F));
		PartDefinition p42 = p36.addOrReplaceChild("q183", CubeListBuilder.create()
				.texOffs(45, 88).addBox(-0.6F, -1.4F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(3.7F, 5.4F, 0.0F, 0.0F, 0.0F, 1.4F));
		PartDefinition p43 = p36.addOrReplaceChild("q184", CubeListBuilder.create()
				.texOffs(49, 88).addBox(-0.6F, -1.4F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(3.7F, 8.4F, 0.0F, 0.0F, 0.0F, 1.4F));
		PartDefinition p44 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(95, 0).addBox(-2.7F, 5.4F, -2.9F, 5.5F, 7.0F, 6.0F)
				.texOffs(24, 64).addBox(-2.8F, 10.8F, -3.2F, 5.5F, 1.5F, 6.5F)
				.texOffs(71, 64).addBox(-2.85F, 5.2F, -3.1F, 5.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p45 = p44.addOrReplaceChild("q185", CubeListBuilder.create()
				.texOffs(46, 72).addBox(-2.3F, 0.0F, -1.0F, 4.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, -2.8F, -0.05F, 0.0F, 0.0F));
		PartDefinition p46 = p44.addOrReplaceChild("q186", CubeListBuilder.create()
				.texOffs(91, 72).addBox(-2.7F, 0.0F, -2.0F, 5.5F, 2.5F, 2.5F)
				.texOffs(10, 88).addBox(-2.45F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F)
				.texOffs(15, 88).addBox(-0.7F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F)
				.texOffs(20, 88).addBox(1.05F, 0.9F, -2.7F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 9.6F, -2.6F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
