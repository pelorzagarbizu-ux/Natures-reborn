package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AnacondaLayer {
	private AnacondaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-4.0F, -4.0F, -7.0F, 8.0F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("seg0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("seg1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("seg2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("seg3", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("seg4", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("seg5", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -7.0F, 0.0F, 7.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("seg6", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-3.0F, -6.0F, 0.0F, 6.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("seg7", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("seg8", CubeListBuilder.create()
				.texOffs(42, 12).addBox(-2.0F, -4.0F, 0.0F, 4.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
