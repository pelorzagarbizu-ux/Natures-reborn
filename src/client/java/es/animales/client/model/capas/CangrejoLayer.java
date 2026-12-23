package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CangrejoLayer {
	private CangrejoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.75F, -2.4F, -3.5F, 9.5F, 2.5F, 6.0F)
				.texOffs(0, 16).addBox(-5.5F, -1.75F, -3.0F, 11.0F, 2.0F, 4.0F)
				.texOffs(0, 9).addBox(-4.0F, 0.1F, -3.0F, 8.0F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(39, 22).addBox(-1.375F, 0.1F, -3.95F, 3.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(47, 22).addBox(-0.375F, -1.6F, -0.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(27, 22).addBox(-0.8F, -3.1F, -0.85F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, -2.1F, -3.1F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(51, 22).addBox(-0.375F, -1.6F, -0.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(33, 22).addBox(-0.8F, -3.1F, -0.85F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.6F, -2.1F, -3.1F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p5 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(41, 16).addBox(-0.8F, -0.8F, -3.4F, 1.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(-3.75F, 0.1F, -2.75F, -0.1745F, 0.8029F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_hand", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-1.2375F, -1.925F, -3.575F, 2.5F, 4.0F, 4.0F)
				.texOffs(30, 16).addBox(-0.88F, 0.1F, -6.6F, 2.0F, 1.5F, 3.5F)
				.texOffs(18, 33).addBox(-0.605F, 0.15F, -7.26F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 0.0F, -1.0472F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(51, 16).addBox(-0.825F, -0.99F, -3.19F, 1.5F, 1.5F, 3.5F)
				.texOffs(22, 33).addBox(-0.605F, -0.55F, -3.85F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.32F, -3.19F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-0.8F, -0.8F, -3.4F, 1.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(3.75F, 0.1F, -2.75F, -0.1745F, -0.8029F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_hand", CubeListBuilder.create()
				.texOffs(27, 9).addBox(-1.0125F, -1.575F, -2.925F, 2.0F, 3.0F, 3.5F)
				.texOffs(19, 22).addBox(-0.72F, 0.1F, -5.4F, 1.5F, 1.5F, 2.5F)
				.texOffs(26, 33).addBox(-0.495F, 0.15F, -5.94F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 0.0F, 1.0472F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(10, 22).addBox(-0.675F, -0.81F, -2.61F, 1.5F, 1.0F, 3.0F)
				.texOffs(30, 33).addBox(-0.495F, -0.45F, -3.15F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.08F, -2.61F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-3.75F, 0.1F, -1.6F, 0.0F, -0.3491F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(40, 31).addBox(-3.74F, -0.55F, -0.55F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-6.13F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-3.75F, 0.1F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-3.94F, -0.55F, -0.55F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(15, 27).addBox(-6.2394F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-3.75F, 0.1F, 1.2F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(10, 31).addBox(-3.84F, -0.55F, -0.55F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(30, 27).addBox(-6.1847F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-3.75F, 0.1F, 2.6F, 0.0F, 0.6632F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(49, 31).addBox(-3.44F, -0.55F, -0.55F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(30, 29).addBox(-5.9658F, -0.425F, -0.425F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.1F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6755F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(3.75F, 0.1F, -1.6F, 0.0F, 0.3491F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(0, 33).addBox(0.0F, -0.55F, -0.55F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(45, 27).addBox(-0.2F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(3.75F, 0.1F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(20, 31).addBox(0.0F, -0.55F, -0.55F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.2F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(3.75F, 0.1F, 1.2F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(30, 31).addBox(0.0F, -0.55F, -0.55F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(15, 29).addBox(-0.2F, -0.425F, -0.425F, 6.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(3.75F, 0.1F, 2.6F, 0.0F, -0.6632F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(9, 33).addBox(0.0F, -0.55F, -0.55F, 3.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(44, 29).addBox(-0.2F, -0.425F, -0.425F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.6755F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
