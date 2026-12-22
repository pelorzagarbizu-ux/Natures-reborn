package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JaguarLayer {
	private JaguarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -8.0F, 9.0F, 10.0F, 7.0F)
				.texOffs(60, 0).addBox(-4.0F, -4.5F, -1.0F, 8.0F, 9.0F, 4.0F)
				.texOffs(32, 0).addBox(-4.2F, -4.8F, 3.0F, 8.0F, 9.0F, 6.0F)
				.texOffs(0, 29).addBox(-4.0F, 2.0F, -2.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(0, 37).addBox(-3.5F, -6.0F, -8.0F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(82, 17).addBox(-3.5F, -4.5F, -10.5F, 7.0F, 6.0F, 3.0F)
				.texOffs(86, 29).addBox(-3.0F, -6.0F, -7.0F, 6.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 29).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, -0.6632F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(44, 37).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-4.0F, -4.5F, -5.0F, 8.0F, 7.0F, 5.0F)
				.texOffs(60, 29).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 3.0F, 4.0F)
				.texOffs(92, 37).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 2.0F, 3.0F)
				.texOffs(8, 43).addBox(-3.0F, 1.0F, -7.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(24, 43).addBox(-1.5F, -1.5F, -6.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(72, 37).addBox(-3.0F, -5.0F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(56, 37).addBox(-4.4F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(56, 37).addBox(3.4F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(58, 17).addBox(-5.0F, -3.5F, -2.0F, 10.0F, 7.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(64, 37).addBox(-5.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(64, 37).addBox(3.4F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(108, 37).addBox(-2.0F, 0.0F, -2.8F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.5F, -1.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.5F, -1.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(42, 17).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(24, 37).addBox(-2.5F, 9.5F, -3.0F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.9F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(42, 17).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(24, 37).addBox(-2.5F, 9.5F, -3.0F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.9F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.5F, -0.5F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(44, 29).addBox(-2.0F, 5.5F, -1.5F, 4.0F, 4.0F, 4.0F)
				.texOffs(24, 37).addBox(-2.5F, 9.5F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.9F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.5F, -0.5F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(44, 29).addBox(-2.0F, 5.5F, -1.5F, 4.0F, 4.0F, 4.0F)
				.texOffs(24, 37).addBox(-2.5F, 9.5F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.9F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
