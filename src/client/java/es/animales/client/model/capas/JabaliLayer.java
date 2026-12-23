package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JabaliLayer {
	private JabaliLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.75F, -5.0F, -8.5F, 9.5F, 10.0F, 8.5F)
				.texOffs(36, 0).addBox(-4.25F, -4.5F, -0.5F, 8.5F, 9.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(17, 19).addBox(-1.5F, -2.25F, -5.0F, 3.0F, 2.5F, 7.0F)
				.texOffs(86, 19).addBox(-1.0F, -1.0F, 1.5F, 2.0F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(51, 30).addBox(-0.5F, 0.0F, -0.25F, 1.0F, 4.5F, 1.0F)
				.texOffs(114, 30).addBox(-0.875F, 4.0F, -0.75F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-3.75F, -4.0F, -5.5F, 7.5F, 7.5F, 6.5F)
				.texOffs(37, 19).addBox(-2.0F, -1.25F, -10.5F, 4.0F, 4.0F, 5.5F)
				.texOffs(103, 30).addBox(-2.25F, -1.5F, -11.0F, 4.5F, 3.0F, 1.0F)
				.texOffs(36, 30).addBox(-1.25F, -5.0F, -4.5F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.5F, -7.2F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.25F, -3.0F, -0.5F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -3.6F, -1.0F, 0.0F, 0.0F, -0.384F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(7, 37).addBox(-1.25F, -3.0F, -0.5F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -3.6F, -1.0F, 0.0F, 0.0F, 0.384F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(20, 30).addBox(-1.5F, -0.25F, -4.5F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(14, 37).addBox(-0.375F, -1.75F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 2.0F, -8.5F, -0.3491F, 0.0F, -0.2094F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(18, 37).addBox(-0.375F, -1.75F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 2.0F, -8.5F, -0.3491F, 0.0F, 0.2094F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(56, 19).addBox(-1.75F, -3.0F, -2.0F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.8F, 17.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(102, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 30).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(71, 19).addBox(-1.75F, -3.0F, -2.0F, 3.5F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.8F, 17.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(112, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(67, 30).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-1.75F, -3.5F, -2.25F, 3.5F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 17.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(79, 30).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.75F, -3.5F, -2.25F, 3.5F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 17.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 30).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(91, 30).addBox(-1.375F, 0.0F, -1.75F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
