package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class InsectoPaloLayer {
	private InsectoPaloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-0.625F, -0.7F, -7.75F, 1.0F, 1.0F, 6.0F)
				.texOffs(0, 0).addBox(-0.75F, -0.8F, -2.0F, 1.5F, 1.5F, 6.0F)
				.texOffs(23, 8).addBox(-0.7F, -1.4F, -4.2F, 0.5F, 1.0F, 0.5F)
				.texOffs(25, 8).addBox(0.3F, -1.5F, 1.0F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(10, 8).addBox(-0.75F, -0.75F, -2.0F, 1.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-0.15F, -0.15F, -4.6F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(-0.35F, -0.5F, -1.6F, -0.2443F, 0.2094F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-0.15F, -0.15F, -4.6F, 0.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(0.35F, -0.5F, -1.6F, -0.2443F, -0.2094F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(15, 0).addBox(-0.65F, -0.65F, -0.3F, 1.5F, 1.5F, 6.0F)
				.texOffs(27, 8).addBox(0.2F, -1.3F, 2.2F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 4.0F)
				.texOffs(17, 8).addBox(-0.5F, -0.3F, 3.75F, 0.5F, 0.5F, 1.0F)
				.texOffs(20, 8).addBox(0.2F, -0.3F, 3.75F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("leg_r0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.1F, -6.4F, 0.0F, -0.9076F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("fem_r0", CubeListBuilder.create()
				.texOffs(48, 15).addBox(-5.552F, -0.25F, -0.25F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p9 = p8.addOrReplaceChild("tib_r0", CubeListBuilder.create()
				.texOffs(29, 8).addBox(-10.3111F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-5.4F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p10 = p1.addOrReplaceChild("leg_r1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.1F, -2.5F, 0.0F, -0.1396F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("fem_r1", CubeListBuilder.create()
				.texOffs(12, 16).addBox(-5.152F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p12 = p11.addOrReplaceChild("tib_r1", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-10.0662F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p13 = p1.addOrReplaceChild("leg_r2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-0.6F, 0.1F, 1.4F, 0.0F, 0.6981F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("fem_r2", CubeListBuilder.create()
				.texOffs(22, 15).addBox(-5.752F, -0.25F, -0.25F, 6.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5934F));
		PartDefinition p15 = p14.addOrReplaceChild("tib_r2", CubeListBuilder.create()
				.texOffs(22, 13).addBox(-10.4335F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(-5.6F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
		PartDefinition p16 = p1.addOrReplaceChild("leg_l0", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.1F, -6.4F, 0.0F, 0.9076F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("fem_l0", CubeListBuilder.create()
				.texOffs(0, 16).addBox(0.0F, -0.25F, -0.25F, 5.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p18 = p17.addOrReplaceChild("tib_l0", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-0.2F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(5.4F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p19 = p1.addOrReplaceChild("leg_l1", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.1F, -2.5F, 0.0F, 0.1396F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("fem_l1", CubeListBuilder.create()
				.texOffs(23, 16).addBox(0.0F, -0.25F, -0.25F, 5.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p21 = p20.addOrReplaceChild("tib_l1", CubeListBuilder.create()
				.texOffs(22, 14).addBox(-0.2F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		PartDefinition p22 = p1.addOrReplaceChild("leg_l2", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.6F, 0.1F, 1.4F, 0.0F, -0.6981F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("fem_l2", CubeListBuilder.create()
				.texOffs(35, 15).addBox(0.0F, -0.25F, -0.25F, 6.0F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5934F));
		PartDefinition p24 = p23.addOrReplaceChild("tib_l2", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.2F, -0.19F, -0.19F, 10.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(5.6F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
