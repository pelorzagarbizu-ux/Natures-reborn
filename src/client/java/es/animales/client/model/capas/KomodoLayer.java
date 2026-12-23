package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KomodoLayer {
	private KomodoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-3.0F, -2.0F, -6.5F, 6.0F, 4.5F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 0).addBox(-3.5F, -2.5F, -2.0F, 7.0F, 5.0F, 5.5F)
				.texOffs(67, 0).addBox(-3.0F, -2.0F, 3.0F, 6.0F, 4.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(47, 0).addBox(-2.0F, -1.6F, -0.5F, 4.0F, 3.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 6.5F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(87, 0).addBox(-1.375F, -1.25F, -0.25F, 3.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.875F, -0.9F, -0.25F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(105, 0).addBox(-2.125F, -1.5F, -4.0F, 4.0F, 3.5F, 5.0F)
				.texOffs(98, 11).addBox(-1.5F, 1.25F, -3.75F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, -6.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 11).addBox(-2.375F, -1.75F, -3.5F, 5.0F, 3.0F, 4.0F)
				.texOffs(83, 11).addBox(-1.8F, -1.0F, -7.0F, 3.5F, 2.0F, 4.0F)
				.texOffs(99, 19).addBox(-2.625F, -2.3F, -3.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(107, 19).addBox(0.875F, -2.3F, -3.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.75F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(16, 11).addBox(-1.7F, -0.1F, -6.0F, 3.5F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(115, 19).addBox(-0.25F, 0.0F, -2.5F, 0.5F, 0.0F, 3.0F)
				.texOffs(122, 19).addBox(-0.5F, 0.0F, -3.25F, 0.5F, 0.0F, 1.0F)
				.texOffs(125, 19).addBox(0.2F, 0.0F, -3.25F, 0.5F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(112, 11).addBox(-2.82F, -1.1F, -1.2F, 4.0F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(-2.6F, 19.75F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(83, 19).addBox(-2.4F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(13, 19).addBox(-2.925F, 0.0F, -2.5F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.28F, -1.1F, -1.2F, 4.0F, 3.5F, 2.5F),
			PartPose.offsetAndRotation(2.6F, 19.75F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(91, 19).addBox(0.4F, -1.0F, -1.0F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(26, 19).addBox(0.175F, 0.0F, -2.5F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(53, 11).addBox(-3.0225F, -1.265F, -1.38F, 4.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 19.75F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(65, 19).addBox(-2.55F, -1.0F, -1.0F, 2.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, -0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(39, 19).addBox(-3.0F, 0.0F, -2.415F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(68, 11).addBox(-1.4825F, -1.265F, -1.38F, 4.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 19.75F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(74, 19).addBox(0.25F, -1.0F, -1.0F, 2.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.925F, -0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 19).addBox(0.1F, 0.0F, -2.415F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.525F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
