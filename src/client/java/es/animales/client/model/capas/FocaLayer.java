package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FocaLayer {
	private FocaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(29, 0).addBox(-3.375F, -3.0F, -6.0F, 7.0F, 6.5F, 4.0F)
				.texOffs(0, 0).addBox(-4.0F, -3.5F, -2.5F, 8.0F, 7.5F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-3.25F, -3.0F, 0.0F, 6.5F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-2.25F, -2.0F, 0.0F, 4.5F, 4.0F, 3.0F)
				.texOffs(29, 24).addBox(-2.7F, 0.25F, 2.5F, 2.5F, 1.0F, 4.0F)
				.texOffs(42, 24).addBox(0.3F, 0.25F, 2.5F, 2.5F, 1.0F, 4.0F)
				.texOffs(56, 31).addBox(-3.2F, 0.4F, 5.0F, 1.5F, 1.0F, 2.0F)
				.texOffs(0, 36).addBox(1.6F, 0.4F, 5.0F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-2.95F, -1.6F, -1.75F, 6.0F, 5.0F, 3.0F)
				.texOffs(21, 14).addBox(-2.75F, -3.0F, -4.25F, 5.5F, 5.0F, 4.0F)
				.texOffs(31, 31).addBox(-1.875F, -0.25F, -5.25F, 4.0F, 2.0F, 1.5F)
				.texOffs(31, 36).addBox(1.55F, 0.1F, -4.9F, 2.0F, 0.0F, 0.0F)
				.texOffs(35, 36).addBox(1.55F, 0.7F, -4.9F, 2.0F, 0.0F, 0.0F)
				.texOffs(39, 36).addBox(-3.45F, 0.1F, -4.9F, 2.0F, 0.0F, 0.0F)
				.texOffs(43, 36).addBox(-3.45F, 0.7F, -4.9F, 2.0F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 17.75F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(15, 24).addBox(-1.5F, -0.05F, -3.9F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 31).addBox(-1.1F, -1.0F, -1.0F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.4F, 20.75F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(55, 24).addBox(-1.325F, -1.0F, -1.25F, 1.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(7, 31).addBox(-2.775F, 0.0F, -2.15F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(49, 31).addBox(-0.3F, -1.0F, -1.0F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.4F, 20.75F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 31).addBox(0.075F, -1.0F, -1.25F, 1.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 31).addBox(0.025F, 0.0F, -2.15F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(15, 36).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.5F, 21.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(7, 36).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(19, 36).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(23, 36).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.5F, 21.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(11, 36).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(27, 36).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
