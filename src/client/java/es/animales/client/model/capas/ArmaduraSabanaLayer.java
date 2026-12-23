package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraSabanaLayer {
	private ArmaduraSabanaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.7F, -9.1F, -4.6F, 9.5F, 9.5F, 9.5F)
				.texOffs(82, 73).addBox(-3.2F, -9.8F, -6.6F, 6.5F, 2.5F, 3.0F)
				.texOffs(105, 73).addBox(-2.1F, -9.0F, -8.4F, 4.0F, 2.5F, 2.5F)
				.texOffs(19, 83).addBox(-1.0F, -9.2F, -8.8F, 2.0F, 1.0F, 1.0F)
				.texOffs(46, 79).addBox(-4.9F, -7.3F, -4.9F, 10.0F, 1.5F, 1.0F)
				.texOffs(78, 79).addBox(-0.8F, -7.6F, -5.2F, 1.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("q27", CubeListBuilder.create()
				.texOffs(115, 59).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-2.9568F, -0.8294F, -2.6F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p4 = p1.addOrReplaceChild("q28", CubeListBuilder.create()
				.texOffs(22, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-2.8283F, -0.7826F, 1.2F, 0.0F, 0.0F, 0.8981F));
		PartDefinition p5 = p1.addOrReplaceChild("q29", CubeListBuilder.create()
				.texOffs(0, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-4.265F, -2.5517F, -2.6F, 0.0F, 0.0F, 1.1868F));
		PartDefinition p6 = p1.addOrReplaceChild("q30", CubeListBuilder.create()
				.texOffs(35, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-4.0796F, -2.4267F, 1.2F, 0.0F, 0.0F, 1.3868F));
		PartDefinition p7 = p1.addOrReplaceChild("q31", CubeListBuilder.create()
				.texOffs(11, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-4.5748F, -4.6599F, -2.6F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p8 = p1.addOrReplaceChild("q32", CubeListBuilder.create()
				.texOffs(48, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-4.3759F, -4.439F, 1.2F, 0.0F, 0.0F, 1.8755F));
		PartDefinition p9 = p1.addOrReplaceChild("q33", CubeListBuilder.create()
				.texOffs(22, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-3.8136F, -6.6604F, -2.6F, 0.0F, 0.0F, 2.1642F));
		PartDefinition p10 = p1.addOrReplaceChild("q34", CubeListBuilder.create()
				.texOffs(61, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-3.6478F, -6.3486F, 1.2F, 0.0F, 0.0F, 2.3642F));
		PartDefinition p11 = p1.addOrReplaceChild("q35", CubeListBuilder.create()
				.texOffs(33, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-2.1596F, -8.085F, -2.6F, 0.0F, 0.0F, 2.6529F));
		PartDefinition p12 = p1.addOrReplaceChild("q36", CubeListBuilder.create()
				.texOffs(74, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-2.0657F, -7.7084F, 1.2F, 0.0F, 0.0F, 2.8529F));
		PartDefinition p13 = p1.addOrReplaceChild("q37", CubeListBuilder.create()
				.texOffs(44, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -8.6F, -2.6F, 0.0F, 0.0F, 3.1416F));
		PartDefinition p14 = p1.addOrReplaceChild("q38", CubeListBuilder.create()
				.texOffs(87, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -8.2F, 1.2F, 0.0F, 0.0F, 3.3416F));
		PartDefinition p15 = p1.addOrReplaceChild("q39", CubeListBuilder.create()
				.texOffs(55, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(2.1596F, -8.085F, -2.6F, 0.0F, 0.0F, 3.6303F));
		PartDefinition p16 = p1.addOrReplaceChild("q40", CubeListBuilder.create()
				.texOffs(100, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(2.0657F, -7.7084F, 1.2F, 0.0F, 0.0F, 3.8303F));
		PartDefinition p17 = p1.addOrReplaceChild("q41", CubeListBuilder.create()
				.texOffs(66, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(3.8136F, -6.6604F, -2.6F, 0.0F, 0.0F, 4.119F));
		PartDefinition p18 = p1.addOrReplaceChild("q42", CubeListBuilder.create()
				.texOffs(113, 41).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(3.6478F, -6.3486F, 1.2F, 0.0F, 0.0F, 4.319F));
		PartDefinition p19 = p1.addOrReplaceChild("q43", CubeListBuilder.create()
				.texOffs(77, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(4.5748F, -4.6599F, -2.6F, 0.0F, 0.0F, 4.6077F));
		PartDefinition p20 = p1.addOrReplaceChild("q44", CubeListBuilder.create()
				.texOffs(0, 50).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(4.3759F, -4.439F, 1.2F, 0.0F, 0.0F, 4.8077F));
		PartDefinition p21 = p1.addOrReplaceChild("q45", CubeListBuilder.create()
				.texOffs(88, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(4.265F, -2.5517F, -2.6F, 0.0F, 0.0F, 5.0964F));
		PartDefinition p22 = p1.addOrReplaceChild("q46", CubeListBuilder.create()
				.texOffs(13, 50).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(4.0796F, -2.4267F, 1.2F, 0.0F, 0.0F, 5.2964F));
		PartDefinition p23 = p1.addOrReplaceChild("q47", CubeListBuilder.create()
				.texOffs(99, 66).addBox(-1.6F, -0.4F, -1.3F, 3.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(2.9568F, -0.8294F, -2.6F, 0.0F, 0.0F, 5.5851F));
		PartDefinition p24 = p1.addOrReplaceChild("q48", CubeListBuilder.create()
				.texOffs(26, 50).addBox(-1.7F, -0.4F, -1.4F, 3.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(2.8283F, -0.7826F, 1.2F, 0.0F, 0.0F, 5.7851F));
		PartDefinition p25 = p1.addOrReplaceChild("q49", CubeListBuilder.create()
				.texOffs(26, 79).addBox(-1.3F, -2.2F, -0.6F, 2.5F, 2.5F, 1.0F)
				.texOffs(82, 79).addBox(-0.75F, -1.7F, -0.85F, 1.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-3.4F, -9.6F, -3.4F, 0.0F, 0.2F, -0.35F));
		PartDefinition p26 = p1.addOrReplaceChild("q50", CubeListBuilder.create()
				.texOffs(33, 79).addBox(-1.3F, -2.2F, -0.6F, 2.5F, 2.5F, 1.0F)
				.texOffs(86, 79).addBox(-0.75F, -1.7F, -0.85F, 1.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(3.4F, -9.6F, -3.4F, 0.0F, -0.2F, 0.35F));
		PartDefinition p27 = p1.addOrReplaceChild("q51", CubeListBuilder.create()
				.texOffs(25, 83).addBox(-0.7F, -0.6F, -1.55F, 1.5F, 1.0F, 0.5F)
				.texOffs(57, 83).addBox(-0.25F, -0.6F, -1.7F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(-2.3F, -8.6F, -5.3F, 0.0F, 0.0F, -0.12F));
		PartDefinition p28 = p1.addOrReplaceChild("q52", CubeListBuilder.create()
				.texOffs(29, 83).addBox(-0.7F, -0.6F, -1.55F, 1.5F, 1.0F, 0.5F)
				.texOffs(59, 83).addBox(-0.25F, -0.6F, -1.7F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(2.3F, -8.6F, -5.3F, 0.0F, 0.0F, 0.12F));
		PartDefinition p29 = p1.addOrReplaceChild("q53", CubeListBuilder.create()
				.texOffs(90, 79).addBox(-0.4F, 0.0F, -0.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, -6.8F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = p1.addOrReplaceChild("q54", CubeListBuilder.create()
				.texOffs(94, 79).addBox(-0.4F, 0.0F, -0.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, -6.8F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p31 = p1.addOrReplaceChild("q55", CubeListBuilder.create()
				.texOffs(110, 66).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 7.0F, 0.0F),
			PartPose.offsetAndRotation(-4.4F, -5.4F, 2.0F, 0.5F, 0.0F, -0.3F));
		PartDefinition p32 = p1.addOrReplaceChild("q56", CubeListBuilder.create()
				.texOffs(101, 73).addBox(-0.9F, 0.0F, 0.0F, 2.0F, 6.0F, 0.0F),
			PartPose.offsetAndRotation(-4.9F, -5.0F, 3.0F, 0.7F, 0.0F, -0.1F));
		PartDefinition p33 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-4.7F, -0.7F, -2.9F, 9.5F, 13.0F, 6.0F)
				.texOffs(25, 31).addBox(-5.0F, 9.6F, -3.2F, 10.0F, 2.0F, 6.5F)
				.texOffs(40, 79).addBox(-1.1F, 9.3F, -3.7F, 2.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p33.addOrReplaceChild("q57", CubeListBuilder.create()
				.texOffs(0, 83).addBox(-4.2F, -0.4F, -0.6F, 8.5F, 1.0F, 1.0F)
				.texOffs(33, 83).addBox(-3.85F, 0.4F, -0.55F, 1.0F, 1.5F, 0.5F)
				.texOffs(98, 79).addBox(-2.65F, 0.4F, -0.55F, 1.0F, 2.0F, 0.5F)
				.texOffs(101, 79).addBox(-1.45F, 0.4F, -0.55F, 1.0F, 2.5F, 0.5F)
				.texOffs(104, 79).addBox(-0.25F, 0.4F, -0.55F, 1.0F, 2.5F, 0.5F)
				.texOffs(107, 79).addBox(0.95F, 0.4F, -0.55F, 1.0F, 2.0F, 0.5F)
				.texOffs(110, 79).addBox(2.15F, 0.4F, -0.55F, 1.0F, 2.0F, 0.5F)
				.texOffs(36, 83).addBox(3.25F, 0.4F, -0.55F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, -3.0F, 0.18F, 0.0F, 0.0F));
		PartDefinition p35 = p33.addOrReplaceChild("q58", CubeListBuilder.create()
				.texOffs(69, 0).addBox(-0.9F, -6.0F, -0.35F, 2.0F, 12.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.4F, -3.0F, 0.0F, 0.0F, 0.7F));
		PartDefinition p36 = p33.addOrReplaceChild("q59", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-0.9F, -6.0F, -0.35F, 2.0F, 12.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.4F, 3.0F, 0.0F, 0.0F, -0.7F));
		PartDefinition p37 = p33.addOrReplaceChild("q60", CubeListBuilder.create()
				.texOffs(118, 73).addBox(-1.3F, -0.4F, -1.3F, 2.5F, 3.0F, 1.5F)
				.texOffs(68, 79).addBox(-1.4F, -0.6F, -1.5F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.4F, 10.8F, -3.2F, 0.0F, -0.1F, 0.0F));
		PartDefinition p38 = p33.addOrReplaceChild("q61", CubeListBuilder.create()
				.texOffs(94, 59).addBox(-4.5F, -0.6F, -0.4F, 9.0F, 5.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 2.8F, 0.1F, 0.0F, 0.0F));
		PartDefinition p39 = p33.addOrReplaceChild("q62", CubeListBuilder.create()
				.texOffs(58, 31).addBox(-4.8F, 0.0F, -3.0F, 9.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p40 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(79, 0).addBox(-3.2F, -2.72F, -2.665F, 5.5F, 6.5F, 5.5F)
				.texOffs(89, 31).addBox(-3.3F, 5.78F, -2.765F, 5.5F, 3.5F, 5.5F)
				.texOffs(63, 50).addBox(-3.45F, 5.38F, -2.965F, 6.0F, 1.0F, 6.0F)
				.texOffs(87, 50).addBox(-3.45F, 8.98F, -2.965F, 6.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p41 = p40.addOrReplaceChild("q67", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-3.5F, -1.5F, -3.5F, 6.0F, 2.5F, 7.0F)
				.texOffs(42, 73).addBox(-2.8F, -2.1F, -2.6F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-0.6F, -2.42F, 0.035F, 0.0F, 0.0F, -0.2F));
		PartDefinition p42 = p40.addOrReplaceChild("q68", CubeListBuilder.create()
				.texOffs(39, 50).addBox(-0.15F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(-3.4F, -1.02F, -1.565F, -0.25F, 0.0F, 0.35F));
		PartDefinition p43 = p40.addOrReplaceChild("q69", CubeListBuilder.create()
				.texOffs(43, 50).addBox(-0.15F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(-3.4F, -1.02F, 0.035F, 0.0F, 0.0F, 0.35F));
		PartDefinition p44 = p40.addOrReplaceChild("q70", CubeListBuilder.create()
				.texOffs(47, 50).addBox(-0.15F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(-3.4F, -1.02F, 1.635F, 0.25F, 0.0F, 0.35F));
		PartDefinition p45 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-2.5F, 6.58F, -2.665F, 5.0F, 6.0F, 5.5F)
				.texOffs(48, 59).addBox(-2.65F, 11.18F, -2.965F, 5.5F, 1.0F, 6.0F)
				.texOffs(0, 73).addBox(-2.6F, 8.58F, -2.815F, 5.0F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p46 = p45.addOrReplaceChild("q71", CubeListBuilder.create()
				.texOffs(94, 19).addBox(-2.9F, -1.0F, -3.2F, 6.0F, 3.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 6.38F, 0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p47 = p45.addOrReplaceChild("q72", CubeListBuilder.create()
				.texOffs(0, 79).addBox(-2.3F, -0.2F, -1.5F, 4.5F, 2.0F, 2.0F)
				.texOffs(39, 83).addBox(-1.85F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F)
				.texOffs(42, 83).addBox(-0.35F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F)
				.texOffs(45, 83).addBox(1.15F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 10.38F, -2.765F, 0.1F, 0.0F, 0.0F));
		PartDefinition p48 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-2.2F, -2.7F, -2.7F, 5.5F, 6.5F, 5.5F)
				.texOffs(0, 41).addBox(-2.3F, 5.8F, -2.8F, 5.5F, 3.5F, 5.5F)
				.texOffs(0, 59).addBox(-2.45F, 5.4F, -3.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(24, 59).addBox(-2.45F, 9.0F, -3.0F, 6.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p49 = p48.addOrReplaceChild("q73", CubeListBuilder.create()
				.texOffs(68, 19).addBox(-2.7F, -1.5F, -3.5F, 6.0F, 2.5F, 7.0F)
				.texOffs(62, 73).addBox(-2.0F, -2.1F, -2.6F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.6F, -2.4F, 0.0F, 0.0F, 0.0F, 0.2F));
		PartDefinition p50 = p48.addOrReplaceChild("q74", CubeListBuilder.create()
				.texOffs(51, 50).addBox(0.05F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(3.4F, -1.0F, -1.6F, -0.25F, 0.0F, -0.35F));
		PartDefinition p51 = p48.addOrReplaceChild("q75", CubeListBuilder.create()
				.texOffs(55, 50).addBox(0.05F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(3.4F, -1.0F, 0.0F, 0.0F, 0.0F, -0.35F));
		PartDefinition p52 = p48.addOrReplaceChild("q76", CubeListBuilder.create()
				.texOffs(59, 50).addBox(0.05F, 0.0F, -0.9F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(3.4F, -1.0F, 1.6F, 0.25F, 0.0F, -0.35F));
		PartDefinition p53 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(21, 19).addBox(-2.5F, 6.6F, -2.7F, 5.0F, 6.0F, 5.5F)
				.texOffs(71, 59).addBox(-2.65F, 11.2F, -3.0F, 5.5F, 1.0F, 6.0F)
				.texOffs(21, 73).addBox(-2.6F, 8.6F, -2.85F, 5.0F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p54 = p53.addOrReplaceChild("q77", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-2.9F, -1.0F, -3.2F, 6.0F, 3.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p55 = p53.addOrReplaceChild("q78", CubeListBuilder.create()
				.texOffs(13, 79).addBox(-2.3F, -0.2F, -1.5F, 4.5F, 2.0F, 2.0F)
				.texOffs(48, 83).addBox(-1.85F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F)
				.texOffs(51, 83).addBox(-0.35F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F)
				.texOffs(54, 83).addBox(1.15F, 0.5F, -2.4F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 10.4F, -2.8F, 0.1F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
