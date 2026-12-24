package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HormigaCortahojasLayer {
	private HormigaCortahojasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(47, 0).addBox(-1.05F, -1.3F, -2.1F, 2.0F, 2.0F, 4.0F)
				.texOffs(58, 17).addBox(-0.8F, -2.1F, -1.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(60, 17).addBox(-0.8F, -2.1F, 0.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(62, 17).addBox(0.4F, -2.1F, -1.4F, 0.5F, 1.0F, 0.5F)
				.texOffs(0, 20).addBox(0.4F, -2.1F, 0.4F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-1.875F, -1.75F, -2.5F, 4.0F, 3.0F, 3.0F)
				.texOffs(7, 17).addBox(-1.8F, -2.2F, -1.1F, 1.5F, 1.0F, 1.5F)
				.texOffs(13, 17).addBox(0.4F, -2.2F, -1.1F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -2.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_mandible", CubeListBuilder.create()
				.texOffs(43, 17).addBox(-0.35F, -0.35F, -1.6F, 0.5F, 0.5F, 2.0F)
				.texOffs(14, 23).addBox(0.0F, -0.3F, -1.75F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-0.7F, 0.6F, -2.4F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_mandible", CubeListBuilder.create()
				.texOffs(48, 17).addBox(-0.35F, -0.35F, -1.6F, 0.5F, 0.5F, 2.0F)
				.texOffs(16, 23).addBox(-0.7F, -0.3F, -1.75F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.7F, 0.6F, -2.4F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(19, 17).addBox(-0.2F, -0.18F, -2.4F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(-0.7F, -1.1F, -2.0F, -0.7679F, 0.5934F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_antenna_tip", CubeListBuilder.create()
				.texOffs(25, 17).addBox(-0.2F, -0.18F, -2.2F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 1.1519F, 0.0F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(31, 17).addBox(-0.2F, -0.18F, -2.4F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.7F, -1.1F, -2.0F, -0.7679F, -0.5934F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("left_antenna_tip", CubeListBuilder.create()
				.texOffs(37, 17).addBox(-0.2F, -0.18F, -2.2F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 1.1519F, 0.0F, 0.0F));
		PartDefinition p9 = p2.addOrReplaceChild("leaf", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.15F, -8.0F, -4.5F, 0.5F, 8.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -1.2F, -3.0F, 0.0698F, 0.0F, 0.1047F));
		PartDefinition p10 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(19, 0).addBox(-1.7F, -1.75F, 0.4F, 3.5F, 3.0F, 3.5F)
				.texOffs(0, 17).addBox(-1.2F, -1.3F, 3.7F, 2.5F, 2.0F, 1.0F)
				.texOffs(53, 17).addBox(-0.55F, -0.6F, -1.0F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 3.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.9F, 0.5F, -1.3F, 0.0F, -0.6981F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-3.168F, -0.275F, -0.275F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-6.3939F, -0.21F, -0.21F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.885F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.9F, 0.5F, -0.2F, 0.0F, 0.0349F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(28, 22).addBox(-3.268F, -0.275F, -0.275F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(46, 20).addBox(-6.4633F, -0.21F, -0.21F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.1F, 0.0F, 0.0F, 0.0F, 0.0F, -1.885F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.9F, 0.5F, 0.9F, 0.0F, 0.733F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(36, 22).addBox(-3.568F, -0.275F, -0.275F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(2, 20).addBox(-6.6713F, -0.21F, -0.21F, 7.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-3.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.885F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.9F, 0.5F, -1.3F, 0.0F, 0.6981F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(7, 23).addBox(0.0F, -0.275F, -0.275F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-0.2F, -0.21F, -0.21F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.885F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.9F, 0.5F, -0.2F, 0.0F, -0.0349F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(44, 22).addBox(0.0F, -0.275F, -0.275F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(14, 22).addBox(-0.2F, -0.21F, -0.21F, 6.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.885F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.9F, 0.5F, 0.9F, 0.0F, -0.733F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(52, 22).addBox(0.0F, -0.275F, -0.275F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(17, 20).addBox(-0.2F, -0.21F, -0.21F, 7.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(3.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.885F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
