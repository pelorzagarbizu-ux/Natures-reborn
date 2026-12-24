package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CachaloteLayer {
	private CachaloteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(62, 0).addBox(-7.25F, -8.0F, -11.0F, 14.5F, 15.5F, 11.5F)
				.texOffs(0, 31).addBox(-6.25F, -7.0F, 0.25F, 12.5F, 13.5F, 9.5F)
				.texOffs(19, 77).addBox(-0.8F, -6.6F, 4.5F, 1.5F, 2.0F, 2.0F)
				.texOffs(26, 77).addBox(-0.8F, -6.25F, 6.9F, 1.5F, 2.0F, 2.0F)
				.texOffs(33, 77).addBox(-0.8F, -5.9F, 9.3F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7.0F, -8.0F, -16.0F, 14.0F, 14.0F, 17.0F)
				.texOffs(84, 31).addBox(-6.125F, -7.25F, -18.5F, 12.0F, 12.0F, 3.0F)
				.texOffs(0, 77).addBox(-3.75F, -8.75F, -16.5F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, -10.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 69).addBox(-3.0F, -0.1F, -5.0F, 6.0F, 2.5F, 5.5F)
				.texOffs(29, 54).addBox(-1.7F, 0.0F, -15.0F, 3.5F, 2.0F, 10.5F)
				.texOffs(40, 77).addBox(-1.4F, -1.0F, -14.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(42, 77).addBox(-1.4F, -1.0F, -12.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(44, 77).addBox(-1.4F, -1.0F, -10.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(46, 77).addBox(-1.4F, -1.0F, -8.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(48, 77).addBox(-1.4F, -1.0F, -6.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(50, 77).addBox(-1.4F, -1.0F, -4.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(52, 77).addBox(0.8F, -1.0F, -14.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(54, 77).addBox(0.8F, -1.0F, -12.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(56, 77).addBox(0.8F, -1.0F, -10.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(58, 77).addBox(0.8F, -1.0F, -8.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(60, 77).addBox(0.8F, -1.0F, -6.0F, 0.5F, 1.0F, 0.5F)
				.texOffs(62, 77).addBox(0.8F, -1.0F, -4.0F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 5.75F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(23, 69).addBox(-1.125F, -2.25F, -2.0F, 2.0F, 3.0F, 5.0F)
				.texOffs(11, 77).addBox(-0.8F, -3.0F, 0.0F, 1.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -6.75F, 2.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 31).addBox(-4.5F, -4.5F, -1.0F, 9.0F, 9.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 54).addBox(-2.75F, -3.0F, -0.5F, 5.5F, 6.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_fluke", CubeListBuilder.create()
				.texOffs(57, 54).addBox(-10.5F, -0.75F, 0.0F, 11.0F, 1.5F, 6.0F)
				.texOffs(83, 69).addBox(-11.6F, -0.6F, 2.7F, 5.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.4538F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("left_fluke", CubeListBuilder.create()
				.texOffs(91, 54).addBox(-0.5F, -0.78F, 0.0F, 11.0F, 1.5F, 6.0F)
				.texOffs(102, 69).addBox(6.05F, -0.6F, 2.7F, 5.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4538F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(37, 69).addBox(-6.5F, -0.8F, 0.0F, 6.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(-6.75F, 4.75F, -7.5F, 0.0F, 0.384F, -0.4887F));
		PartDefinition p11 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(60, 69).addBox(0.0F, -0.8F, 0.0F, 6.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(6.75F, 4.75F, -7.5F, 0.0F, -0.384F, 0.4887F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
