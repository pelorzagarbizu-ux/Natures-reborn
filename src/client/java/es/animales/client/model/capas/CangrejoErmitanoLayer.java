package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CangrejoErmitanoLayer {
	private CangrejoErmitanoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-2.0F, -1.6F, -2.75F, 4.0F, 2.5F, 4.0F)
				.texOffs(43, 11).addBox(-1.625F, -1.25F, 1.0F, 3.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 20.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.95F, -0.1F, -3.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(55, 18).addBox(-0.3F, -1.9F, -0.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(6, 26).addBox(-0.6F, -3.0F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.9F, -1.4F, -2.6F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.3F, -1.9F, -0.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(10, 26).addBox(-0.6F, -3.0F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.9F, -1.4F, -2.6F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p5 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(52, 11).addBox(-0.175F, -0.15F, -3.4F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(-0.5F, -0.9F, -2.9F, -0.5934F, 0.4189F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-0.175F, -0.15F, -3.4F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.5F, -0.9F, -2.9F, -0.5934F, -0.4189F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("shell", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-3.0F, -3.75F, -0.75F, 6.0F, 6.0F, 4.0F)
				.texOffs(0, 0).addBox(-3.375F, -4.75F, 1.25F, 7.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 0.6F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("whorl", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.375F, -2.25F, -0.25F, 5.0F, 4.5F, 3.0F)
				.texOffs(26, 11).addBox(-1.375F, -1.9F, 2.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(24, 18).addBox(-0.375F, -1.5F, 3.6F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.5F, -2.5F, 5.0F, 0.3142F, 0.4189F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(31, 18).addBox(-0.6F, -0.6F, -2.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 0.4F, -2.1F, -0.1396F, 0.6981F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(36, 11).addBox(-0.8075F, -1.19F, -1.9125F, 1.5F, 2.5F, 2.0F)
				.texOffs(37, 18).addBox(-0.595F, 0.1F, -3.485F, 1.0F, 1.0F, 2.0F)
				.texOffs(14, 26).addBox(-0.3825F, 0.15F, -3.91F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.9F, 0.0F, -0.9774F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(43, 18).addBox(-0.5312F, -0.595F, -1.785F, 1.0F, 1.0F, 2.0F)
				.texOffs(18, 26).addBox(-0.3825F, -0.34F, -2.21F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.68F, -1.615F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(49, 18).addBox(-0.6F, -0.6F, -2.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 0.4F, -2.1F, -0.1396F, -0.6981F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(16, 11).addBox(-1.0925F, -1.61F, -2.5875F, 2.0F, 3.0F, 3.0F)
				.texOffs(8, 18).addBox(-0.805F, 0.1F, -4.715F, 1.5F, 1.5F, 2.5F)
				.texOffs(22, 26).addBox(-0.5175F, 0.15F, -5.29F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.9F, 0.0F, 0.9774F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(16, 18).addBox(-0.7188F, -0.805F, -2.415F, 1.5F, 1.0F, 2.5F)
				.texOffs(26, 26).addBox(-0.5175F, -0.46F, -2.99F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.92F, -2.185F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.75F, 0.3F, -1.4F, 0.0F, -0.4189F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-2.9F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-4.6522F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p18 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.75F, 0.3F, -0.2F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(20, 24).addBox(-3.1F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(12, 22).addBox(-4.7617F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p21 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.75F, 0.3F, 1.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-2.9F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(24, 22).addBox(-4.6522F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.75F, 0.3F, -1.4F, 0.0F, 0.4189F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(36, 24).addBox(0.0F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(36, 22).addBox(-0.2F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p27 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.75F, 0.3F, -0.2F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(44, 24).addBox(0.0F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p29 = p28.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(48, 22).addBox(-0.2F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p30 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.75F, 0.3F, 1.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(52, 24).addBox(0.0F, -0.475F, -0.475F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p32 = p31.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.2F, -0.375F, -0.375F, 5.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
