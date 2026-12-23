package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GacelaLayer {
	private GacelaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.75F, -3.5F, -5.5F, 5.5F, 7.0F, 5.5F)
				.texOffs(22, 0).addBox(-2.625F, -3.25F, 0.0F, 5.0F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(6, 33).addBox(-0.5F, -0.25F, -0.4F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 5.75F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.5F, -7.75F, -1.5F, 3.0F, 9.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -4.75F, 0.5585F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-2.125F, -3.0F, -3.25F, 4.0F, 4.0F, 4.5F)
				.texOffs(37, 24).addBox(-1.375F, -1.25F, -6.25F, 3.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(58, 24).addBox(-0.875F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.8F, -2.0F, 0.4F, 0.0F, 0.1745F, -1.0123F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-0.875F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.8F, -2.0F, 0.4F, 0.0F, -0.1745F, 1.0123F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(50, 24).addBox(-0.5F, -4.75F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -2.7F, -0.8F, -0.2443F, 0.0F, -0.1745F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(10, 33).addBox(-0.375F, -4.0F, -0.4F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.5934F, 0.0F, 0.1396F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(54, 24).addBox(-0.5F, -4.75F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -2.7F, -0.8F, -0.2443F, 0.0F, 0.1745F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(14, 33).addBox(-0.375F, -4.0F, -0.4F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.5934F, 0.0F, -0.1396F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(17, 24).addBox(-1.0F, -3.0F, -1.5F, 2.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 13.0F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 13).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 33).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 1.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(27, 24).addBox(-1.0F, -3.0F, -1.5F, 2.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 13.0F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 13).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(26, 33).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 1.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.125F, -3.5F, -1.75F, 2.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-1.4F, 13.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 13).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 33).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 1.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 13).addBox(-1.125F, -3.5F, -1.75F, 2.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(1.4F, 13.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 13).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 8.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 33).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 1.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
