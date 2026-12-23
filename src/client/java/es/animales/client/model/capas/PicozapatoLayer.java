package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PicozapatoLayer {
	private PicozapatoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(84, 0).addBox(-3.5F, -3.4F, -1.5F, 7.0F, 7.0F, 6.0F)
				.texOffs(48, 16).addBox(-2.5F, -2.5F, 3.75F, 5.0F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 9.75F, 0.0F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.875F, -0.6F, -0.5F, 4.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 5.75F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 5.5F, 10.0F),
			PartPose.offsetAndRotation(-3.5F, -3.1F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.0F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 5.3F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(22, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.5F, 10.0F),
			PartPose.offsetAndRotation(3.5F, -3.1F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(64, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.0F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 5.3F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(110, 0).addBox(-1.7F, -6.0F, -1.6F, 3.5F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 7.75F, -4.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 16).addBox(-2.5F, -3.75F, -2.5F, 5.0F, 4.5F, 5.0F)
				.texOffs(82, 16).addBox(-2.3F, -1.9F, -6.75F, 4.5F, 2.5F, 4.5F)
				.texOffs(45, 26).addBox(-1.8F, -1.6F, -8.0F, 3.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -5.5F, -0.25F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(55, 26).addBox(-0.625F, -1.5F, -0.25F, 1.0F, 2.0F, 1.0F)
				.texOffs(59, 26).addBox(-0.375F, -1.9F, 0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.1F, 2.0F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(63, 16).addBox(-2.125F, -0.1F, -5.4F, 4.0F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.4F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(100, 16).addBox(-1.2F, -0.5F, -1.375F, 2.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 12.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.5F, 0.0F, -3.1F, 3.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(111, 16).addBox(-1.2F, -0.5F, -1.375F, 2.5F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 12.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 16).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(15, 26).addBox(-1.5F, 0.0F, -3.1F, 3.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
