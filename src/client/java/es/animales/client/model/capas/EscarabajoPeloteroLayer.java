package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EscarabajoPeloteroLayer {
	private EscarabajoPeloteroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.5F, -1.4F, -0.9F, 5.0F, 3.0F, 5.0F)
				.texOffs(0, 34).addBox(-2.75F, -2.1F, -3.75F, 5.5F, 3.5F, 3.0F)
				.texOffs(46, 41).addBox(-2.0F, -2.6F, -3.25F, 4.0F, 1.0F, 2.0F)
				.texOffs(17, 34).addBox(-2.25F, 1.0F, -3.4F, 4.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 20.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 41).addBox(-1.5F, -1.1F, -1.75F, 3.0F, 2.0F, 2.0F)
				.texOffs(0, 45).addBox(-1.8F, 0.2F, -2.75F, 3.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.6F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(0, 48).addBox(-0.2F, -0.2F, -1.1F, 0.5F, 0.5F, 1.0F)
				.texOffs(55, 45).addBox(-0.45F, -0.4F, -1.7F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.1F, 0.2F, -1.5F, 0.1396F, 0.6981F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(3, 48).addBox(-0.2F, -0.2F, -1.1F, 0.5F, 0.5F, 1.0F)
				.texOffs(59, 45).addBox(-0.45F, -0.4F, -1.7F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.1F, 0.2F, -1.5F, 0.1396F, -0.6981F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_elytron", CubeListBuilder.create()
				.texOffs(20, 26).addBox(-2.95F, -0.2F, 0.0F, 3.0F, 3.0F, 5.0F)
				.texOffs(36, 34).addBox(-2.35F, -0.75F, 0.5F, 2.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-0.1F, -2.2F, -0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("left_elytron", CubeListBuilder.create()
				.texOffs(36, 26).addBox(0.05F, -0.2F, 0.0F, 3.0F, 3.0F, 5.0F)
				.texOffs(47, 34).addBox(0.15F, -0.75F, 0.5F, 2.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.1F, -2.2F, -0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-4.9F, -0.1F, -1.7F, 5.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(-0.6F, -1.6F, -1.1F, 0.0F, 1.4661F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(18, 41).addBox(0.0F, -0.1F, -1.7F, 5.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(0.6F, -1.6F, -1.1F, 0.0F, -1.4661F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.6F, -2.2F, 0.0F, -0.6632F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(27, 45).addBox(-2.58F, -0.5F, -0.5F, 2.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p11 = p10.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(46, 48).addBox(-4.0227F, -0.35F, -0.35F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.3F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p12 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.6F, -0.3F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(34, 45).addBox(-2.68F, -0.5F, -0.5F, 2.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p14 = p13.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(6, 48).addBox(-4.0733F, -0.35F, -0.35F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p15 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.2F, 0.6F, 1.6F, 0.0F, 0.7679F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(11, 45).addBox(-3.18F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(16, 48).addBox(-4.3265F, -0.35F, -0.35F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.9F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p18 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.6F, -2.2F, 0.0F, 0.6632F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(41, 45).addBox(0.0F, -0.5F, -0.5F, 2.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(55, 48).addBox(-0.2F, -0.35F, -0.35F, 4.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p21 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.6F, -0.3F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(48, 45).addBox(0.0F, -0.5F, -0.5F, 2.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(26, 48).addBox(-0.2F, -0.35F, -0.35F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.2F, 0.6F, 1.6F, 0.0F, -0.7679F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(19, 45).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(36, 48).addBox(-0.2F, -0.35F, -0.35F, 4.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.9F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p27 = root.addOrReplaceChild("ball", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.25F, -3.25F, -3.25F, 6.5F, 6.5F, 6.5F)
				.texOffs(0, 13).addBox(-2.4F, -4.0F, -2.4F, 5.0F, 8.0F, 5.0F)
				.texOffs(26, 0).addBox(-2.4F, -2.4F, -4.0F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(20, 13).addBox(-4.0F, -2.4F, -2.4F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 20.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
