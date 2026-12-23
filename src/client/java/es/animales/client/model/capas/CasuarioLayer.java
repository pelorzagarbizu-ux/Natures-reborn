package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CasuarioLayer {
	private CasuarioLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-3.5F, -3.5F, -6.0F, 7.0F, 7.5F, 4.5F)
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -2.25F, 9.0F, 10.0F, 6.0F)
				.texOffs(53, 0).addBox(-3.75F, -3.25F, 3.5F, 7.5F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(70, 16).addBox(-2.5F, -1.5F, -0.5F, 5.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.25F, -0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-0.9F, 0.0F, 0.0F, 1.0F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(-4.4F, -2.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(115, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(4.4F, -2.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(54, 16).addBox(-2.0F, -1.75F, -1.75F, 4.0F, 3.0F, 4.0F)
				.texOffs(32, 16).addBox(-1.375F, -5.25F, -1.25F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, -5.25F, 0.384F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("wattle", CubeListBuilder.create()
				.texOffs(27, 25).addBox(-1.15F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(31, 25).addBox(0.25F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.25F, -1.25F, -0.3142F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(44, 16).addBox(-1.2F, -4.75F, -1.1F, 2.5F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -4.75F, 0.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 16).addBox(-2.0F, -2.75F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 25).addBox(-1.0F, -1.0F, -4.75F, 2.0F, 1.0F, 3.0F)
				.texOffs(84, 16).addBox(-0.875F, -5.25F, -1.25F, 2.0F, 3.0F, 3.5F)
				.texOffs(20, 25).addBox(-0.7F, -6.4F, -0.25F, 1.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-0.875F, -0.1F, -2.75F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-1.75F, -0.5F, -1.875F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, 13.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(95, 16).addBox(-1.5F, 0.0F, -2.65F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(89, 0).addBox(-1.75F, -0.5F, -1.875F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.5F, 13.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 16).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(109, 16).addBox(-1.5F, 0.0F, -2.65F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
