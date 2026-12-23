package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiempiesGiganteLayer {
	private CiempiesGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.163F, -1.341F, 0.0F, 4.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 22.659F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(17, 0).addBox(-2.1275F, -1.319F, -3.4F, 4.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.022F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(34, 7).addBox(-2.07F, -1.2834F, -3.4F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0356F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.993F, -1.2357F, -3.4F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0477F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-1.875F, -1.25F, -2.6F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(18, 27).addBox(-0.3F, -0.3F, -3.5F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(-0.9F, -0.8F, -2.4F, -0.2443F, 0.4189F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_antenna_tip", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-0.25F, -0.25F, -3.75F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, 0.3491F, 0.2443F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(26, 27).addBox(-0.3F, -0.3F, -3.5F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.9F, -0.8F, -2.4F, -0.2443F, -0.4189F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_antenna_tip", CubeListBuilder.create()
				.texOffs(9, 27).addBox(-0.25F, -0.25F, -3.75F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, 0.3491F, -0.2443F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("right_fang", CubeListBuilder.create()
				.texOffs(41, 27).addBox(-0.45F, -0.4F, -2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(18, 36).addBox(0.05F, -0.35F, -2.9F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 0.4F, -1.6F, 0.0F, -0.384F, 0.0F));
		PartDefinition p11 = p5.addOrReplaceChild("left_fang", CubeListBuilder.create()
				.texOffs(47, 27).addBox(-0.45F, -0.4F, -2.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(21, 36).addBox(-0.65F, -0.35F, -2.9F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 0.4F, -1.6F, 0.0F, 0.384F, 0.0F));
		PartDefinition p12 = p4.addOrReplaceChild("leg_r_n3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.793F, 0.2F, -1.9F, 0.0F, -0.4189F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("fem_r_n3", CubeListBuilder.create()
				.texOffs(53, 27).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p14 = p13.addOrReplaceChild("tib_r_n3", CubeListBuilder.create()
				.texOffs(24, 36).addBox(-2.1325F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p15 = p4.addOrReplaceChild("leg_l_n3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.793F, 0.2F, -1.9F, 0.0F, 0.4189F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_l_n3", CubeListBuilder.create()
				.texOffs(0, 32).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_l_n3", CubeListBuilder.create()
				.texOffs(30, 36).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p18 = p3.addOrReplaceChild("leg_r_n2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.87F, 0.2F, -1.9F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_r_n2", CubeListBuilder.create()
				.texOffs(6, 32).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_r_n2", CubeListBuilder.create()
				.texOffs(36, 36).addBox(-2.1888F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p21 = p3.addOrReplaceChild("leg_l_n2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.87F, 0.2F, -1.9F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_l_n2", CubeListBuilder.create()
				.texOffs(12, 32).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_l_n2", CubeListBuilder.create()
				.texOffs(42, 36).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p24 = p2.addOrReplaceChild("leg_r_n1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.9275F, 0.2F, -1.9F, 0.0F, -0.1396F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_r_n1", CubeListBuilder.create()
				.texOffs(18, 32).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_r_n1", CubeListBuilder.create()
				.texOffs(48, 36).addBox(-2.2308F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p27 = p2.addOrReplaceChild("leg_l_n1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.9275F, 0.2F, -1.9F, 0.0F, 0.1396F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("fem_l_n1", CubeListBuilder.create()
				.texOffs(24, 32).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p29 = p28.addOrReplaceChild("tib_l_n1", CubeListBuilder.create()
				.texOffs(54, 36).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p30 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.175F, -1.3485F, 0.0F, 4.5F, 2.5F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, -0.0075F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-2.163F, -1.341F, 0.0F, 4.5F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0075F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p32 = p31.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(17, 7).addBox(-2.1275F, -1.319F, 0.0F, 4.5F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.022F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(16, 14).addBox(-2.07F, -1.2834F, 0.0F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0356F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p33.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.993F, -1.2357F, 0.0F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0477F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p35 = p34.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(48, 14).addBox(-1.9F, -1.178F, 0.0F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0577F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p36 = p35.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-1.6262F, -1.0082F, 0.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1698F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p37 = p36.addOrReplaceChild("s8", CubeListBuilder.create()
				.texOffs(15, 21).addBox(-1.3262F, -0.8223F, 0.0F, 2.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.186F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p38 = p37.addOrReplaceChild("rattle", CubeListBuilder.create()
				.texOffs(34, 27).addBox(-1.125F, -0.8F, 0.0F, 2.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p39 = p38.addOrReplaceChild("right_cercus", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-0.375F, -0.35F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-0.7F, 0.0F, 1.2F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p40 = p38.addOrReplaceChild("left_cercus", CubeListBuilder.create()
				.texOffs(52, 21).addBox(-0.375F, -0.35F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.7F, 0.0F, 1.2F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p41 = p37.addOrReplaceChild("leg_r_s8", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.1262F, 0.2F, 1.5F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p42 = p41.addOrReplaceChild("fem_r_s8", CubeListBuilder.create()
				.texOffs(30, 32).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p43 = p42.addOrReplaceChild("tib_r_s8", CubeListBuilder.create()
				.texOffs(24, 39).addBox(-1.645F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p44 = p37.addOrReplaceChild("leg_l_s8", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.1262F, 0.2F, 1.5F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p45 = p44.addOrReplaceChild("fem_l_s8", CubeListBuilder.create()
				.texOffs(36, 32).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p46 = p45.addOrReplaceChild("tib_l_s8", CubeListBuilder.create()
				.texOffs(29, 39).addBox(-0.2F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p47 = p36.addOrReplaceChild("leg_r_s7", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.4262F, 0.2F, 1.5F, 0.0F, 0.4538F, 0.0F));
		PartDefinition p48 = p47.addOrReplaceChild("fem_r_s7", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p49 = p48.addOrReplaceChild("tib_r_s7", CubeListBuilder.create()
				.texOffs(34, 39).addBox(-1.8643F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p50 = p36.addOrReplaceChild("leg_l_s7", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.4262F, 0.2F, 1.5F, 0.0F, -0.4538F, 0.0F));
		PartDefinition p51 = p50.addOrReplaceChild("fem_l_s7", CubeListBuilder.create()
				.texOffs(48, 32).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p52 = p51.addOrReplaceChild("tib_l_s7", CubeListBuilder.create()
				.texOffs(39, 39).addBox(-0.2F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p53 = p35.addOrReplaceChild("leg_r_s6", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.7F, 0.2F, 1.5F, 0.0F, 0.3491F, 0.0F));
		PartDefinition p54 = p53.addOrReplaceChild("fem_r_s6", CubeListBuilder.create()
				.texOffs(54, 32).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p55 = p54.addOrReplaceChild("tib_r_s6", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-2.0645F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p56 = p35.addOrReplaceChild("leg_l_s6", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.7F, 0.2F, 1.5F, 0.0F, -0.3491F, 0.0F));
		PartDefinition p57 = p56.addOrReplaceChild("fem_l_s6", CubeListBuilder.create()
				.texOffs(0, 34).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p58 = p57.addOrReplaceChild("tib_l_s6", CubeListBuilder.create()
				.texOffs(6, 38).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p59 = p34.addOrReplaceChild("leg_r_s5", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.793F, 0.2F, 1.5F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p60 = p59.addOrReplaceChild("fem_r_s5", CubeListBuilder.create()
				.texOffs(6, 34).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p61 = p60.addOrReplaceChild("tib_r_s5", CubeListBuilder.create()
				.texOffs(12, 38).addBox(-2.1325F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p62 = p34.addOrReplaceChild("leg_l_s5", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.793F, 0.2F, 1.5F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p63 = p62.addOrReplaceChild("fem_l_s5", CubeListBuilder.create()
				.texOffs(12, 34).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p64 = p63.addOrReplaceChild("tib_l_s5", CubeListBuilder.create()
				.texOffs(18, 38).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p65 = p33.addOrReplaceChild("leg_r_s4", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.87F, 0.2F, 1.5F, 0.0F, 0.2094F, 0.0F));
		PartDefinition p66 = p65.addOrReplaceChild("fem_r_s4", CubeListBuilder.create()
				.texOffs(18, 34).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p67 = p66.addOrReplaceChild("tib_r_s4", CubeListBuilder.create()
				.texOffs(24, 38).addBox(-2.1888F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p68 = p33.addOrReplaceChild("leg_l_s4", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.87F, 0.2F, 1.5F, 0.0F, -0.2094F, 0.0F));
		PartDefinition p69 = p68.addOrReplaceChild("fem_l_s4", CubeListBuilder.create()
				.texOffs(24, 34).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p70 = p69.addOrReplaceChild("tib_l_s4", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p71 = p32.addOrReplaceChild("leg_r_s3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.9275F, 0.2F, 1.5F, 0.0F, 0.1396F, 0.0F));
		PartDefinition p72 = p71.addOrReplaceChild("fem_r_s3", CubeListBuilder.create()
				.texOffs(30, 34).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p73 = p72.addOrReplaceChild("tib_r_s3", CubeListBuilder.create()
				.texOffs(36, 38).addBox(-2.2308F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p74 = p32.addOrReplaceChild("leg_l_s3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.9275F, 0.2F, 1.5F, 0.0F, -0.1396F, 0.0F));
		PartDefinition p75 = p74.addOrReplaceChild("fem_l_s3", CubeListBuilder.create()
				.texOffs(36, 34).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p76 = p75.addOrReplaceChild("tib_l_s3", CubeListBuilder.create()
				.texOffs(42, 38).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p77 = p31.addOrReplaceChild("leg_r_s2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.963F, 0.2F, 1.5F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p78 = p77.addOrReplaceChild("fem_r_s2", CubeListBuilder.create()
				.texOffs(42, 34).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p79 = p78.addOrReplaceChild("tib_r_s2", CubeListBuilder.create()
				.texOffs(48, 38).addBox(-2.2568F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p80 = p31.addOrReplaceChild("leg_l_s2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.963F, 0.2F, 1.5F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p81 = p80.addOrReplaceChild("fem_l_s2", CubeListBuilder.create()
				.texOffs(48, 34).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p82 = p81.addOrReplaceChild("tib_l_s2", CubeListBuilder.create()
				.texOffs(54, 38).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p83 = p30.addOrReplaceChild("leg_r_s1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.975F, 0.2F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p84 = p83.addOrReplaceChild("fem_r_s1", CubeListBuilder.create()
				.texOffs(54, 34).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p85 = p84.addOrReplaceChild("tib_r_s1", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-2.2656F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p86 = p30.addOrReplaceChild("leg_l_s1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.975F, 0.2F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p87 = p86.addOrReplaceChild("fem_l_s1", CubeListBuilder.create()
				.texOffs(0, 36).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p88 = p87.addOrReplaceChild("tib_l_s1", CubeListBuilder.create()
				.texOffs(6, 39).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		PartDefinition p89 = p1.addOrReplaceChild("leg_r_body", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.963F, 0.2F, 1.5F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p90 = p89.addOrReplaceChild("fem_r_body", CubeListBuilder.create()
				.texOffs(6, 36).addBox(-2.14F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p91 = p90.addOrReplaceChild("tib_r_body", CubeListBuilder.create()
				.texOffs(12, 39).addBox(-2.2568F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4312F));
		PartDefinition p92 = p1.addOrReplaceChild("leg_l_body", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.963F, 0.2F, 1.5F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p93 = p92.addOrReplaceChild("fem_l_body", CubeListBuilder.create()
				.texOffs(12, 36).addBox(0.0F, -0.375F, -0.375F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p94 = p93.addOrReplaceChild("tib_l_body", CubeListBuilder.create()
				.texOffs(18, 39).addBox(-0.2F, -0.3F, -0.3F, 2.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.4312F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
