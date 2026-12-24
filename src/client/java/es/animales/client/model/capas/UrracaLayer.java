package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class UrracaLayer {
	private UrracaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(17, 11).addBox(-2.0F, -2.1F, -3.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(0, 11).addBox(-2.2F, -2.25F, -0.9F, 4.5F, 4.5F, 4.0F)
				.texOffs(29, 20).addBox(-1.55F, -1.6F, 2.5F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.25F, 0.0F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-1.2F, -0.4F, -0.5F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(15, 20).addBox(-1.0F, -0.3F, -0.25F, 2.0F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.7F, 0.0F, 0.0F, 0.5F, 3.5F, 7.0F, new CubeDeformation(0.18F)),
			PartPose.offsetAndRotation(-2.2F, -2.1F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p6 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(15, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 3.5F, 7.0F),
			PartPose.offsetAndRotation(2.2F, -2.1F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p8 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(45, 11).addBox(-1.45F, -2.25F, -1.4F, 3.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 15.6F, -2.75F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(31, 11).addBox(-1.7F, -2.75F, -1.9F, 3.5F, 3.0F, 3.5F)
				.texOffs(0, 26).addBox(-0.75F, -1.5F, -4.0F, 1.5F, 1.0F, 2.5F)
				.texOffs(33, 26).addBox(-0.5F, -1.25F, -4.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.9F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(26, 26).addBox(-0.6F, -0.05F, -2.5F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -0.35F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("loot", CubeListBuilder.create()
				.texOffs(37, 26).addBox(-0.7F, -0.6F, -0.6F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -4.6F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(39, 20).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(-1.2F, 19.0F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(55, 20).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(8, 26).addBox(-0.95F, 0.0F, -1.7F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(47, 20).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(1.2F, 19.0F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(59, 20).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(17, 26).addBox(-0.95F, 0.0F, -1.7F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
