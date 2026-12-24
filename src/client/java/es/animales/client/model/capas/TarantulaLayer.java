package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TarantulaLayer {
	private TarantulaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-2.75F, -1.9F, -2.5F, 5.5F, 3.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-2.25F, -1.7F, -2.75F, 4.5F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_fang", CubeListBuilder.create()
				.texOffs(32, 12).addBox(-0.875F, -1.0F, -1.6F, 2.0F, 2.5F, 2.0F)
				.texOffs(0, 32).addBox(-0.35F, 1.2F, -1.4F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-1.0F, 1.0F, -2.5F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_fang", CubeListBuilder.create()
				.texOffs(40, 12).addBox(-0.875F, -1.0F, -1.6F, 2.0F, 2.5F, 2.0F)
				.texOffs(2, 32).addBox(-0.35F, 1.2F, -1.4F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(1.0F, 1.0F, -2.5F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("right_palp", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-0.6F, -0.6F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.1F, 0.4F, -2.0F, -0.3142F, 0.384F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_palp_tip", CubeListBuilder.create()
				.texOffs(56, 12).addBox(-0.55F, -0.55F, -2.4F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 1.0123F, 0.0F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("left_palp", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-0.6F, -0.6F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.1F, 0.4F, -2.0F, -0.3142F, -0.384F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("left_palp_tip", CubeListBuilder.create()
				.texOffs(8, 18).addBox(-0.55F, -0.55F, -2.4F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 1.0123F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.25F, -3.0F, 0.0F, 6.5F, 5.5F, 6.0F)
				.texOffs(0, 12).addBox(-2.5F, -2.3F, 5.5F, 5.0F, 4.0F, 2.0F)
				.texOffs(14, 12).addBox(-2.375F, -3.7F, 1.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 2.4F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("spinners", CubeListBuilder.create()
				.texOffs(57, 30).addBox(-1.05F, -0.3F, 0.0F, 0.5F, 0.5F, 1.0F)
				.texOffs(60, 30).addBox(0.35F, -0.3F, 0.0F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.3F, 0.3F, -1.7F, 0.0F, -0.8727F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(44, 18).addBox(-5.23F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7679F));
		PartDefinition p13 = p12.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(13, 25).addBox(-8.7357F, -0.6F, -0.6F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.75F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9548F));
		PartDefinition p14 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.3F, 0.3F, -0.5F, 0.0F, -0.2793F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-4.98F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7679F));
		PartDefinition p16 = p15.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(40, 28).addBox(-8.5484F, -0.6F, -0.6F, 8.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9548F));
		PartDefinition p17 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.3F, 0.3F, 0.7F, 0.0F, 0.3142F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(13, 22).addBox(-4.98F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7679F));
		PartDefinition p19 = p18.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-8.5484F, -0.6F, -0.6F, 8.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9548F));
		PartDefinition p20 = p1.addOrReplaceChild("leg_r3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.3F, 0.3F, 1.9F, 0.0F, 0.8727F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("fem_r3", CubeListBuilder.create()
				.texOffs(16, 18).addBox(-5.48F, -0.75F, -0.75F, 5.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7679F));
		PartDefinition p22 = p21.addOrReplaceChild("tib_r3", CubeListBuilder.create()
				.texOffs(33, 25).addBox(-8.923F, -0.6F, -0.6F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9548F));
		PartDefinition p23 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.3F, 0.3F, -1.7F, 0.0F, 0.8727F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(26, 22).addBox(0.0F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7679F));
		PartDefinition p25 = p24.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-0.2F, -0.6F, -0.6F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.75F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9548F));
		PartDefinition p26 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.3F, 0.3F, -0.5F, 0.0F, 0.2793F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(39, 22).addBox(0.0F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7679F));
		PartDefinition p28 = p27.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(19, 30).addBox(-0.2F, -0.6F, -0.6F, 8.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9548F));
		PartDefinition p29 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.3F, 0.3F, 0.7F, 0.0F, -0.3142F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(0, 25).addBox(0.0F, -0.75F, -0.75F, 5.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7679F));
		PartDefinition p31 = p30.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(38, 30).addBox(-0.2F, -0.6F, -0.6F, 8.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9548F));
		PartDefinition p32 = p1.addOrReplaceChild("leg_l3", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.3F, 0.3F, 1.9F, 0.0F, -0.8727F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("fem_l3", CubeListBuilder.create()
				.texOffs(30, 18).addBox(0.0F, -0.75F, -0.75F, 5.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7679F));
		PartDefinition p34 = p33.addOrReplaceChild("tib_l3", CubeListBuilder.create()
				.texOffs(20, 28).addBox(-0.2F, -0.6F, -0.6F, 9.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9548F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
