package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CastorLayer {
	private CastorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-3.875F, -3.75F, -6.0F, 8.0F, 7.5F, 6.0F)
				.texOffs(0, 0).addBox(-4.5F, -4.75F, -0.5F, 9.0F, 9.0F, 7.0F)
				.texOffs(14, 16).addBox(-3.0F, -5.25F, 0.5F, 6.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(35, 16).addBox(-2.0F, -1.0F, -0.5F, 4.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 6.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-3.25F, -0.25F, 0.0F, 6.5F, 1.0F, 7.5F)
				.texOffs(64, 24).addBox(-2.25F, -0.25F, 7.25F, 4.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-3.375F, -3.25F, -4.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(69, 16).addBox(-3.9F, 0.25F, -3.0F, 1.0F, 2.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(77, 16).addBox(2.9F, 0.25F, -3.0F, 1.0F, 2.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(115, 16).addBox(-2.0F, -0.5F, -5.75F, 4.0F, 3.0F, 2.0F)
				.texOffs(75, 24).addBox(-0.75F, 2.0F, -5.5F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 17.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 24).addBox(-0.75F, -1.25F, -0.5F, 1.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -2.9F, -1.0F, 0.0F, 0.0F, -0.2793F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(59, 24).addBox(-0.75F, -1.25F, -0.5F, 1.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -2.9F, -1.0F, 0.0F, 0.0F, 0.2793F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(49, 16).addBox(-1.25F, -1.5F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-2.5F, 20.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 24).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(59, 16).addBox(-1.25F, -1.5F, -1.25F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(2.5F, 20.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 24).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(43, 24).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(112, 0).addBox(-1.625F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-3.1F, 20.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(85, 16).addBox(-1.75F, 0.0F, -2.5F, 3.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.625F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(3.1F, 20.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 24).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(100, 16).addBox(-1.75F, 0.0F, -2.5F, 3.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
