package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoNegroLayer {
	private OsoNegroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-4.75F, -4.75F, -7.5F, 9.5F, 9.5F, 8.0F)
				.texOffs(0, 0).addBox(-5.0F, -5.0F, 0.5F, 10.0F, 10.0F, 8.0F)
				.texOffs(56, 18).addBox(-3.25F, -5.75F, -5.0F, 6.5F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(31, 39).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(71, 0).addBox(-3.75F, -4.0F, -5.5F, 7.5F, 7.0F, 6.5F)
				.texOffs(104, 30).addBox(-1.75F, -0.5F, -9.0F, 3.5F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-1.375F, 0.0F, -3.5F, 3.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(15, 39).addBox(-1.375F, -2.0F, -0.5F, 3.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.6F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(23, 39).addBox(-1.375F, -2.0F, -0.5F, 3.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.6F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 18).addBox(-2.125F, -3.0F, -2.5F, 4.0F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(-2.8F, 15.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(87, 18).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 30).addBox(-2.125F, 0.0F, -3.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(38, 18).addBox(-2.125F, -3.0F, -2.5F, 4.0F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(2.8F, 15.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(103, 18).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 30).addBox(-2.125F, 0.0F, -3.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(99, 0).addBox(-2.25F, -3.5F, -2.75F, 4.5F, 6.5F, 5.5F),
			PartPose.offsetAndRotation(-2.9F, 15.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(68, 30).addBox(-2.125F, 0.0F, -3.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.25F, -3.5F, -2.75F, 4.5F, 6.5F, 5.5F),
			PartPose.offsetAndRotation(2.9F, 15.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 30).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(86, 30).addBox(-2.125F, 0.0F, -3.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
