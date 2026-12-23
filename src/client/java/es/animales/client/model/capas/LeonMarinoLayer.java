package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeonMarinoLayer {
	private LeonMarinoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.875F, -4.0F, -5.5F, 8.0F, 8.0F, 5.5F)
				.texOffs(54, 0).addBox(-4.0F, -3.0F, -0.5F, 8.0F, 8.5F, 5.0F)
				.texOffs(27, 0).addBox(-3.375F, -1.0F, 4.25F, 7.0F, 7.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(58, 23).addBox(-0.75F, -0.6F, -0.5F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 10.5F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(80, 0).addBox(-3.375F, -3.25F, -3.75F, 7.0F, 7.0F, 5.5F)
				.texOffs(0, 14).addBox(-2.7F, -6.0F, -3.5F, 5.5F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 14.5F, -4.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(105, 0).addBox(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 4.5F)
				.texOffs(29, 23).addBox(-1.55F, -0.25F, -5.5F, 3.0F, 2.5F, 2.5F)
				.texOffs(71, 23).addBox(1.025F, 0.2F, -5.0F, 2.0F, 0.0F, 0.0F)
				.texOffs(75, 23).addBox(1.025F, 0.8F, -5.0F, 2.0F, 0.0F, 0.0F)
				.texOffs(79, 23).addBox(-2.775F, 0.2F, -5.0F, 2.0F, 0.0F, 0.0F)
				.texOffs(83, 23).addBox(-2.775F, 0.8F, -5.0F, 2.0F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -5.5F, -2.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(65, 23).addBox(-0.3F, -0.2F, 0.0F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -0.6F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(68, 23).addBox(-0.3F, -0.2F, 0.0F, 0.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -0.6F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(16, 23).addBox(-1.3F, -0.05F, -4.25F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 14).addBox(-1.55F, -2.0F, -1.75F, 2.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(-3.5F, 17.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 14).addBox(-1.8F, -1.0F, -1.5F, 1.5F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(112, 14).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(31, 14).addBox(-0.55F, -2.0F, -1.75F, 2.0F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(3.5F, 17.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(51, 14).addBox(0.2F, -1.0F, -1.5F, 1.5F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 23).addBox(0.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(92, 14).addBox(-1.25F, -1.5F, -1.5F, 2.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(-2.75F, 20.75F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.375F, -1.0F, -1.25F, 2.0F, 2.5F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(60, 14).addBox(-2.75F, 0.0F, -3.4F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(102, 14).addBox(-0.85F, -1.5F, -1.5F, 2.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(2.75F, 20.75F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(49, 23).addBox(-0.375F, -1.0F, -1.25F, 2.0F, 2.5F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(76, 14).addBox(-0.25F, 0.0F, -3.4F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
