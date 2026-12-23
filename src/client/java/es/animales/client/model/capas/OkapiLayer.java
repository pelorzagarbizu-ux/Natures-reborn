package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OkapiLayer {
	private OkapiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.875F, -4.75F, -8.0F, 8.0F, 10.0F, 8.0F)
				.texOffs(50, 0).addBox(-3.75F, -4.25F, 0.0F, 7.5F, 8.5F, 8.0F)
				.texOffs(0, 31).addBox(-2.5F, -5.5F, -7.25F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 31).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 5.5F, 1.0F)
				.texOffs(100, 31).addBox(-0.875F, 5.0F, -0.75F, 2.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-2.0F, -10.0F, -2.25F, 4.0F, 12.5F, 5.0F)
				.texOffs(81, 0).addBox(-2.5F, -5.0F, -2.75F, 5.0F, 7.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -6.5F, 0.5585F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(45, 18).addBox(-2.75F, -3.25F, -4.0F, 5.5F, 5.0F, 6.0F)
				.texOffs(100, 18).addBox(-1.875F, -1.0F, -8.75F, 4.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -9.5F, 0.0F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-1.375F, -4.75F, -0.5F, 3.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(-2.3F, -2.3F, 0.4F, 0.0F, 0.1745F, -0.8029F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(34, 31).addBox(-1.375F, -4.75F, -0.5F, 3.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(2.3F, -2.3F, 0.4F, 0.0F, -0.1745F, 0.8029F));
		PartDefinition p7 = p4.addOrReplaceChild("ossicones", CubeListBuilder.create()
				.texOffs(107, 31).addBox(-1.9F, -2.75F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(111, 31).addBox(0.9F, -2.75F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.8F, -1.5F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(90, 31).addBox(-0.5F, 0.0F, -3.5F, 1.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(17, 18).addBox(-1.5F, -3.0F, -1.75F, 3.0F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(-2.4F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(68, 18).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 31).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(31, 18).addBox(-1.5F, -3.0F, -1.75F, 3.0F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(2.4F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(76, 18).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(54, 31).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(103, 0).addBox(-1.75F, -3.5F, -2.25F, 3.5F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(-2.35F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(84, 18).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(66, 31).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.75F, -3.5F, -2.25F, 3.5F, 8.0F, 5.0F),
			PartPose.offsetAndRotation(2.35F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(92, 18).addBox(-1.125F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-1.375F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
