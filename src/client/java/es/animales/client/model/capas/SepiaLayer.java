package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SepiaLayer {
	private SepiaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -1.9F, -4.75F, 5.0F, 4.0F, 5.0F)
				.texOffs(0, 9).addBox(-2.7F, -2.1F, 0.25F, 5.5F, 4.0F, 3.0F)
				.texOffs(26, 16).addBox(-1.95F, -1.5F, 3.0F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(17, 9).addBox(-1.8F, -1.6F, -3.0F, 3.5F, 3.0F, 3.5F)
				.texOffs(38, 16).addBox(-3.3F, -1.6F, -3.4F, 2.0F, 2.0F, 2.5F, new CubeDeformation(0.03F))
				.texOffs(47, 16).addBox(1.3F, -1.6F, -3.4F, 2.0F, 2.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.1F, -4.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-1.4F, -0.5F, -2.9F, 0.1047F, 0.171F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tip0", CubeListBuilder.create()
				.texOffs(33, 26).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(9, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-0.5F, -0.5F, -2.9F, 0.1047F, 0.0611F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tip1", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.5F, -0.5F, -2.9F, 0.1047F, -0.0611F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tip2", CubeListBuilder.create()
				.texOffs(47, 26).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p9 = p2.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(27, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(1.4F, -0.5F, -2.9F, 0.1047F, -0.171F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tip3", CubeListBuilder.create()
				.texOffs(54, 26).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p11 = p2.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(36, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-1.4F, 0.5F, -2.9F, 0.2443F, 0.171F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip4", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p13 = p2.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(45, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-0.5F, 0.5F, -2.9F, 0.2443F, 0.0611F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tip5", CubeListBuilder.create()
				.texOffs(7, 31).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p15 = p2.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(54, 21).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.5F, 0.5F, -2.9F, 0.2443F, -0.0611F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("tip6", CubeListBuilder.create()
				.texOffs(14, 31).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p17 = p2.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.475F, -0.45F, -3.0F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(1.4F, 0.5F, -2.9F, 0.2443F, -0.171F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("tip7", CubeListBuilder.create()
				.texOffs(21, 31).addBox(-0.35F, -0.3F, -2.6F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p19 = p2.addOrReplaceChild("right_tentacle", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-0.275F, -0.25F, -2.6F, 0.5F, 0.5F, 8.0F),
			PartPose.offsetAndRotation(-0.5F, 0.1F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("right_club", CubeListBuilder.create()
				.texOffs(31, 9).addBox(-0.225F, -0.2F, 0.0F, 0.5F, 0.5F, 5.5F)
				.texOffs(28, 31).addBox(-0.45F, -0.35F, -1.6F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p2.addOrReplaceChild("left_tentacle", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-0.275F, -0.25F, -2.6F, 0.5F, 0.5F, 8.0F),
			PartPose.offsetAndRotation(0.5F, 0.1F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("left_club", CubeListBuilder.create()
				.texOffs(43, 9).addBox(-0.225F, -0.2F, 0.0F, 0.5F, 0.5F, 5.5F)
				.texOffs(34, 31).addBox(-0.45F, -0.35F, -1.6F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.9F, -0.1F, -4.25F, 2.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(-2.4F, 0.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("right_fin_back", CubeListBuilder.create()
				.texOffs(9, 26).addBox(-1.9F, -0.1F, 0.0F, 2.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(13, 16).addBox(0.0F, -0.1F, -4.25F, 2.0F, 0.0F, 4.5F),
			PartPose.offsetAndRotation(2.4F, 0.1F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("left_fin_back", CubeListBuilder.create()
				.texOffs(21, 26).addBox(0.0F, -0.1F, 0.0F, 2.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
