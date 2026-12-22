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
				.texOffs(34, 0).addBox(-4.2F, -4.0F, -8.0F, 8.0F, 8.0F, 7.0F)
				.texOffs(64, 0).addBox(-3.9F, -3.7F, -1.0F, 8.0F, 7.0F, 6.0F)
				.texOffs(0, 16).addBox(-4.1F, -3.9F, 5.0F, 8.0F, 7.0F, 4.0F)
				.texOffs(0, 0).addBox(-5.3F, -5.1F, -9.5F, 11.0F, 10.0F, 6.0F)
				.texOffs(32, 27).addBox(-4.0F, 2.5F, -9.0F, 8.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(80, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(48, 16).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 34).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(92, 0).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 7.0F, 5.0F)
				.texOffs(16, 27).addBox(-4.5F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(24, 27).addBox(3.5F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 27).addBox(-2.0F, 0.0F, -9.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(20, 34).addBox(-1.5F, -0.5F, -9.2F, 3.0F, 1.0F, 1.0F)
				.texOffs(72, 27).addBox(-3.0F, -4.5F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(56, 27).addBox(-4.4F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(56, 27).addBox(3.4F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(24, 16).addBox(-5.0F, -3.0F, -2.0F, 10.0F, 7.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(64, 27).addBox(-5.4F, 0.0F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(64, 27).addBox(3.4F, 0.0F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(108, 27).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(12, 34).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -4.0F, -2.0F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(12, 34).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -4.0F, -2.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(64, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(92, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(92, 27).addBox(-1.8F, 7.0F, -2.3F, 4.0F, 1.0F, 4.0F)
				.texOffs(104, 16).addBox(-2.3F, 6.0F, -3.3F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(64, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(92, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(92, 27).addBox(-1.8F, 7.0F, -2.3F, 4.0F, 1.0F, 4.0F)
				.texOffs(104, 16).addBox(-2.3F, 6.0F, -3.3F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(64, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(92, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(92, 27).addBox(-1.8F, 7.0F, -2.3F, 4.0F, 1.0F, 4.0F)
				.texOffs(104, 16).addBox(-2.3F, 6.0F, -3.3F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(64, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(92, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(92, 27).addBox(-1.8F, 7.0F, -2.3F, 4.0F, 1.0F, 4.0F)
				.texOffs(104, 16).addBox(-2.3F, 6.0F, -3.3F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
