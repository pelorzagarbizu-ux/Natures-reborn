package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SerpienteLayer {
	private SerpienteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 23.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("seg0", CubeListBuilder.create()
				.texOffs(0, 6).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 12).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("seg1", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(44, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("seg2", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(44, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("seg3", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(44, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("seg4", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(44, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("seg5", CubeListBuilder.create()
				.texOffs(0, 6).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 12).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("seg6", CubeListBuilder.create()
				.texOffs(12, 6).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(20, 12).addBox(-1.0F, -2.0F, 0.5F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("seg7", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F)
				.texOffs(28, 12).addBox(-0.5F, -2.0F, 0.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("seg8", CubeListBuilder.create()
				.texOffs(34, 6).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F)
				.texOffs(34, 12).addBox(-0.5F, -2.0F, 0.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("rattle", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(4, 16).addBox(-0.5F, -0.5F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(8, 16).addBox(-0.5F, -0.5F, 2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -1.5F, -1.0F, 6.0F, 3.0F, 3.0F)
				.texOffs(48, 0).addBox(-2.0F, -1.5F, -4.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(10, 12).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(40, 12).addBox(-2.5F, -2.4F, -3.6F, 1.0F, 1.0F, 2.0F)
				.texOffs(40, 12).addBox(1.5F, -2.4F, -3.6F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 22.8F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(18, 0).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p12.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(46, 12).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F)
				.texOffs(52, 12).addBox(-1.0F, 0.0F, -4.0F, 1.0F, 0.0F, 2.0F)
				.texOffs(58, 12).addBox(0.0F, 0.0F, -4.0F, 1.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
