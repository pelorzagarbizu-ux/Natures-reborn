package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AbubillaLayer {
	private AbubillaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(15, 11).addBox(-1.7F, -1.75F, -3.0F, 3.5F, 3.5F, 3.0F)
				.texOffs(0, 11).addBox(-1.875F, -1.9F, -0.4F, 4.0F, 4.0F, 3.5F)
				.texOffs(12, 19).addBox(-1.375F, -1.4F, 2.75F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(41, 11).addBox(-1.2F, -0.4F, -0.3F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 3.75F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.7F, 0.0F, 0.0F, 0.5F, 4.0F, 6.5F, new CubeDeformation(0.18F)),
			PartPose.offsetAndRotation(-1.9F, -1.9F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(14, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 4.0F, 6.5F),
			PartPose.offsetAndRotation(1.9F, -1.9F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(41, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 11).addBox(-1.45F, -2.6F, -2.1F, 3.0F, 3.0F, 3.5F)
				.texOffs(33, 19).addBox(-1.3F, 0.1F, -1.5F, 2.5F, 1.5F, 2.5F)
				.texOffs(43, 19).addBox(-0.45F, -1.25F, -4.6F, 1.0F, 1.0F, 3.0F)
				.texOffs(19, 25).addBox(-0.325F, -1.0F, -6.9F, 0.5F, 0.5F, 2.5F)
				.texOffs(29, 25).addBox(-0.25F, -0.75F, -8.0F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.9F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("crest0", CubeListBuilder.create()
				.texOffs(21, 19).addBox(-0.35F, -3.32F, -0.45F, 0.5F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -1.5F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("crest1", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-0.34F, -3.6F, -0.45F, 0.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -0.88F, -0.9599F, 0.0F, 0.0F));
		PartDefinition p10 = p7.addOrReplaceChild("crest2", CubeListBuilder.create()
				.texOffs(27, 19).addBox(-0.33F, -3.32F, -0.45F, 0.5F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -0.26F, -1.117F, 0.0F, 0.0F));
		PartDefinition p11 = p7.addOrReplaceChild("crest3", CubeListBuilder.create()
				.texOffs(30, 19).addBox(-0.32F, -3.04F, -0.45F, 0.5F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.36F, -1.2741F, 0.0F, 0.0F));
		PartDefinition p12 = p7.addOrReplaceChild("crest4", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-0.31F, -2.76F, -0.45F, 0.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.98F, -1.4312F, 0.0F, 0.0F));
		PartDefinition p13 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.275F, -0.05F, -5.5F, 0.5F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(51, 19).addBox(-0.7F, -0.5F, -0.8F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-0.95F, 20.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(25, 25).addBox(-0.35F, -1.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(3, 25).addBox(-0.75F, 0.0F, -1.35F, 1.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(57, 19).addBox(-0.7F, -0.5F, -0.8F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.95F, 20.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(27, 25).addBox(-0.35F, -1.0F, -0.25F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 25).addBox(-0.75F, 0.0F, -1.35F, 1.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
