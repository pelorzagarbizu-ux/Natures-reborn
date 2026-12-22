package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OkapiLayer {
	private OkapiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -5.0F, -8.0F, 10.0F, 10.0F, 8.0F)
				.texOffs(58, 0).addBox(-5.0F, -4.0F, 0.0F, 10.0F, 9.0F, 8.0F, new CubeDeformation(0.1F))
				.texOffs(64, 18).addBox(-4.0F, -6.0F, -7.0F, 8.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 31).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.15F))
				.texOffs(52, 31).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-2.5F, -10.0F, -2.5F, 5.0F, 12.0F, 6.0F)
				.texOffs(94, 0).addBox(-3.0F, -4.0F, -3.0F, 6.0F, 6.0F, 7.0F)
				.texOffs(60, 18).addBox(-0.5F, -10.0F, 2.6F, 1.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -6.5F, 0.5585F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 18).addBox(-3.5F, -4.0F, -4.5F, 7.0F, 6.0F, 6.0F)
				.texOffs(94, 18).addBox(-2.5F, -1.5F, -9.0F, 5.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -9.5F, 0.0F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(12, 31).addBox(-2.0F, -7.0F, -0.5F, 4.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -3.4F, -0.2F, 0.0F, -0.1745F, -0.8378F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(12, 31).addBox(-2.0F, -7.0F, -0.5F, 4.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -3.4F, -0.2F, 0.0F, 0.1745F, 0.8378F));
		PartDefinition p7 = p4.addOrReplaceChild("ossicones", CubeListBuilder.create()
				.texOffs(60, 31).addBox(-2.0F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(60, 31).addBox(1.0F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -3.8F, -2.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(42, 31).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 18).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(114, 18).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(26, 31).addBox(-1.8F, 10.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-2.8F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(44, 18).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(114, 18).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(26, 31).addBox(-1.8F, 10.0F, -2.1F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(2.8F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(0, 31).addBox(-1.5F, 6.0F, -1.1F, 3.0F, 5.0F, 3.0F)
				.texOffs(26, 31).addBox(-1.8F, 10.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.8F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(0, 31).addBox(-1.5F, 6.0F, -1.1F, 3.0F, 5.0F, 3.0F)
				.texOffs(26, 31).addBox(-1.8F, 10.0F, -2.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.8F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
