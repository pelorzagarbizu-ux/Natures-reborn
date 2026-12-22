package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JirafaLayer {
	private JirafaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.5F, -8.5F, 9.0F, 10.5F, 8.5F)
				.texOffs(56, 0).addBox(-4.0F, -4.75F, 0.0F, 8.0F, 9.5F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, -0.1571F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(35, 0).addBox(-2.5F, -11.0F, -2.5F, 5.0F, 13.0F, 5.5F)
				.texOffs(70, 19).addBox(-0.5F, -11.0F, 3.0F, 1.0F, 12.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -6.5F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("neck_upper", CubeListBuilder.create()
				.texOffs(89, 0).addBox(-2.0F, -12.0F, -2.0F, 4.0F, 12.5F, 4.5F)
				.texOffs(36, 19).addBox(-0.5F, -13.0F, 2.5F, 1.0F, 13.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(94, 19).addBox(-2.75F, -4.5F, -4.0F, 5.5F, 5.5F, 5.5F)
				.texOffs(0, 33).addBox(-2.0F, -1.5F, -9.0F, 4.0F, 3.0F, 5.0F)
				.texOffs(108, 33).addBox(-2.0F, -7.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(112, 33).addBox(1.0F, -7.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(116, 33).addBox(-1.25F, -1.0F, -9.25F, 0.5F, 0.5F, 0.5F)
				.texOffs(118, 33).addBox(0.75F, -1.0F, -9.25F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -11.5F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(26, 33).addBox(-1.5F, 0.0F, -2.75F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(88, 33).addBox(-0.5F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(98, 33).addBox(-0.75F, -3.5F, -0.5F, 1.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -2.8F, 0.4F, 0.0F, 0.1745F, -1.2566F));
		PartDefinition p8 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(103, 33).addBox(-0.75F, -3.5F, -0.5F, 1.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -2.8F, 0.4F, 0.0F, -0.1745F, 1.2566F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(116, 19).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 9.5F, 1.0F)
				.texOffs(18, 33).addBox(-1.0F, 8.5F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 8.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 19).addBox(-1.75F, -3.0F, -1.75F, 3.5F, 9.0F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 6.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 11.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 33).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(55, 19).addBox(-1.75F, -3.0F, -1.75F, 3.5F, 9.0F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 6.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 11.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 33).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-1.75F, -3.5F, -2.0F, 3.5F, 9.5F, 4.5F),
			PartPose.offsetAndRotation(-2.3F, 7.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 9.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(64, 33).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.75F, -3.5F, -2.0F, 3.5F, 9.5F, 4.5F),
			PartPose.offsetAndRotation(2.3F, 7.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(84, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 9.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(76, 33).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
