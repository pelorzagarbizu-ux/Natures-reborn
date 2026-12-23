package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OlmLayer {
	private OlmLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.3F, -1.1F, -6.0F, 2.5F, 2.5F, 4.5F)
				.texOffs(14, 0).addBox(-1.45F, -1.25F, -1.75F, 3.0F, 2.5F, 4.0F)
				.texOffs(28, 0).addBox(-1.3F, -1.1F, 2.0F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 21.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(41, 0).addBox(-0.875F, -1.25F, -0.4F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(53, 0).addBox(-0.55F, -1.4F, -0.25F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.35F, -1.1F, -0.25F, 0.5F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(21, 7).addBox(-1.5F, -1.1F, -2.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(33, 7).addBox(-1.3F, -0.75F, -4.5F, 2.5F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 21.4F, -5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(8, 7).addBox(-1.2F, -0.05F, -3.75F, 2.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_gill", CubeListBuilder.create()
				.texOffs(6, 16).addBox(-2.1F, -1.0F, 0.0F, 2.0F, 0.5F, 0.5F)
				.texOffs(18, 13).addBox(-1.995F, -1.5F, 0.1F, 1.5F, 1.5F, 0.5F)
				.texOffs(56, 13).addBox(-2.4F, 0.1F, 0.7F, 2.5F, 0.5F, 0.5F)
				.texOffs(22, 13).addBox(-2.28F, -0.4F, 0.8F, 1.5F, 1.5F, 0.5F)
				.texOffs(11, 16).addBox(-1.9F, 1.1F, 1.4F, 2.0F, 0.5F, 0.5F)
				.texOffs(50, 13).addBox(-1.805F, 0.6F, 1.5F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-1.4F, -0.3F, -0.4F, 0.0F, 0.5934F, 0.2443F));
		PartDefinition p8 = p5.addOrReplaceChild("left_gill", CubeListBuilder.create()
				.texOffs(16, 16).addBox(0.0F, -1.0F, 0.0F, 2.0F, 0.5F, 0.5F)
				.texOffs(26, 13).addBox(0.735F, -1.5F, 0.1F, 1.5F, 1.5F, 0.5F)
				.texOffs(0, 16).addBox(0.0F, 0.1F, 0.7F, 2.5F, 0.5F, 0.5F)
				.texOffs(30, 13).addBox(0.84F, -0.4F, 0.8F, 1.5F, 1.5F, 0.5F)
				.texOffs(21, 16).addBox(0.0F, 1.1F, 1.4F, 2.0F, 0.5F, 0.5F)
				.texOffs(53, 13).addBox(0.665F, 0.6F, 1.5F, 1.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(1.4F, -0.3F, -0.4F, 0.0F, -0.5934F, -0.2443F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 7).addBox(-1.3463F, -0.4125F, -0.45F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.1F, 21.75F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 13).addBox(-1.175F, -1.0F, -0.25F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.925F, -0.0875F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 13).addBox(-1.575F, 0.0F, -0.7875F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.825F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 7).addBox(-0.4663F, -0.4125F, -0.45F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.1F, 21.75F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(9, 13).addBox(0.425F, -1.0F, -0.25F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.925F, -0.0875F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 13).addBox(0.325F, 0.0F, -0.7875F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.825F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(54, 7).addBox(-1.3463F, -0.4125F, -0.45F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.1F, 21.75F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 13).addBox(-1.175F, -1.0F, -0.25F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.925F, -0.0875F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 13).addBox(-1.575F, 0.0F, -0.7875F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.825F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-0.4663F, -0.4125F, -0.45F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.1F, 21.75F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(15, 13).addBox(0.425F, -1.0F, -0.25F, 1.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.925F, -0.0875F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 13).addBox(0.325F, 0.0F, -0.7875F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.825F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
