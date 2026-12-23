package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HienaLayer {
	private HienaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.75F, -4.5F, -8.5F, 7.5F, 9.0F, 8.5F)
				.texOffs(32, 0).addBox(-3.25F, -4.0F, 0.0F, 6.5F, 7.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(30, 18).addBox(-1.25F, -2.0F, -1.0F, 2.5F, 2.0F, 8.0F)
				.texOffs(14, 30).addBox(-0.75F, -1.0F, 6.5F, 1.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -4.1F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(51, 30).addBox(-0.625F, 0.0F, -0.5F, 1.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(27, 30).addBox(-1.0F, 0.0F, -0.75F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-3.5F, -3.75F, -5.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(71, 18).addBox(-2.0F, -0.75F, -8.75F, 4.0F, 3.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(87, 18).addBox(-1.75F, 0.0F, -4.0F, 3.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(81, 30).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(97, 30).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -3.3F, -1.5F, 0.0F, 0.0F, -0.384F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(89, 30).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F)
				.texOffs(103, 30).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -3.3F, -1.5F, 0.0F, 0.0F, 0.384F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-1.75F, -3.5F, -2.0F, 3.5F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(51, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(104, 18).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-1.75F, -3.5F, -2.0F, 3.5F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(61, 18).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.625F, -3.5F, -2.25F, 3.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(-2.1F, 16.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 30).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 30).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(15, 18).addBox(-1.625F, -3.5F, -2.25F, 3.0F, 7.0F, 4.5F),
			PartPose.offsetAndRotation(2.1F, 16.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 30).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(68, 30).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
