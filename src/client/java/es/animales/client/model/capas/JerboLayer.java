package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JerboLayer {
	private JerboLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-1.7F, -1.9F, -3.0F, 3.5F, 4.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.05F, -2.3F, 0.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-0.375F, -0.35F, -0.25F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, 3.5F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(12, 9).addBox(-0.3F, -0.3F, -0.25F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.6F, 0.384F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(10, 15).addBox(-0.3F, -0.3F, -0.25F, 0.5F, 0.5F, 3.0F)
				.texOffs(41, 9).addBox(-0.75F, -0.75F, 2.2F, 1.5F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.875F, -2.6F, -2.75F, 4.0F, 3.5F, 3.5F)
				.texOffs(23, 15).addBox(-0.875F, -0.5F, -3.9F, 2.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 14.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(23, 9).addBox(-0.95F, -5.25F, -0.35F, 2.0F, 5.5F, 0.5F),
			PartPose.offsetAndRotation(-1.15F, -2.3F, -0.2F, 0.0F, 0.1396F, -0.2443F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(28, 9).addBox(-0.95F, -5.25F, -0.35F, 2.0F, 5.5F, 0.5F),
			PartPose.offsetAndRotation(1.15F, -2.3F, -0.2F, 0.0F, -0.1396F, 0.2443F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 15).addBox(-0.45F, -0.75F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-1.1F, 17.0F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(17, 15).addBox(-0.35F, -1.0F, -0.5F, 0.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.7F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-0.4F, 0.0F, -0.8F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(34, 15).addBox(-0.45F, -0.75F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(1.1F, 17.0F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 15).addBox(-0.35F, -1.0F, -0.5F, 0.5F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.7F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-0.4F, 0.0F, -0.8F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-0.875F, -1.6F, -1.6F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 17.75F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(33, 9).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 9).addBox(-0.625F, 0.0F, -2.7F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-0.875F, -1.6F, -1.6F, 2.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 17.75F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 9).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.625F, 0.0F, -2.7F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
