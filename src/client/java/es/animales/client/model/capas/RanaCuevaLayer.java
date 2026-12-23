package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RanaCuevaLayer {
	private RanaCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.35F, -1.9F, -2.75F, 4.5F, 4.0F, 3.5F)
				.texOffs(34, 0).addBox(-2.125F, -1.9F, 0.25F, 4.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-2.5F, -1.6F, -3.1F, 5.0F, 3.0F, 4.0F)
				.texOffs(26, 15).addBox(-2.65F, -2.75F, -2.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 15).addBox(0.55F, -2.75F, -2.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, -2.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.3F, -0.05F, -2.6F, 4.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("throat", CubeListBuilder.create()
				.texOffs(15, 15).addBox(-1.625F, -0.75F, -1.6F, 3.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-0.95F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.9F, 20.75F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 15).addBox(-1.1F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.8F, 0.0F, -1.3F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 15).addBox(-0.35F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.9F, 20.75F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(58, 15).addBox(0.1F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 19).addBox(-0.2F, 0.0F, -1.3F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-1.45F, -1.1F, -2.75F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(-2.0F, 20.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 8).addBox(-1.775F, -1.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 8).addBox(-2.375F, 0.0F, -3.1F, 2.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-0.45F, -1.1F, -2.75F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(2.0F, 20.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 8).addBox(0.025F, -1.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(44, 8).addBox(0.125F, 0.0F, -3.1F, 2.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
