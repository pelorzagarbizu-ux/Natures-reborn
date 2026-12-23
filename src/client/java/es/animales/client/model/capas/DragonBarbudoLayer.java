package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class DragonBarbudoLayer {
	private DragonBarbudoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-2.625F, -1.4F, -4.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-3.625F, -1.6F, -1.5F, 7.0F, 4.0F, 4.0F)
				.texOffs(15, 14).addBox(-2.5F, -1.3F, 2.5F, 5.0F, 3.0F, 2.0F)
				.texOffs(22, 0).addBox(-4.725F, 0.4F, -3.25F, 1.0F, 0.5F, 6.5F)
				.texOffs(37, 0).addBox(3.475F, 0.4F, -3.25F, 1.0F, 0.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 8).addBox(-1.5F, -1.1F, -0.3F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(45, 8).addBox(-1.0F, -0.8F, -0.25F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(42, 14).addBox(-0.55F, -0.5F, -0.25F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 8).addBox(-2.375F, -1.6F, -2.75F, 5.0F, 3.0F, 3.0F)
				.texOffs(24, 24).addBox(-1.5F, -0.1F, -4.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(34, 24).addBox(-2.875F, -1.4F, 0.1F, 6.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(29, 14).addBox(-1.625F, 0.1F, -3.25F, 3.0F, 1.0F, 3.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.9F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("beard", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.375F, 0.0F, -1.6F, 5.0F, 2.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-1.995F, -0.77F, -0.84F, 3.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-2.2F, 20.75F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.7F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 19).addBox(-2.15F, 0.0F, -1.72F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(28, 19).addBox(-0.895F, -0.77F, -0.84F, 3.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(2.2F, 20.75F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 24).addBox(0.3F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(37, 19).addBox(0.15F, 0.0F, -1.72F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-2.0625F, -0.825F, -0.9F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, 20.75F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-1.75F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 19).addBox(-2.2F, 0.0F, -1.825F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.9625F, -0.825F, -0.9F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, 20.75F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 24).addBox(0.25F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, 0.075F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 19).addBox(0.1F, 0.0F, -1.825F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
