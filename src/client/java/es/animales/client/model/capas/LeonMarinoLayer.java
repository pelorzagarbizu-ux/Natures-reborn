package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeonMarinoLayer {
	private LeonMarinoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.0F, -7.5F, 7.0F, 6.0F, 15.0F)
				.texOffs(0, 21).addBox(-3.0F, 1.5F, -6.5F, 6.0F, 2.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 36).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 7.5F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(38, 21).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 36).addBox(-3.5F, -1.5F, -4.5F, 1.0F, 4.0F, 4.0F)
				.texOffs(0, 36).addBox(2.5F, -1.5F, -4.5F, 1.0F, 4.0F, 4.0F)
				.texOffs(24, 36).addBox(-1.0F, -0.2F, -8.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(16, 44).addBox(-0.5F, -0.5F, -8.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 36).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.7F, -2.5F, -1.0F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.7F, -2.5F, -1.0F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p6 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(10, 36).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 44).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.8F, 20.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 44).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.8F, 20.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 44).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.8F, 20.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(8, 44).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 36).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.8F, 20.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
