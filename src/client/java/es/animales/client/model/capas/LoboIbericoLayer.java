package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboIbericoLayer {
	private LoboIbericoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-3.0F, -3.0F, -8.0F, 6.0F, 7.0F, 7.0F)
				.texOffs(62, 0).addBox(-2.5F, -2.8F, -1.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(0, 16).addBox(-3.0F, -3.0F, 5.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(0, 0).addBox(-1.5F, -3.8F, -7.0F, 3.0F, 1.0F, 15.0F)
				.texOffs(84, 0).addBox(-3.7F, -4.3F, -9.5F, 7.0F, 8.0F, 4.0F)
				.texOffs(28, 26).addBox(-2.5F, 3.0F, -9.2F, 5.0F, 2.0F, 3.0F)
				.texOffs(52, 16).addBox(-3.5F, -1.0F, 4.5F, 1.0F, 5.0F, 4.0F)
				.texOffs(52, 16).addBox(2.5F, -1.0F, 4.5F, 1.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(62, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(20, 16).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(16, 26).addBox(-1.5F, 9.0F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(102, 16).addBox(-4.0F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(102, 16).addBox(3.0F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F)
				.texOffs(74, 16).addBox(-1.5F, -0.5F, -10.0F, 3.0F, 2.0F, 5.0F)
				.texOffs(64, 26).addBox(-1.0F, -0.8F, -10.3F, 2.0F, 1.0F, 1.0F)
				.texOffs(36, 16).addBox(-2.0F, -2.5F, -0.5F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.5F, 0.0F, -4.8F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(44, 26).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -3.0F, -1.5F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(44, 26).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -3.0F, -1.5F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(110, 16).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(52, 26).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(110, 16).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(52, 26).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(118, 16).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(52, 26).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(90, 16).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(118, 16).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(52, 26).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.2F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
