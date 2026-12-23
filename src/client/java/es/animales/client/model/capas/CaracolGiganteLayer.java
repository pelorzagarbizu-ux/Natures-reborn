package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CaracolGiganteLayer {
	private CaracolGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 15).addBox(-1.95F, -1.25F, -4.75F, 4.0F, 3.0F, 8.0F)
				.texOffs(0, 15).addBox(-2.375F, 0.5F, -5.5F, 5.0F, 1.5F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-1.7F, -1.6F, -3.0F, 3.5F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(23, 37).addBox(-0.375F, -3.0F, -0.35F, 1.0F, 3.0F, 1.0F)
				.texOffs(31, 37).addBox(-0.625F, -3.9F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.95F, -1.4F, -2.0F, 0.3142F, 0.0F, -0.2094F));
		PartDefinition p4 = p2.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(27, 37).addBox(-0.375F, -3.0F, -0.35F, 1.0F, 3.0F, 1.0F)
				.texOffs(35, 37).addBox(-0.625F, -3.9F, -0.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.95F, -1.4F, -2.0F, 0.3142F, 0.0F, 0.2094F));
		PartDefinition p5 = p2.addOrReplaceChild("right_palp", CubeListBuilder.create()
				.texOffs(39, 37).addBox(-0.25F, -1.2F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-0.8F, 0.6F, -2.7F, -0.8727F, 0.0F, -0.1745F));
		PartDefinition p6 = p2.addOrReplaceChild("left_palp", CubeListBuilder.create()
				.texOffs(41, 37).addBox(-0.25F, -1.2F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.8F, 0.6F, -2.7F, -0.8727F, 0.0F, 0.1745F));
		PartDefinition p7 = p1.addOrReplaceChild("shell", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-2.375F, -6.75F, 0.0F, 5.0F, 7.0F, 7.0F)
				.texOffs(0, 0).addBox(-2.05F, -5.9F, -0.9F, 4.0F, 6.0F, 8.5F)
				.texOffs(37, 27).addBox(-1.8F, -7.5F, 1.1F, 3.5F, 1.0F, 4.5F)
				.texOffs(0, 27).addBox(-3.0F, -5.4F, 0.9F, 6.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.625F, -0.9F, -0.2F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(13, 37).addBox(-1.0F, -0.4F, -0.2F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.3F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
