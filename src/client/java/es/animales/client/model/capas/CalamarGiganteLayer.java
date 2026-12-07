package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CalamarGiganteLayer {
	private CalamarGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("fins", CubeListBuilder.create()
				.texOffs(22, 24).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(2.2F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(1.5556F, 13.5556F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 14.2F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(-1.5556F, 13.5556F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(-2.2F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(-1.5556F, 10.4444F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 9.8F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.5F, -0.5F, -10.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(1.5556F, 10.4444F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("tentacle_r", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.5F, -0.5F, -18.0F, 1.0F, 1.0F, 18.0F)
				.texOffs(64, 24).addBox(-1.0F, -1.0F, -20.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-1.0F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("tentacle_l", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.5F, -0.5F, -18.0F, 1.0F, 1.0F, 18.0F)
				.texOffs(64, 24).addBox(-1.0F, -1.0F, -20.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(1.0F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
