package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiervoAlmizcleroLayer {
	private CiervoAlmizcleroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.5F, -2.9F, -5.5F, 5.0F, 6.0F, 5.5F)
				.texOffs(0, 0).addBox(-2.875F, -3.9F, -0.5F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 31).addBox(-0.625F, -0.2F, -0.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.25F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(45, 0).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 13.0F, -4.6F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(26, 13).addBox(-2.0F, -2.9F, -3.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(24, 23).addBox(-1.2F, -0.75F, -5.6F, 2.5F, 2.0F, 2.5F)
				.texOffs(55, 23).addBox(-1.4F, 0.6F, -4.7F, 0.5F, 3.0F, 0.5F)
				.texOffs(57, 23).addBox(0.9F, 0.6F, -4.7F, 0.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -4.6F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(46, 23).addBox(-0.8F, 0.1F, -2.6F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(34, 23).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-1.6F, -2.1F, 0.2F, 0.0F, 0.2443F, -0.5236F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(1.6F, -2.1F, 0.2F, 0.0F, -0.2443F, 0.5236F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(6, 23).addBox(-1.0F, -2.0F, -1.25F, 2.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(-1.5F, 16.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 13).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 6.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-0.85F, 0.0F, -1.15F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(15, 23).addBox(-1.0F, -2.0F, -1.25F, 2.0F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(1.5F, 16.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 13).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 6.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.1F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(7, 31).addBox(-0.85F, 0.0F, -1.15F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.25F, -2.6F, -1.9F, 2.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(-1.6F, 15.25F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 13).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 6.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.6F, 0.55F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 31).addBox(-0.85F, 0.0F, -1.15F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(13, 13).addBox(-1.25F, -2.6F, -1.9F, 2.5F, 5.5F, 4.0F),
			PartPose.offsetAndRotation(1.6F, 15.25F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.65F, -1.0F, -0.75F, 1.5F, 6.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.6F, 0.55F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(21, 31).addBox(-0.85F, 0.0F, -1.15F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
