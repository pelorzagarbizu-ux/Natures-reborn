package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class YakLayer {
	private YakLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-5.75F, -6.5F, -9.0F, 11.5F, 11.5F, 9.0F)
				.texOffs(0, 0).addBox(-5.5F, -5.75F, -0.25F, 11.0F, 10.5F, 10.0F)
				.texOffs(64, 38).addBox(-3.75F, -8.0F, -8.0F, 7.5F, 2.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(83, 0).addBox(-6.25F, 2.5F, -8.5F, 12.5F, 8.0F, 9.0F)
				.texOffs(0, 21).addBox(-6.0F, 2.75F, 0.0F, 12.0F, 7.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 59).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(18, 38).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 9.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.75F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("bags", CubeListBuilder.create()
				.texOffs(67, 21).addBox(-8.25F, -3.5F, 1.0F, 2.5F, 6.5F, 6.5F)
				.texOffs(85, 21).addBox(5.75F, -3.5F, 1.0F, 2.5F, 6.5F, 6.5F)
				.texOffs(60, 59).addBox(-5.8F, -6.3F, 3.25F, 11.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-3.25F, -3.75F, -5.25F, 6.5F, 7.5F, 6.0F)
				.texOffs(95, 38).addBox(-2.375F, -0.75F, -9.25F, 5.0F, 4.5F, 5.0F)
				.texOffs(36, 50).addBox(-2.75F, -5.0F, -4.75F, 5.5F, 2.5F, 4.5F)
				.texOffs(56, 50).addBox(-2.0F, 3.25F, -5.0F, 4.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -9.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(48, 59).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -1.2F, -0.6F, 0.0F, 0.0F, -1.8151F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 59).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -1.2F, -0.6F, 0.0F, 0.0F, 1.8151F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(24, 59).addBox(-0.875F, -3.75F, -0.9F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-2.8F, -3.5F, -2.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(40, 59).addBox(-0.625F, -5.0F, -0.6F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1396F, 0.0F, 1.3963F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(32, 59).addBox(-0.875F, -3.75F, -0.9F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(2.8F, -3.5F, -2.0F, 0.0F, 0.0F, 1.3614F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(44, 59).addBox(-0.625F, -5.0F, -0.6F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1396F, 0.0F, -1.3963F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(-3.4F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(115, 38).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(72, 50).addBox(-1.875F, 0.0F, -1.9F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(47, 38).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(3.4F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 50).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(88, 50).addBox(-1.875F, 0.0F, -1.9F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(103, 21).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 6.5F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.2F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 50).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(104, 50).addBox(-1.875F, 0.0F, -1.85F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 6.5F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.2F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 50).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 59).addBox(-1.875F, 0.0F, -1.85F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
