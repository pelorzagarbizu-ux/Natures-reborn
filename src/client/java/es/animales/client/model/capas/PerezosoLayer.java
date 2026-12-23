package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PerezosoLayer {
	private PerezosoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -6.75F, 8.0F, 8.0F, 7.0F)
				.texOffs(30, 0).addBox(-4.25F, -4.25F, 0.0F, 8.5F, 8.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-1.0F, -0.75F, -0.25F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.5F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-3.25F, -3.5F, -3.75F, 6.5F, 6.0F, 5.0F)
				.texOffs(17, 25).addBox(-1.625F, 0.0F, -4.75F, 3.0F, 2.0F, 1.5F)
				.texOffs(0, 25).addBox(-2.5F, -4.25F, -2.75F, 5.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 13.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(113, 0).addBox(-1.75F, -1.75F, -1.75F, 3.5F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(-4.0F, 13.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(62, 15).addBox(-1.375F, 0.0F, -2.85F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.75F, -1.75F, -1.75F, 3.5F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(4.0F, 13.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(76, 15).addBox(-1.375F, 0.0F, -2.85F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(83, 0).addBox(-1.75F, -2.0F, -2.0F, 3.5F, 6.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.25F, 15.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(90, 15).addBox(-1.375F, 0.0F, -2.85F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(98, 0).addBox(-1.75F, -2.0F, -2.0F, 3.5F, 6.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.25F, 15.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(104, 15).addBox(-1.375F, 0.0F, -2.85F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
