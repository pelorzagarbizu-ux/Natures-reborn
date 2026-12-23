package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PelicanoLayer {
	private PelicanoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-3.375F, -3.0F, -5.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(88, 0).addBox(-4.0F, -3.5F, -2.0F, 8.0F, 8.0F, 6.0F)
				.texOffs(62, 16).addBox(-3.0F, -2.75F, 3.75F, 6.0F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 15.75F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(10, 27).addBox(-2.125F, -0.75F, -0.5F, 4.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 6.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.5F, 10.5F),
			PartPose.offsetAndRotation(-3.9F, -3.4F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(23, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.5F, 10.5F),
			PartPose.offsetAndRotation(3.9F, -3.4F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(67, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(110, 16).addBox(-1.625F, -4.0F, -1.6F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 13.5F, -4.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.3F, -4.0F, -1.25F, 2.5F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -3.75F, 0.0F, -0.6632F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(79, 16).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(22, 16).addBox(-1.0F, -1.25F, -10.0F, 2.0F, 1.0F, 8.0F)
				.texOffs(68, 27).addBox(-0.75F, -2.5F, 1.5F, 1.5F, 1.5F, 2.5F)
				.texOffs(76, 27).addBox(-0.625F, -3.6F, 0.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.75F, 0.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(42, 16).addBox(-0.875F, 0.0F, -7.75F, 2.0F, 0.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("pouch", CubeListBuilder.create()
				.texOffs(95, 16).addBox(-0.8F, 0.0F, -6.4F, 1.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.4F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(24, 27).addBox(-1.125F, -0.5F, -1.2F, 2.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(-1.9F, 19.75F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(84, 27).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 27).addBox(-1.625F, -0.15F, -2.15F, 3.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(33, 27).addBox(-1.125F, -0.5F, -1.2F, 2.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(1.9F, 19.75F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(88, 27).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 27).addBox(-1.625F, -0.15F, -2.15F, 3.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 2.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
