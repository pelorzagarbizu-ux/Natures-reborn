package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TopoNarizEstrelladaLayer {
	private TopoNarizEstrelladaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-2.625F, -2.75F, -4.75F, 5.0F, 5.5F, 5.0F)
				.texOffs(0, 0).addBox(-2.875F, -3.0F, 0.0F, 6.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 16).addBox(-0.625F, -0.6F, -0.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(52, 16).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-2.25F, -2.4F, -3.25F, 4.5F, 4.5F, 4.0F)
				.texOffs(26, 11).addBox(-1.25F, -0.6F, -4.75F, 2.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.75F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("star", CubeListBuilder.create()
				.texOffs(12, 21).addBox(-0.75F, -0.75F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -5.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("ray0", CubeListBuilder.create()
				.texOffs(17, 21).addBox(-0.3F, -2.0F, -0.35F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p7 = p5.addOrReplaceChild("ray1", CubeListBuilder.create()
				.texOffs(19, 21).addBox(-0.3F, -2.0F, -0.5F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9425F));
		PartDefinition p8 = p5.addOrReplaceChild("ray2", CubeListBuilder.create()
				.texOffs(21, 21).addBox(-0.3F, -2.0F, -0.35F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		PartDefinition p9 = p5.addOrReplaceChild("ray3", CubeListBuilder.create()
				.texOffs(23, 21).addBox(-0.3F, -2.0F, -0.5F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.1991F));
		PartDefinition p10 = p5.addOrReplaceChild("ray4", CubeListBuilder.create()
				.texOffs(25, 21).addBox(-0.3F, -2.0F, -0.35F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.8274F));
		PartDefinition p11 = p5.addOrReplaceChild("ray5", CubeListBuilder.create()
				.texOffs(27, 21).addBox(-0.3F, -2.0F, -0.5F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.4558F));
		PartDefinition p12 = p5.addOrReplaceChild("ray6", CubeListBuilder.create()
				.texOffs(29, 21).addBox(-0.3F, -2.0F, -0.35F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 4.0841F));
		PartDefinition p13 = p5.addOrReplaceChild("ray7", CubeListBuilder.create()
				.texOffs(31, 21).addBox(-0.3F, -2.0F, -0.5F, 0.5F, 1.5F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 4.7124F));
		PartDefinition p14 = p5.addOrReplaceChild("ray8", CubeListBuilder.create()
				.texOffs(33, 21).addBox(-0.3F, -2.0F, -0.35F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.3407F));
		PartDefinition p15 = p5.addOrReplaceChild("ray9", CubeListBuilder.create()
				.texOffs(35, 21).addBox(-0.3F, -2.0F, -0.5F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.969F));
		PartDefinition p16 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(53, 11).addBox(-1.0F, -1.25F, -1.0F, 2.0F, 2.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.6F, 20.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.625F, 0.0F, -2.7F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 16).addBox(-1.0F, -1.25F, -1.0F, 2.0F, 2.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.6F, 20.5F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 16).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(13, 11).addBox(-1.625F, 0.0F, -2.7F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(35, 11).addBox(-1.05F, -1.4F, -1.2F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(-2.1F, 20.75F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(24, 16).addBox(-1.0F, -0.25F, -1.65F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(44, 11).addBox(-1.05F, -1.4F, -1.2F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(2.1F, 20.75F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 21).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 16).addBox(-1.0F, -0.25F, -1.65F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
