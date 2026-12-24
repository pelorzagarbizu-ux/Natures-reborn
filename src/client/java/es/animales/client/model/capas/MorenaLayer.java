package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MorenaLayer {
	private MorenaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.8F, -2.5F, -4.0F, 3.5F, 5.0F, 9.0F)
				.texOffs(15, 24).addBox(-0.125F, -3.9F, -2.0F, 0.0F, 1.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 21.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 14).addBox(-1.8F, -2.6F, -3.75F, 3.5F, 4.5F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(50, 33).addBox(-1.45F, -2.1F, -6.6F, 3.0F, 2.5F, 3.0F)
				.texOffs(15, 40).addBox(-1.175F, 0.4F, -6.2F, 0.5F, 1.0F, 0.5F)
				.texOffs(17, 40).addBox(0.825F, 0.4F, -6.2F, 0.5F, 1.0F, 0.5F)
				.texOffs(9, 40).addBox(-1.0F, -1.5F, -7.1F, 0.5F, 1.0F, 1.0F)
				.texOffs(12, 40).addBox(0.5F, -1.5F, -7.1F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(29, 24).addBox(-1.3F, 0.0F, -4.4F, 2.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("seg1", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-1.875F, -2.55F, -0.6F, 4.0F, 5.0F, 5.5F)
				.texOffs(0, 33).addBox(-0.125F, -3.95F, -0.3F, 0.0F, 1.5F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("seg2", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.8F, -2.4F, -0.6F, 3.5F, 5.0F, 5.5F)
				.texOffs(10, 33).addBox(-0.125F, -3.8F, -0.3F, 0.0F, 1.5F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("seg3", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.65F, -2.2F, -0.6F, 3.5F, 4.5F, 5.5F)
				.texOffs(20, 33).addBox(-0.125F, -3.6F, -0.3F, 0.0F, 1.5F, 5.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("seg4", CubeListBuilder.create()
				.texOffs(18, 14).addBox(-1.4F, -1.9F, -0.6F, 3.0F, 4.0F, 5.5F)
				.texOffs(30, 33).addBox(-0.125F, -3.3F, -0.3F, 0.0F, 1.5F, 5.0F, new CubeDeformation(0.12F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("seg5", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.05F, -1.45F, -0.6F, 2.0F, 3.0F, 5.5F)
				.texOffs(40, 33).addBox(-0.125F, -2.85F, -0.3F, 0.0F, 1.5F, 5.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("seg6", CubeListBuilder.create()
				.texOffs(44, 24).addBox(-0.6F, -0.9F, -0.6F, 1.0F, 2.0F, 5.0F)
				.texOffs(0, 40).addBox(-0.125F, -2.3F, -0.3F, 0.0F, 1.5F, 4.5F, new CubeDeformation(0.18F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
