package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SalamandraCuevaLayer {
	private SalamandraCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.55F, -1.25F, -4.25F, 3.0F, 3.0F, 4.0F)
				.texOffs(30, 0).addBox(-1.75F, -1.4F, -1.0F, 3.5F, 3.0F, 3.5F)
				.texOffs(21, 7).addBox(-1.5F, -1.25F, 2.25F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-1.05F, -1.1F, -0.4F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.75F, -1.0F, -0.25F, 1.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(11, 7).addBox(-0.5F, -0.7F, -0.25F, 1.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.95F, -1.4F, -3.4F, 4.0F, 2.5F, 4.0F)
				.texOffs(14, 13).addBox(-1.5F, -0.2F, -4.1F, 3.0F, 1.5F, 1.0F)
				.texOffs(0, 13).addBox(-2.2F, -2.1F, -3.55F, 1.5F, 2.0F, 2.0F)
				.texOffs(7, 13).addBox(0.6F, -2.1F, -3.55F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(31, 7).addBox(-1.75F, -0.05F, -2.75F, 3.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(38, 13).addBox(-1.83F, -0.55F, -0.6F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.25F, 21.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(7, 17).addBox(-1.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.175F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(45, 13).addBox(-2.05F, 0.0F, -1.3F, 1.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.975F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(52, 13).addBox(-0.62F, -0.55F, -0.6F, 2.5F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.25F, 21.25F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(11, 17).addBox(0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.175F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 17).addBox(0.45F, 0.0F, -1.3F, 1.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.975F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 7).addBox(-1.8975F, -0.605F, -0.66F, 2.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-1.25F, 21.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(15, 17).addBox(-1.65F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.175F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 13).addBox(-2.125F, 0.0F, -1.355F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.975F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(52, 7).addBox(-0.6875F, -0.605F, -0.66F, 2.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(1.25F, 21.25F, 2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(19, 17).addBox(0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.175F, 0.005F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 13).addBox(0.375F, 0.0F, -1.355F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.975F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
