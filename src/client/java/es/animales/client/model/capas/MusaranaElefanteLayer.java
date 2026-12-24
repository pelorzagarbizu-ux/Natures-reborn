package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MusaranaElefanteLayer {
	private MusaranaElefanteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.8F, -1.9F, -3.6F, 3.5F, 4.0F, 4.0F)
				.texOffs(0, 0).addBox(-2.125F, -2.5F, 0.0F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 9).addBox(-0.4F, -0.4F, -0.25F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 3.75F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(24, 9).addBox(-0.35F, -0.35F, -0.25F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.6F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(33, 9).addBox(-0.3F, -0.3F, -0.25F, 0.5F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.6F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-1.75F, -2.1F, -2.75F, 3.5F, 3.0F, 3.5F)
				.texOffs(49, 15).addBox(-3.0F, 0.1F, -2.9F, 2.5F, 0.0F, 0.0F)
				.texOffs(54, 15).addBox(-3.0F, 0.6F, -2.9F, 2.5F, 0.0F, 0.0F)
				.texOffs(59, 15).addBox(0.7F, 0.1F, -2.9F, 2.5F, 0.0F, 0.0F)
				.texOffs(0, 18).addBox(0.7F, 0.6F, -2.9F, 2.5F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 15.75F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(41, 9).addBox(-0.7F, -0.7F, -2.0F, 1.5F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -0.2F, -2.6F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("trunk_mid", CubeListBuilder.create()
				.texOffs(14, 15).addBox(-0.5F, -0.5F, -1.9F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.8F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("trunk_tip", CubeListBuilder.create()
				.texOffs(20, 15).addBox(-0.4F, -0.4F, -1.75F, 1.0F, 1.0F, 2.0F)
				.texOffs(46, 15).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -1.7F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(26, 15).addBox(-0.95F, -2.1F, -0.35F, 2.0F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(-1.35F, -1.7F, -0.1F, 0.0F, 0.2094F, -0.4538F));
		PartDefinition p10 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(31, 15).addBox(-0.95F, -2.1F, -0.35F, 2.0F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(1.35F, -1.7F, -0.1F, 0.0F, -0.2094F, 0.4538F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(49, 9).addBox(-0.55F, -1.0F, -0.7F, 1.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-1.15F, 18.75F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 9).addBox(-0.35F, -1.0F, -0.5F, 0.5F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(36, 15).addBox(-0.45F, 0.0F, -1.0F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.45F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(54, 9).addBox(-0.55F, -1.0F, -0.7F, 1.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(1.15F, 18.75F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(11, 9).addBox(-0.35F, -1.0F, -0.5F, 0.5F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 15).addBox(-0.45F, 0.0F, -1.0F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.45F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(45, 0).addBox(-0.8F, -1.6F, -1.5F, 1.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 18.25F, 2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.5F, 0.0F, -1.8F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-0.8F, -1.6F, -1.5F, 1.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 18.25F, 2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(4, 9).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(7, 15).addBox(-0.5F, 0.0F, -1.8F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
