package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NutriaMarinaLayer {
	private NutriaMarinaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-3.375F, -3.25F, -6.75F, 7.0F, 6.5F, 6.5F)
				.texOffs(0, 0).addBox(-3.75F, -3.5F, -0.5F, 7.5F, 7.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("stone", CubeListBuilder.create()
				.texOffs(10, 32).addBox(-1.625F, -0.5F, -1.4F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, -2.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("clam", CubeListBuilder.create()
				.texOffs(34, 38).addBox(-1.25F, -0.7F, -1.1F, 2.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.4F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.75F, -1.1F, -0.5F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 6.5F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(15, 26).addBox(-1.5F, -0.9F, -0.25F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(34, 32).addBox(-1.125F, -0.75F, -0.25F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-3.125F, -3.25F, -4.5F, 6.0F, 5.5F, 5.0F)
				.texOffs(22, 32).addBox(-2.0F, -0.6F, -6.25F, 4.0F, 2.5F, 2.0F)
				.texOffs(43, 38).addBox(-2.4F, 0.1F, -6.4F, 1.5F, 1.5F, 1.0F)
				.texOffs(48, 38).addBox(0.8F, 0.1F, -6.4F, 1.5F, 1.5F, 1.0F)
				.texOffs(0, 43).addBox(-4.6F, 0.2F, -6.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(6, 43).addBox(-4.6F, 0.8F, -6.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(12, 43).addBox(1.6F, 0.2F, -6.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(18, 43).addBox(1.6F, 0.8F, -6.4F, 3.0F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 17.25F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(53, 38).addBox(-0.55F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -1.5F, -1.4F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p9 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(57, 38).addBox(-0.55F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -1.5F, -1.4F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(52, 26).addBox(-1.2F, -1.5F, -1.1F, 2.5F, 3.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.25F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 32).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 38).addBox(-1.05F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.2F, -1.5F, -1.1F, 2.5F, 3.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.25F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 32).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(25, 38).addBox(-1.05F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(28, 26).addBox(-1.375F, -1.75F, -1.6F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-2.4F, 20.75F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-1.8F, 0.0F, -2.7F, 3.5F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-1.375F, -1.75F, -1.6F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(2.4F, 20.75F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 38).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 15).addBox(-1.8F, 0.0F, -2.7F, 3.5F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
