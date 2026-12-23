package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ManatiLayer {
	private ManatiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -7.0F, 13.0F, 12.0F, 9.0F)
				.texOffs(44, 0).addBox(-6.0F, -5.5F, 1.5F, 12.0F, 11.5F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 16.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-4.375F, -4.0F, -4.25F, 9.0F, 8.0F, 5.0F)
				.texOffs(51, 21).addBox(-3.5F, -1.75F, -7.25F, 7.0F, 5.0F, 4.0F)
				.texOffs(37, 34).addBox(-3.45F, 1.5F, -7.75F, 3.0F, 2.5F, 3.0F)
				.texOffs(49, 34).addBox(0.35F, 1.5F, -7.75F, 3.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(19, 34).addBox(-2.5F, 0.0F, -3.75F, 5.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.9F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-4.5F, -3.75F, -1.0F, 9.0F, 7.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.25F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-3.25F, -2.0F, -0.5F, 6.5F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.25F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(61, 34).addBox(-4.25F, -0.9F, -0.5F, 8.5F, 2.0F, 2.5F)
				.texOffs(73, 21).addBox(-5.25F, -0.8F, 1.75F, 10.5F, 1.5F, 4.5F)
				.texOffs(103, 34).addBox(-3.75F, -0.7F, 6.0F, 7.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(103, 21).addBox(-5.5F, -0.875F, 0.0F, 5.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-5.75F, 3.0F, -4.5F, 0.0F, 0.1745F, -0.733F));
		PartDefinition p8 = p7.addOrReplaceChild("right_fin_tip", CubeListBuilder.create()
				.texOffs(83, 34).addBox(-2.25F, -0.7F, 0.0F, 2.0F, 1.5F, 3.0F)
				.texOffs(122, 34).addBox(-2.6F, -0.95F, 0.3F, 1.0F, 0.5F, 1.0F)
				.texOffs(0, 40).addBox(-2.6F, -0.95F, 1.35F, 1.0F, 0.5F, 1.0F)
				.texOffs(4, 40).addBox(-2.6F, -0.95F, 2.4F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(-5.1F, 0.0F, 0.375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 34).addBox(0.0F, -0.875F, 0.0F, 5.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(5.75F, 3.0F, -4.5F, 0.0F, -0.1745F, 0.733F));
		PartDefinition p10 = p9.addOrReplaceChild("left_fin_tip", CubeListBuilder.create()
				.texOffs(93, 34).addBox(0.0F, -0.7F, 0.0F, 2.0F, 1.5F, 3.0F)
				.texOffs(8, 40).addBox(1.6F, -0.95F, 0.3F, 1.0F, 0.5F, 1.0F)
				.texOffs(12, 40).addBox(1.6F, -0.95F, 1.35F, 1.0F, 0.5F, 1.0F)
				.texOffs(16, 40).addBox(1.6F, -0.95F, 2.4F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(5.1F, 0.0F, 0.375F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
