package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeonLayer {
	private LeonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.0F, -10.0F, 9.0F, 9.0F, 10.0F)
				.texOffs(0, 19).addBox(-4.0F, -3.5F, 0.0F, 8.0F, 8.0F, 7.0F)
				.texOffs(30, 19).addBox(-4.25F, -4.0F, 6.0F, 8.5F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane_body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-5.25F, -5.0F, -11.0F, 10.5F, 10.5F, 5.0F)
				.texOffs(38, 56).addBox(-4.0F, -4.6F, -6.0F, 8.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(47, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 11.5F, -0.9599F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(60, 56).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(87, 19).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 7.0F, 6.0F)
				.texOffs(0, 56).addBox(-2.0F, -0.5F, -8.0F, 4.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(86, 56).addBox(-1.5F, -0.25F, -3.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(69, 0).addBox(-6.0F, -6.0F, -3.0F, 12.0F, 12.0F, 3.5F)
				.texOffs(14, 56).addBox(-4.0F, -6.75F, -2.0F, 8.0F, 1.5F, 4.0F)
				.texOffs(115, 19).addBox(-7.0F, -4.0F, -2.0F, 1.5F, 8.5F, 4.0F)
				.texOffs(0, 34).addBox(5.5F, -4.0F, -2.0F, 1.5F, 8.5F, 4.0F)
				.texOffs(59, 19).addBox(-5.5F, -5.5F, 0.5F, 11.0F, 11.0F, 3.0F)
				.texOffs(24, 47).addBox(-4.0F, 5.5F, -3.5F, 8.0F, 2.5F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(71, 56).addBox(-2.25F, 7.5F, -3.0F, 4.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(100, 56).addBox(-1.25F, -2.0F, -0.5F, 2.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.8F, -3.2F, 0.0F, 0.0F, -0.2443F));
		PartDefinition p9 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(107, 56).addBox(-1.25F, -2.0F, -0.5F, 2.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.8F, -3.2F, 0.0F, 0.0F, 0.2443F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(67, 34).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-2.9F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(99, 34).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(48, 47).addBox(-2.0F, 0.0F, -2.75F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(83, 34).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(2.9F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(111, 34).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(65, 47).addBox(-2.0F, 0.0F, -2.75F, 4.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(11, 34).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 47).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(82, 47).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 2.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(29, 34).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 47).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(99, 47).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 2.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
