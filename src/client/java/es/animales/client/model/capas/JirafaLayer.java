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
				.texOffs(0, 0).addBox(-5.0F, -5.5F, -8.0F, 10.0F, 10.0F, 8.0F)
				.texOffs(36, 0).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 8.0F)
				.texOffs(20, 18).addBox(-3.5F, 3.5F, -6.0F, 7.0F, 2.0F, 10.0F)
				.texOffs(68, 32).addBox(-4.0F, -6.1F, -6.5F, 8.0F, 1.0F, 5.0F)
				.texOffs(0, 32).addBox(-4.5F, -4.5F, -8.6F, 9.0F, 7.0F, 1.0F)
				.texOffs(8, 40).addBox(-4.0F, 4.1F, -6.0F, 8.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, -0.1571F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-3.0F, -11.0F, -3.0F, 6.0F, 11.0F, 6.0F)
				.texOffs(16, 18).addBox(0.0F, -11.0F, 2.5F, 0.0F, 11.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -6.5F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("neck_upper", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-2.5F, -12.0F, -2.5F, 5.0F, 12.0F, 5.0F)
				.texOffs(12, 18).addBox(0.0F, -12.0F, 2.0F, 0.0F, 12.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(58, 18).addBox(-3.0F, -4.5F, -4.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(20, 32).addBox(-2.5F, -3.5F, -9.0F, 5.0F, 3.0F, 5.0F)
				.texOffs(48, 40).addBox(-2.3F, -1.5F, -10.5F, 5.0F, 3.0F, 2.0F)
				.texOffs(102, 40).addBox(-2.3F, -6.5F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(106, 40).addBox(1.3F, -6.5F, -1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(94, 40).addBox(-1.0F, -5.0F, -4.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(32, 40).addBox(-2.0F, -5.0F, -3.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(86, 40).addBox(-3.4F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(86, 40).addBox(2.4F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -11.5F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(62, 40).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(76, 40).addBox(-0.5F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
		PartDefinition p8 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(54, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 10.0F, 1.0F)
				.texOffs(60, 32).addBox(-1.0F, 9.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 8.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(80, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(114, 0).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 13.0F, 3.0F)
				.texOffs(94, 32).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(110, 32).addBox(-2.0F, 16.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.9F, 6.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(80, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(114, 0).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 13.0F, 3.0F)
				.texOffs(94, 32).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(110, 32).addBox(-2.0F, 16.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.9F, 6.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(96, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 18).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 11.0F, 3.0F)
				.texOffs(40, 32).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(110, 32).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.7F, 7.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(96, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 18).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 11.0F, 3.0F)
				.texOffs(40, 32).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(110, 32).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.7F, 7.5F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
