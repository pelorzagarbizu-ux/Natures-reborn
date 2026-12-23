package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrangutanLayer {
	private OrangutanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.25F, -6.75F, -7.5F, 10.5F, 12.0F, 7.5F)
				.texOffs(36, 0).addBox(-4.75F, -5.5F, -0.5F, 9.5F, 10.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.5F, 2.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-3.25F, -4.75F, -4.75F, 6.5F, 8.0F, 6.0F)
				.texOffs(68, 33).addBox(-2.25F, -5.75F, -3.75F, 4.5F, 1.5F, 4.5F)
				.texOffs(66, 20).addBox(-5.125F, -3.0F, -4.25F, 2.0F, 7.0F, 1.5F)
				.texOffs(73, 20).addBox(2.875F, -3.0F, -4.25F, 2.0F, 7.0F, 1.5F)
				.texOffs(30, 33).addBox(-2.25F, 0.25F, -6.75F, 4.5F, 4.0F, 2.5F)
				.texOffs(86, 33).addBox(-1.5F, 3.75F, -5.75F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(67, 0).addBox(-2.125F, -1.75F, -2.25F, 4.0F, 10.0F, 4.5F),
			PartPose.offsetAndRotation(-5.8F, 6.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 8.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 3.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 7.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-2.125F, -1.75F, -2.25F, 4.0F, 10.0F, 4.5F),
			PartPose.offsetAndRotation(5.8F, 6.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 8.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(15, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 3.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 7.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-2.0F, -2.0F, -2.25F, 4.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(-2.9F, 16.0F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 33).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(80, 20).addBox(-1.75F, 0.0F, -2.4F, 3.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(49, 20).addBox(-2.0F, -2.0F, -2.25F, 4.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(2.9F, 16.0F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 33).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(97, 20).addBox(-1.75F, 0.0F, -2.4F, 3.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
