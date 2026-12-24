package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CangrejoAranaLayer {
	private CangrejoAranaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -2.6F, -2.75F, 6.0F, 4.0F, 6.5F)
				.texOffs(36, 11).addBox(-2.25F, -3.4F, -1.5F, 4.5F, 1.0F, 4.5F)
				.texOffs(0, 20).addBox(-1.8F, -1.75F, -4.0F, 3.5F, 3.0F, 2.0F)
				.texOffs(58, 46).addBox(-1.9F, -4.0F, -1.5F, 0.5F, 1.0F, 0.5F, new CubeDeformation(0.03F))
				.texOffs(60, 46).addBox(1.3F, -4.0F, -1.5F, 0.5F, 1.0F, 0.5F, new CubeDeformation(0.03F))
				.texOffs(62, 46).addBox(-0.3F, -4.3F, 0.5F, 0.5F, 1.0F, 0.5F)
				.texOffs(0, 48).addBox(-2.3F, -3.7F, 2.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(2, 48).addBox(1.7F, -3.7F, 2.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(4, 48).addBox(-0.3F, -4.0F, 3.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(55, 20).addBox(-1.0F, -1.1F, -5.6F, 0.5F, 0.5F, 2.0F)
				.texOffs(0, 25).addBox(0.5F, -1.1F, -5.6F, 0.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 46).addBox(-0.95F, 0.3F, -4.1F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(6, 48).addBox(-0.3F, -0.9F, -0.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(43, 20).addBox(-0.65F, -2.0F, -0.8F, 1.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(-1.1F, -0.9F, -3.6F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(8, 48).addBox(-0.3F, -0.9F, -0.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(49, 20).addBox(-0.65F, -2.0F, -0.8F, 1.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(1.1F, -0.9F, -3.6F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p5 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.6F, -0.6F, -7.5F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(-2.25F, 0.4F, -2.6F, 0.3491F, 0.6632F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-0.7F, -0.75F, -7.4F, 1.5F, 1.5F, 8.0F)
				.texOffs(11, 20).addBox(-0.45F, 0.2F, -10.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(46, 46).addBox(-0.25F, 0.3F, -10.6F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.25F, 0.0F, -1.117F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(19, 20).addBox(-0.4F, -0.4F, -2.75F, 1.0F, 1.0F, 3.0F)
				.texOffs(49, 46).addBox(-0.25F, -0.25F, -3.4F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -7.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(18, 11).addBox(-0.6F, -0.6F, -7.5F, 1.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(2.25F, 0.4F, -2.6F, 0.3491F, -0.6632F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-0.7F, -0.75F, -7.4F, 1.5F, 1.5F, 8.0F)
				.texOffs(27, 20).addBox(-0.45F, 0.2F, -10.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(52, 46).addBox(-0.25F, 0.3F, -10.6F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.25F, 0.0F, 1.117F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(35, 20).addBox(-0.4F, -0.4F, -2.75F, 1.0F, 1.0F, 3.0F)
				.texOffs(55, 46).addBox(-0.25F, -0.25F, -3.4F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -7.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.6F, 0.5F, -1.75F, 0.0F, -0.733F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(22, 44).addBox(-8.84F, -0.625F, -0.625F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-18.8859F, -0.425F, -0.425F, 19.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-8.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.6F, 0.5F, -0.25F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(40, 40).addBox(-9.84F, -0.625F, -0.625F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(5, 25).addBox(-19.498F, -0.425F, -0.425F, 19.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-9.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.6F, 0.5F, 1.25F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-9.84F, -0.625F, -0.625F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-19.498F, -0.425F, -0.425F, 19.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-9.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.6F, 0.5F, 2.75F, 0.0F, 0.733F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(42, 44).addBox(-8.84F, -0.625F, -0.625F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-18.8859F, -0.425F, -0.425F, 19.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-8.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.6F, 0.5F, -1.75F, 0.0F, 0.733F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(0, 46).addBox(0.0F, -0.625F, -0.625F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-0.2F, -0.425F, -0.425F, 19.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(8.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.6F, 0.5F, -0.25F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(22, 42).addBox(0.0F, -0.625F, -0.625F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-0.2F, -0.425F, -0.425F, 19.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(9.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.6F, 0.5F, 1.25F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(0, 44).addBox(0.0F, -0.625F, -0.625F, 10.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-0.2F, -0.425F, -0.425F, 19.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(9.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.6F, 0.5F, 2.75F, 0.0F, -0.733F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(20, 46).addBox(0.0F, -0.625F, -0.625F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-0.2F, -0.425F, -0.425F, 19.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(8.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
