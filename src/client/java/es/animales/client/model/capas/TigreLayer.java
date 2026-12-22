package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TigreLayer {
	private TigreLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.75F, -5.0F, -11.0F, 9.5F, 10.0F, 9.0F)
				.texOffs(37, 0).addBox(-4.25F, -4.25F, -2.0F, 8.5F, 9.0F, 8.0F)
				.texOffs(0, 19).addBox(-4.5F, -4.75F, 5.5F, 9.0F, 9.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(72, 19).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 10.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 11.0F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(56, 34).addBox(-1.0F, -0.25F, -1.0F, 2.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-4.5F, -4.0F, -6.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(64, 34).addBox(-5.75F, -0.5F, -4.5F, 1.5F, 4.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(73, 34).addBox(4.25F, -0.5F, -4.5F, 1.5F, 4.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(38, 44).addBox(-2.25F, 0.0F, -9.0F, 4.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -12.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(53, 44).addBox(-1.75F, -0.25F, -2.0F, 3.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(68, 44).addBox(-1.5F, -2.25F, -0.5F, 3.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-3.2F, -3.8F, -3.0F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(76, 44).addBox(-1.5F, -2.25F, -0.5F, 3.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(3.2F, -3.8F, -3.0F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(80, 19).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(-3.0F, 13.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(82, 34).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(99, 19).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(3.0F, 13.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 34).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(101, 34).addBox(-2.25F, 0.0F, -3.0F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(30, 19).addBox(-2.25F, -3.0F, -3.0F, 4.5F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(-2.9F, 12.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 34).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-2.25F, 0.0F, -3.25F, 4.5F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(51, 19).addBox(-2.25F, -3.0F, -3.0F, 4.5F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(2.9F, 12.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 34).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 44).addBox(-2.25F, 0.0F, -3.25F, 4.5F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
