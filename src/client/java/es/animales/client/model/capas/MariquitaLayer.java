package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MariquitaLayer {
	private MariquitaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.95F, -1.6F, -1.9F, 6.0F, 2.5F, 6.0F)
				.texOffs(30, 9).addBox(-2.375F, -2.0F, -3.75F, 5.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-1.5F, -1.0F, -1.4F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.3F, -3.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-0.15F, -0.15F, -1.4F, 0.5F, 0.5F, 1.5F)
				.texOffs(42, 23).addBox(-0.3F, -0.3F, -1.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-0.8F, -0.9F, -0.8F, -0.8378F, 0.6283F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(28, 19).addBox(-0.15F, -0.15F, -1.4F, 0.5F, 0.5F, 1.5F)
				.texOffs(44, 23).addBox(-0.3F, -0.3F, -1.9F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.8F, -0.9F, -0.8F, -0.8378F, -0.6283F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_elytron", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-3.5F, 0.1F, 0.0F, 3.5F, 3.0F, 6.0F)
				.texOffs(0, 9).addBox(-2.9F, -0.7F, 0.7F, 3.0F, 1.0F, 4.5F)
				.texOffs(52, 15).addBox(-1.9F, -1.25F, 1.5F, 2.0F, 0.5F, 3.0F)
				.texOffs(10, 19).addBox(-2.775F, 0.6F, 5.75F, 3.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(-0.02F, -2.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("left_elytron", CubeListBuilder.create()
				.texOffs(43, 0).addBox(0.0F, 0.1F, 0.0F, 3.5F, 3.0F, 6.0F)
				.texOffs(15, 9).addBox(0.0F, -0.7F, 0.7F, 3.0F, 1.0F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(0, 19).addBox(0.0F, -1.25F, 1.5F, 2.0F, 0.5F, 3.0F)
				.texOffs(17, 19).addBox(0.025F, 0.6F, 5.75F, 3.0F, 2.0F, 0.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.02F, -2.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-6.4F, -0.1F, -1.8F, 6.5F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(-0.6F, -1.7F, -0.6F, 0.0F, 1.4312F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(21, 15).addBox(0.0F, -0.1F, -1.8F, 6.5F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(0.6F, -1.7F, -0.6F, 0.0F, -1.4312F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.4F, 0.4F, -1.9F, 0.0F, -0.5585F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(34, 23).addBox(-1.68F, -0.3F, -0.3F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p11 = p10.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(32, 19).addBox(-2.7649F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.501F));
		PartDefinition p12 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.4F, 0.4F, -0.2F, 0.0F, 0.0698F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-1.78F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p14 = p13.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(39, 19).addBox(-2.7982F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.501F));
		PartDefinition p15 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.4F, 0.4F, 1.5F, 0.0F, 0.6283F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(19, 23).addBox(-1.88F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(46, 19).addBox(-2.8315F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-1.7F, 0.0F, 0.0F, 0.0F, 0.0F, -1.501F));
		PartDefinition p18 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.4F, 0.4F, -1.9F, 0.0F, 0.5585F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(38, 23).addBox(0.0F, -0.3F, -0.3F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(53, 19).addBox(-0.2F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.501F));
		PartDefinition p21 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.4F, 0.4F, -0.2F, 0.0F, -0.0698F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(24, 23).addBox(0.0F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.2F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.501F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.4F, 0.4F, 1.5F, 0.0F, -0.6283F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(29, 23).addBox(0.0F, -0.3F, -0.3F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(7, 23).addBox(-0.2F, -0.225F, -0.225F, 3.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(1.7F, 0.0F, 0.0F, 0.0F, 0.0F, 1.501F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
