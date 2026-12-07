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
				.texOffs(16, 0).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("seg1", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("seg2", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("seg3", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("seg4", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("seg5", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("rattle", CubeListBuilder.create()
				.texOffs(58, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 6).addBox(-0.5F, -0.5F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(4, 6).addBox(-0.5F, -0.5F, 2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -1.5F, -4.0F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 22.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
