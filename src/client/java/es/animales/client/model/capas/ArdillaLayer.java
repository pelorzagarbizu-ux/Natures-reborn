package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArdillaLayer {
	private ArdillaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.75F, -2.0F, -3.75F, 3.5F, 4.0F, 4.0F)
				.texOffs(18, 0).addBox(-2.0F, -2.4F, 0.0F, 4.0F, 4.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 9).addBox(-1.375F, -1.4F, -0.25F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.25F, 1.117F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(15, 9).addBox(-1.75F, -1.75F, -0.25F, 3.5F, 3.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.25F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.875F, -1.9F, -0.25F, 4.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.4F, -1.0821F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0F, -2.5F, -3.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(48, 17).addBox(-0.95F, -0.25F, -4.0F, 2.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 17.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(6, 21).addBox(-0.625F, -1.5F, -0.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(14, 21).addBox(-0.3F, -2.75F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-1.35F, -2.25F, -0.8F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 21).addBox(-0.625F, -1.5F, -0.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(16, 21).addBox(-0.3F, -2.75F, -0.25F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(1.35F, -2.25F, -0.8F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.1F, 20.5F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 17).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 17).addBox(-0.6F, 0.0F, -1.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.1F, 20.5F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 17).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.6F, 0.0F, -1.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 9).addBox(-0.9F, -1.5F, -1.6F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-1.45F, 20.25F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 17).addBox(-0.55F, -1.0F, -0.75F, 1.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-0.7F, 0.0F, -2.1F, 1.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(54, 9).addBox(-0.9F, -1.5F, -1.6F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(1.45F, 20.25F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(35, 17).addBox(-0.55F, -1.0F, -0.75F, 1.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(9, 17).addBox(-0.7F, 0.0F, -2.1F, 1.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
