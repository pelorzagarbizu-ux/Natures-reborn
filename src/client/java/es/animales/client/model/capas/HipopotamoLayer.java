package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HipopotamoLayer {
	private HipopotamoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-6.5F, -5.5F, -11.5F, 13.0F, 11.0F, 11.5F)
				.texOffs(0, 0).addBox(-7.0F, -6.0F, -0.5F, 14.0F, 12.0F, 12.0F)
				.texOffs(0, 24).addBox(-4.5F, -6.75F, -8.0F, 9.0F, 1.5F, 17.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 64).addBox(-0.625F, -0.5F, -0.5F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 11.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(52, 24).addBox(-4.75F, -4.25F, -7.5F, 9.5F, 8.5F, 8.5F)
				.texOffs(53, 64).addBox(-4.75F, -5.0F, -7.0F, 2.5F, 1.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(64, 64).addBox(2.25F, -5.0F, -7.0F, 2.5F, 1.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(88, 24).addBox(-5.25F, -0.75F, -13.5F, 10.5F, 5.0F, 6.5F, new CubeDeformation(0.03F))
				.texOffs(75, 64).addBox(-4.75F, -1.25F, -13.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(85, 64).addBox(2.75F, -1.25F, -13.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -11.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(92, 43).addBox(-4.5F, 0.0F, -6.25F, 9.0F, 2.0F, 7.5F)
				.texOffs(107, 64).addBox(-3.75F, -1.0F, -6.75F, 1.0F, 2.0F, 1.0F)
				.texOffs(111, 64).addBox(2.75F, -1.0F, -6.75F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(95, 64).addBox(-1.0F, -1.75F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-4.2F, -4.0F, -2.0F, 0.0F, 0.0F, -0.384F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(101, 64).addBox(-1.0F, -1.75F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(4.2F, -4.0F, -2.0F, 0.0F, 0.0F, 0.384F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 43).addBox(-2.75F, -3.0F, -2.75F, 5.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(-4.2F, 17.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 55).addBox(-2.375F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(80, 55).addBox(-2.625F, 0.0F, -3.0F, 5.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(23, 43).addBox(-2.75F, -3.0F, -2.75F, 5.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(4.2F, 17.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 55).addBox(-2.375F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(101, 55).addBox(-2.625F, 0.0F, -3.0F, 5.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(46, 43).addBox(-2.75F, -3.0F, -2.75F, 5.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(-4.4F, 17.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 55).addBox(-2.375F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 64).addBox(-2.625F, 0.0F, -3.0F, 5.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(69, 43).addBox(-2.75F, -3.0F, -2.75F, 5.5F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(4.4F, 17.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(60, 55).addBox(-2.375F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(21, 64).addBox(-2.625F, 0.0F, -3.0F, 5.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
