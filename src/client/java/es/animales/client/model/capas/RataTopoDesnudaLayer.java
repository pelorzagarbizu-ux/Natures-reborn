package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RataTopoDesnudaLayer {
	private RataTopoDesnudaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.875F, -1.9F, -4.5F, 4.0F, 4.0F, 5.0F)
				.texOffs(18, 0).addBox(-2.05F, -2.1F, 0.0F, 4.0F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.25F, 4.25F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(8, 13).addBox(-0.35F, -0.35F, -0.25F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 0).addBox(-1.875F, -2.0F, -3.0F, 4.0F, 4.0F, 3.5F, new CubeDeformation(0.03F))
				.texOffs(26, 9).addBox(-1.375F, -0.4F, -4.0F, 3.0F, 1.5F, 1.0F)
				.texOffs(30, 13).addBox(-0.7F, 0.75F, -4.6F, 0.5F, 1.5F, 0.5F)
				.texOffs(32, 13).addBox(0.1F, 0.75F, -4.6F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 19.75F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 9).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.5F, 21.25F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 13).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 9).addBox(-0.875F, -0.15F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 9).addBox(-0.75F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.5F, 21.25F, -2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 13).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 9).addBox(-0.875F, -0.15F, -1.15F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-0.8F, -1.1F, -0.9F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.6F, 21.25F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 13).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 9).addBox(-0.875F, -0.15F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(7, 9).addBox(-0.8F, -1.1F, -0.9F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.6F, 21.25F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 13).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.8F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-0.875F, -0.15F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
