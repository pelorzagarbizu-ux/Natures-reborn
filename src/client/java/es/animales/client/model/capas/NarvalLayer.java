package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NarvalLayer {
	private NarvalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.25F, -4.75F, -6.75F, 10.5F, 10.0F, 8.0F)
				.texOffs(37, 0).addBox(-4.625F, -4.35F, 1.25F, 9.0F, 9.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 17.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-4.375F, -3.75F, -5.0F, 9.0F, 8.0F, 6.0F)
				.texOffs(74, 18).addBox(-3.375F, -3.1F, -6.75F, 7.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tusk", CubeListBuilder.create()
				.texOffs(20, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.0F)
				.texOffs(40, 18).addBox(-0.625F, -0.65F, -15.25F, 1.0F, 1.0F, 7.5F)
				.texOffs(92, 18).addBox(-0.375F, -0.4F, -20.5F, 1.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(-1.0F, 1.0F, -6.4F, -0.0524F, 0.0262F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(105, 18).addBox(-2.5F, -0.25F, -4.4F, 5.0F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.5F, -0.6F, -3.0F, 1.0F, 1.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(98, 0).addBox(-3.5F, -3.375F, -1.0F, 7.0F, 7.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.125F, -2.25F, -0.5F, 4.0F, 4.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_fluke", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-6.25F, -0.5F, 0.0F, 7.0F, 1.0F, 4.0F)
				.texOffs(80, 29).addBox(-7.35F, -0.4F, 1.8F, 3.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("left_fluke", CubeListBuilder.create()
				.texOffs(22, 29).addBox(-0.5F, -0.53F, 0.0F, 7.0F, 1.0F, 4.0F)
				.texOffs(93, 29).addBox(3.7125F, -0.4F, 1.8F, 3.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(44, 29).addBox(-5.25F, -0.5F, 0.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.75F, 3.1F, -4.75F, 0.0F, 0.3491F, -0.4538F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(62, 29).addBox(0.0F, -0.5F, 0.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.75F, 3.1F, -4.75F, 0.0F, -0.3491F, 0.4538F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
