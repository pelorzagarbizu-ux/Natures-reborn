package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PumaLayer {
	private PumaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.5F, -8.0F, 6.0F, 7.0F, 16.0F)
				.texOffs(76, 0).addBox(-2.0F, -4.1F, -6.5F, 4.0F, 1.0F, 13.0F)
				.texOffs(14, 36).addBox(-2.5F, -2.5F, -8.6F, 5.0F, 4.0F, 1.0F)
				.texOffs(0, 23).addBox(-2.0F, 3.1F, -6.0F, 4.0F, 1.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 14.0F)
				.texOffs(26, 36).addBox(-1.0F, -1.0F, 12.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(80, 23).addBox(-1.5F, -1.5F, 9.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 7.5F, -1.0472F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 23).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(104, 23).addBox(-2.0F, -3.0F, -4.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(36, 36).addBox(-2.9F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(36, 36).addBox(1.9F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(56, 36).addBox(-1.5F, 0.5F, -7.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(44, 36).addBox(-2.0F, 1.0F, -6.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(82, 36).addBox(-2.5F, -0.5F, -5.2F, 1.0F, 2.0F, 1.0F)
				.texOffs(82, 36).addBox(1.5F, -0.5F, -5.2F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(66, 36).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(76, 36).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, -2.5F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(76, 36).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, -2.5F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(92, 23).addBox(-1.8F, -1.5F, -1.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.3F))
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 36).addBox(-1.5F, 10.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(92, 23).addBox(-1.8F, -1.5F, -1.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.3F))
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 36).addBox(-1.5F, 10.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(64, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 36).addBox(-1.5F, 10.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 13.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(64, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 36).addBox(-1.5F, 10.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 13.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
