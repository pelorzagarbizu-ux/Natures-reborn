package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MedusaLayer {
	private MedusaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -0.5F, -6.0F, 12.0F, 3.0F, 12.0F)
				.texOffs(0, 15).addBox(-5.0F, -2.75F, -5.0F, 10.0F, 2.5F, 10.0F)
				.texOffs(40, 15).addBox(-3.5F, -4.25F, -3.5F, 7.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("skirt", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-5.9F, 0.0F, -5.9F, 12.0F, 2.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(76, 15).addBox(-2.25F, -0.5F, -2.25F, 4.5F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("oral0", CubeListBuilder.create()
				.texOffs(34, 28).addBox(-1.5F, 0.0F, -0.25F, 3.0F, 4.0F, 0.5F)
				.texOffs(94, 15).addBox(-0.25F, 0.0F, -1.4F, 0.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.9899F, 1.25F, 0.9899F, 0.0F, 0.7854F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("oralb0", CubeListBuilder.create()
				.texOffs(62, 28).addBox(-1.25F, 0.0F, -0.25F, 2.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("oralc0", CubeListBuilder.create()
				.texOffs(86, 28).addBox(-0.875F, 0.0F, -0.25F, 2.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("oral1", CubeListBuilder.create()
				.texOffs(41, 28).addBox(-1.5F, 0.0F, -0.25F, 3.0F, 4.0F, 0.5F)
				.texOffs(101, 15).addBox(-0.25F, 0.0F, -1.4F, 0.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.9899F, 1.25F, -0.9899F, 0.0F, 2.3562F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("oralb1", CubeListBuilder.create()
				.texOffs(68, 28).addBox(-1.25F, 0.0F, -0.25F, 2.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("oralc1", CubeListBuilder.create()
				.texOffs(91, 28).addBox(-0.875F, 0.0F, -0.25F, 2.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("oral2", CubeListBuilder.create()
				.texOffs(48, 28).addBox(-1.5F, 0.0F, -0.25F, 3.0F, 4.0F, 0.5F)
				.texOffs(108, 15).addBox(-0.25F, 0.0F, -1.4F, 0.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-0.9899F, 1.25F, -0.9899F, 0.0F, 3.927F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("oralb2", CubeListBuilder.create()
				.texOffs(74, 28).addBox(-1.25F, 0.0F, -0.25F, 2.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("oralc2", CubeListBuilder.create()
				.texOffs(96, 28).addBox(-0.875F, 0.0F, -0.25F, 2.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p1.addOrReplaceChild("oral3", CubeListBuilder.create()
				.texOffs(55, 28).addBox(-1.5F, 0.0F, -0.25F, 3.0F, 4.0F, 0.5F)
				.texOffs(115, 15).addBox(-0.25F, 0.0F, -1.4F, 0.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-0.9899F, 1.25F, 0.9899F, 0.0F, 5.4978F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("oralb3", CubeListBuilder.create()
				.texOffs(80, 28).addBox(-1.25F, 0.0F, -0.25F, 2.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("oralc3", CubeListBuilder.create()
				.texOffs(101, 28).addBox(-0.875F, 0.0F, -0.25F, 2.0F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p1.addOrReplaceChild("tent0", CubeListBuilder.create()
				.texOffs(2, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 5.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("tentb0", CubeListBuilder.create()
				.texOffs(4, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p1.addOrReplaceChild("tent1", CubeListBuilder.create()
				.texOffs(6, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(2.6F, 3.0F, 4.5033F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("tentb1", CubeListBuilder.create()
				.texOffs(122, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 6.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p1.addOrReplaceChild("tent2", CubeListBuilder.create()
				.texOffs(8, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(4.5033F, 3.0F, 2.6F, 0.0F, 1.0472F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("tentb2", CubeListBuilder.create()
				.texOffs(68, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 7.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p1.addOrReplaceChild("tent3", CubeListBuilder.create()
				.texOffs(10, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(5.2F, 3.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("tentb3", CubeListBuilder.create()
				.texOffs(12, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p1.addOrReplaceChild("tent4", CubeListBuilder.create()
				.texOffs(14, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(4.5033F, 3.0F, -2.6F, 0.0F, 2.0944F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("tentb4", CubeListBuilder.create()
				.texOffs(124, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 6.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p1.addOrReplaceChild("tent5", CubeListBuilder.create()
				.texOffs(16, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(2.6F, 3.0F, -4.5033F, 0.0F, 2.618F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("tentb5", CubeListBuilder.create()
				.texOffs(70, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 7.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p1.addOrReplaceChild("tent6", CubeListBuilder.create()
				.texOffs(18, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.2F, 0.0F, 3.1416F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("tentb6", CubeListBuilder.create()
				.texOffs(20, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = p1.addOrReplaceChild("tent7", CubeListBuilder.create()
				.texOffs(22, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(-2.6F, 3.0F, -4.5033F, 0.0F, 3.6652F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("tentb7", CubeListBuilder.create()
				.texOffs(126, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 6.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p32 = p1.addOrReplaceChild("tent8", CubeListBuilder.create()
				.texOffs(24, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(-4.5033F, 3.0F, -2.6F, 0.0F, 4.1888F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("tentb8", CubeListBuilder.create()
				.texOffs(72, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 7.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p1.addOrReplaceChild("tent9", CubeListBuilder.create()
				.texOffs(26, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(-5.2F, 3.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
		PartDefinition p35 = p34.addOrReplaceChild("tentb9", CubeListBuilder.create()
				.texOffs(28, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p36 = p1.addOrReplaceChild("tent10", CubeListBuilder.create()
				.texOffs(30, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(-4.5033F, 3.0F, 2.6F, 0.0F, 5.236F, 0.0F));
		PartDefinition p37 = p36.addOrReplaceChild("tentb10", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 6.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p38 = p1.addOrReplaceChild("tent11", CubeListBuilder.create()
				.texOffs(32, 28).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 5.0F, 0.5F),
			PartPose.offsetAndRotation(-2.6F, 3.0F, 4.5033F, 0.0F, 5.7596F, 0.0F));
		PartDefinition p39 = p38.addOrReplaceChild("tentb11", CubeListBuilder.create()
				.texOffs(74, 15).addBox(-0.25F, 0.0F, -0.25F, 0.5F, 7.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
