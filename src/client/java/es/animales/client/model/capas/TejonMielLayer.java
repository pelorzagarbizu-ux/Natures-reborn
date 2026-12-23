package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TejonMielLayer {
	private TejonMielLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.125F, -3.0F, -6.5F, 6.0F, 6.0F, 7.0F)
				.texOffs(0, 0).addBox(-3.375F, -3.25F, 0.0F, 7.0F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-1.05F, -1.0F, -0.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 6.75F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-0.95F, -0.9F, -0.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.625F, -2.6F, -4.0F, 5.0F, 5.0F, 4.5F)
				.texOffs(35, 23).addBox(-1.625F, -0.4F, -6.0F, 3.0F, 2.5F, 2.5F)
				.texOffs(22, 35).addBox(-3.05F, -0.75F, -1.75F, 0.5F, 1.0F, 1.0F)
				.texOffs(25, 35).addBox(2.375F, -0.75F, -1.75F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(42, 30).addBox(-1.375F, 0.4F, -2.4F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(45, 13).addBox(-1.3F, -1.75F, -1.25F, 2.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(-2.3F, 19.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 30).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 23).addBox(-1.3F, 0.0F, -2.25F, 2.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.3F, -1.75F, -1.25F, 2.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(2.3F, 19.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 30).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(23, 23).addBox(-1.3F, 0.0F, -2.25F, 2.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(19, 13).addBox(-1.4F, -2.0F, -1.75F, 3.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(-2.3F, 19.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 30).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-1.2F, 0.0F, -1.85F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(32, 13).addBox(-1.4F, -2.0F, -1.75F, 3.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(2.3F, 19.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 30).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 35).addBox(-1.2F, 0.0F, -1.85F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
