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
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -5.5F, 6.0F, 7.0F, 6.0F)
				.texOffs(24, 0).addBox(-3.0F, -3.3F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(54, 24).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 5.5F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.5F, -7.0F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(42, 13).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -5.2F, 0.5585F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 13).addBox(-2.0F, -2.5F, -4.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(20, 24).addBox(-1.5F, -1.0F, -7.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(-1.0F, -2.4F, -1.0F, -0.2443F, 0.0F, -0.2094F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(50, 24).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.8029F, 0.0F, 0.1396F));
		PartDefinition p7 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(1.0F, -2.4F, -1.0F, -0.2443F, 0.0F, 0.2094F));
		PartDefinition p8 = p7.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(50, 24).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.8029F, 0.0F, -0.1396F));
		PartDefinition p9 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(44, 24).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.8F, -1.8F, 0.8F, 0.0F, -0.2094F, -1.0821F));
		PartDefinition p10 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(44, 24).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.8F, -1.8F, 0.8F, 0.0F, 0.2094F, 1.0821F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(12, 13).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(0, 24).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(32, 24).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-1.8F, 13.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(12, 13).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(0, 24).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(32, 24).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(1.8F, 13.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(8, 24).addBox(-1.0F, 5.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(32, 24).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.8F, 13.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(8, 24).addBox(-1.0F, 5.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(32, 24).addBox(-1.3F, 9.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.8F, 13.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
