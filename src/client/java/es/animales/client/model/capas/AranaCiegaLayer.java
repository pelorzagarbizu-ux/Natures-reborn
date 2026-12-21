package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AranaCiegaLayer {
	private AranaCiegaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.0F, -0.5F, -1.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 0).addBox(-3.0F, -3.0F, 0.5F, 6.0F, 5.0F, 7.0F)
				.texOffs(52, 0).addBox(-1.5F, -0.5F, 7.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0998F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 12).addBox(-1.5F, -1.0F, -4.0F, 3.0F, 2.0F, 1.0F)
				.texOffs(20, 12).addBox(-1.5F, 0.5F, -4.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(24, 12).addBox(0.5F, 0.5F, -4.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 12).addBox(-2.5F, 0.0F, -3.8F, 1.0F, 1.0F, 2.0F)
				.texOffs(14, 12).addBox(1.5F, 0.0F, -3.8F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 21.2998F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 21.8998F, -2.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_front_leg_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(-5.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6632F, 0.5585F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 21.8998F, -2.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_front_leg_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(0.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(4.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6632F, -0.5585F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg_mid_a", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 21.8998F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_leg_mid_a_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(-5.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.5585F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg_mid_a", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 21.8998F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_leg_mid_a_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(0.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(4.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.5585F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg_mid_b", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 21.8998F, 0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("right_leg_mid_b_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(-5.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, 0.5585F));
		PartDefinition p13 = root.addOrReplaceChild("left_leg_mid_b", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 21.8998F, 0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("left_leg_mid_b_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(0.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(4.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, -0.5585F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 21.8998F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("right_hind_leg_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(-5.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6632F, 0.5585F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 21.8998F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("left_hind_leg_s", CubeListBuilder.create()
				.texOffs(28, 12).addBox(0.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F)
				.texOffs(40, 0).addBox(4.5F, 0.5F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6632F, -0.5585F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
