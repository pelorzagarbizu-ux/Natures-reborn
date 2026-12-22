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
				.texOffs(0, 0).addBox(-3.25F, -3.25F, -7.0F, 6.5F, 7.0F, 7.0F)
				.texOffs(78, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 5.5F)
				.texOffs(101, 0).addBox(-3.0F, -3.25F, 5.0F, 6.0F, 6.5F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(27, 0).addBox(-4.0F, -4.25F, -9.75F, 8.0F, 8.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 3.5F, 2.0F)
				.texOffs(0, 14).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(53, 0).addBox(-3.5F, -3.5F, -4.5F, 7.0F, 6.0F, 5.5F)
				.texOffs(82, 14).addBox(-4.5F, -0.5F, -3.0F, 1.5F, 3.5F, 3.0F)
				.texOffs(91, 14).addBox(3.0F, -0.5F, -3.0F, 1.5F, 3.5F, 3.0F)
				.texOffs(66, 14).addBox(-1.5F, -0.5F, -9.0F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(8, 25).addBox(-1.25F, 0.25F, -3.5F, 2.5F, 1.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(74, 25).addBox(-1.25F, -2.25F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(88, 25).addBox(-0.75F, -3.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -3.2F, -1.5F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(81, 25).addBox(-1.25F, -2.25F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(93, 25).addBox(-0.75F, -3.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -3.2F, -1.5F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F)
				.texOffs(100, 14).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(30, 25).addBox(-1.25F, 7.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 15.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(53, 14).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F)
				.texOffs(108, 14).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(41, 25).addBox(-1.25F, 7.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 15.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(12, 14).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F)
				.texOffs(116, 14).addBox(-1.0F, 2.5F, -0.25F, 2.0F, 5.0F, 2.0F)
				.texOffs(52, 25).addBox(-1.25F, 7.0F, -1.0F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 15.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(26, 14).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F)
				.texOffs(0, 25).addBox(-1.0F, 2.5F, -0.25F, 2.0F, 5.0F, 2.0F)
				.texOffs(63, 25).addBox(-1.25F, 7.0F, -1.0F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 15.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
