package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboArticoLayer {
	private LoboArticoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-3.7F, -3.5F, -8.0F, 7.0F, 7.0F, 7.0F)
				.texOffs(60, 0).addBox(-3.4F, -3.2F, -1.0F, 7.0F, 6.0F, 6.0F)
				.texOffs(0, 15).addBox(-3.6F, -3.4F, 5.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(0, 0).addBox(-4.8F, -4.6F, -9.5F, 10.0F, 9.0F, 6.0F)
				.texOffs(100, 15).addBox(-3.5F, 3.0F, -9.0F, 7.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(22, 15).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(42, 25).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(76, 15).addBox(-4.0F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(84, 15).addBox(3.0F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(50, 15).addBox(-1.5F, 0.0F, -9.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(72, 25).addBox(-1.0F, -0.5F, -9.2F, 2.0F, 1.0F, 1.0F)
				.texOffs(8, 25).addBox(-3.0F, -3.5F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(0, 25).addBox(-3.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 25).addBox(2.9F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(28, 25).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(66, 25).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -3.0F, -2.0F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(66, 25).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -3.0F, -2.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(64, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(92, 15).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(54, 25).addBox(-1.3F, 7.0F, -1.8F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.1F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(64, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(92, 15).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(54, 25).addBox(-1.3F, 7.0F, -1.8F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.1F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(64, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(92, 15).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(54, 25).addBox(-1.3F, 7.0F, -1.8F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.1F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(64, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(92, 15).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(54, 25).addBox(-1.3F, 7.0F, -1.8F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.1F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
