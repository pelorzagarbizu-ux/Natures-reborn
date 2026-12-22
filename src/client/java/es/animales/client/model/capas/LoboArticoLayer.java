package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboArticoLayer {
	private LoboArticoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-3.75F, -3.75F, -7.0F, 7.5F, 7.5F, 7.0F)
				.texOffs(85, 0).addBox(-3.5F, -3.4F, 0.0F, 7.0F, 6.5F, 5.5F)
				.texOffs(0, 15).addBox(-3.5F, -3.75F, 5.0F, 7.0F, 7.0F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(0, 0).addBox(-4.75F, -5.0F, -9.75F, 9.5F, 9.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(57, 27).addBox(-1.25F, -0.5F, -1.25F, 2.5F, 3.5F, 2.5F)
				.texOffs(23, 15).addBox(-1.75F, 2.5F, -1.75F, 3.5F, 8.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(59, 0).addBox(-3.75F, -4.0F, -4.5F, 7.5F, 6.5F, 5.5F)
				.texOffs(107, 15).addBox(-4.875F, -1.0F, -3.0F, 2.0F, 4.5F, 3.5F)
				.texOffs(0, 27).addBox(3.125F, -1.0F, -3.0F, 2.0F, 4.5F, 3.5F)
				.texOffs(91, 15).addBox(-1.625F, -0.5F, -8.75F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(43, 27).addBox(-1.25F, -0.75F, -3.25F, 2.5F, 1.0F, 4.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(119, 27).addBox(-1.25F, -1.75F, -0.5F, 2.5F, 2.0F, 1.0F)
				.texOffs(7, 35).addBox(-0.75F, -2.5F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -3.7F, -1.6F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-1.25F, -1.75F, -0.5F, 2.5F, 2.0F, 1.0F)
				.texOffs(12, 35).addBox(-0.75F, -2.5F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -3.7F, -1.6F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(65, 15).addBox(-1.625F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(-2.2F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(11, 27).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(67, 27).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(78, 15).addBox(-1.625F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(2.2F, 16.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(19, 27).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(80, 27).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(37, 15).addBox(-1.625F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-2.1F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 27).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(93, 27).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(51, 15).addBox(-1.625F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(2.1F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 27).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(106, 27).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
