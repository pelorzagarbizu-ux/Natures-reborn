package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CangrejoHerraduraLayer {
	private CangrejoHerraduraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.75F, -1.5F, -4.75F, 11.5F, 3.0F, 7.5F)
				.texOffs(0, 25).addBox(-4.5F, -1.25F, -6.0F, 9.0F, 2.5F, 1.5F)
				.texOffs(21, 25).addBox(-3.0F, -1.0F, -6.75F, 6.0F, 2.0F, 1.0F)
				.texOffs(0, 11).addBox(-4.125F, -2.9F, -3.9F, 8.0F, 2.0F, 6.0F)
				.texOffs(29, 19).addBox(-2.25F, -3.6F, -2.25F, 4.5F, 1.0F, 4.0F)
				.texOffs(28, 11).addBox(-4.0F, -1.4F, 2.5F, 8.0F, 2.5F, 3.0F)
				.texOffs(11, 19).addBox(-3.0F, -1.1F, 5.5F, 6.0F, 2.0F, 3.0F)
				.texOffs(46, 19).addBox(-1.0F, -2.1F, 3.0F, 2.0F, 1.0F, 4.0F)
				.texOffs(25, 30).addBox(-4.9F, 0.3F, 4.2F, 1.5F, 0.5F, 0.5F)
				.texOffs(29, 30).addBox(-4.9F, 0.3F, 5.45F, 1.5F, 0.5F, 0.5F)
				.texOffs(33, 30).addBox(-4.5F, 0.3F, 6.7F, 1.5F, 0.5F, 0.5F)
				.texOffs(37, 30).addBox(-4.5F, 0.3F, 7.95F, 1.5F, 0.5F, 0.5F)
				.texOffs(41, 30).addBox(3.4F, 0.3F, 4.2F, 1.5F, 0.5F, 0.5F)
				.texOffs(45, 30).addBox(3.4F, 0.3F, 5.45F, 1.5F, 0.5F, 0.5F)
				.texOffs(49, 30).addBox(3.0F, 0.3F, 6.7F, 1.5F, 0.5F, 0.5F)
				.texOffs(53, 30).addBox(3.0F, 0.3F, 7.95F, 1.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 20.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 25).addBox(-1.25F, 0.75F, -4.4F, 2.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(50, 11).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.4F, 8.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.35F, -0.35F, -0.25F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("abdomen", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.9F, -3.0F, 0.0F, -0.4189F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(48, 29).addBox(-2.2F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p8 = p7.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(43, 25).addBox(-3.1529F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p9 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.9F, -1.5F, 0.0F, -0.1047F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(53, 29).addBox(-2.2F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p11 = p10.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(51, 25).addBox(-3.1529F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p12 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.9F, 0.0F, 0.0F, 0.2094F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(58, 29).addBox(-2.2F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p14 = p13.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-3.1529F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p15 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.9F, 1.5F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-2.2F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p17 = p16.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(8, 29).addBox(-3.1529F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p18 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.9F, -3.0F, 0.0F, 0.4189F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(5, 30).addBox(0.0F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p20 = p19.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(16, 29).addBox(-0.2F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3614F));
		PartDefinition p21 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.9F, -1.5F, 0.0F, 0.1047F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(10, 30).addBox(0.0F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p23 = p22.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(24, 29).addBox(-0.2F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3614F));
		PartDefinition p24 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.9F, 0.0F, 0.0F, -0.2094F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(15, 30).addBox(0.0F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p26 = p25.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(32, 29).addBox(-0.2F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3614F));
		PartDefinition p27 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.9F, 1.5F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(20, 30).addBox(0.0F, -0.35F, -0.35F, 2.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p29 = p28.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(40, 29).addBox(-0.2F, -0.25F, -0.25F, 3.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3614F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
