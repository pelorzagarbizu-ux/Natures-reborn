package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FrailecilloLayer {
	private FrailecilloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-2.25F, -2.4F, -3.25F, 4.5F, 5.0F, 3.0F)
				.texOffs(28, 0).addBox(-2.5F, -2.6F, -0.75F, 5.0F, 5.0F, 4.0F)
				.texOffs(50, 10).addBox(-1.875F, -1.75F, 2.75F, 4.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 18.25F, 0.0F, -0.8727F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 23).addBox(-1.375F, -0.5F, -0.25F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 3.75F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(-2.5F, -2.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(15, 10).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(14, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(2.5F, -2.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(25, 10).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-2.0F, -3.75F, -2.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(35, 10).addBox(-2.0F, 0.2F, -1.6F, 4.0F, 1.5F, 3.5F)
				.texOffs(0, 18).addBox(-0.7F, -2.6F, -4.6F, 1.5F, 2.0F, 2.5F)
				.texOffs(26, 23).addBox(-0.55F, -2.1F, -5.4F, 1.0F, 1.5F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(30, 18).addBox(-2.125F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(38, 18).addBox(1.375F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.4F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(46, 18).addBox(-0.6F, -0.1F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(54, 18).addBox(-0.95F, -0.5F, -1.05F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.25F, 20.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 23).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 18).addBox(-1.2F, 0.0F, -1.65F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.95F, -0.5F, -1.05F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.25F, 20.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 23).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 18).addBox(-1.2F, 0.0F, -1.65F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
