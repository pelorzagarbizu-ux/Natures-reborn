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
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 7.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 14.0F)
				.texOffs(30, 39).addBox(-1.0F, -1.0F, 12.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -2.0F, 7.5F, -1.0472F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 23).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(52, 39).addBox(-1.5F, 0.5F, -7.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(40, 39).addBox(-2.0F, 1.0F, -6.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, 11.5F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 47).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 47).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, -2.5F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 47).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, -2.5F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(16, 39).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(16, 39).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(16, 39).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.0F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(32, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(16, 39).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.0F, 15.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
