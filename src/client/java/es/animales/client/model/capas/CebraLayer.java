package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CebraLayer {
	private CebraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -4.5F, -5.0F, 10.0F, 9.0F, 10.0F)
				.texOffs(74, 0).addBox(-5.5F, -5.0F, -9.0F, 11.0F, 10.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(40, 0).addBox(-5.5F, -5.5F, 3.5F, 11.0F, 10.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(0, 58).addBox(-4.5F, -6.3F, 4.5F, 9.0F, 1.0F, 4.0F)
				.texOffs(48, 51).addBox(-2.0F, -6.0F, -8.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(0, 33).addBox(-4.0F, 3.9F, -5.0F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(106, 33).addBox(-4.0F, -4.5F, 9.3F, 8.0F, 7.0F, 1.0F)
				.texOffs(0, 43).addBox(-4.0F, -3.5F, -10.0F, 8.0F, 7.0F, 1.0F)
				.texOffs(54, 33).addBox(-4.0F, -5.1F, -3.5F, 8.0F, 1.0F, 7.0F)
				.texOffs(74, 43).addBox(-4.5F, -3.5F, -5.6F, 9.0F, 6.0F, 1.0F)
				.texOffs(46, 43).addBox(-4.0F, 4.1F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 51).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -4.5F, 9.5F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(10, 51).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(32, 58).addBox(-0.5F, 5.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -4.0F, -3.5F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0.15F))
				.texOffs(52, 19).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 7.0F, 6.0F)
				.texOffs(18, 51).addBox(-0.5F, -6.0F, -4.0F, 1.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -7.0F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-0.5F, -13.0F, 2.3F, 1.0F, 13.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(26, 19).addBox(-3.5F, -5.0F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(34, 33).addBox(-3.0F, -4.2F, -7.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(94, 43).addBox(-3.0F, -2.6F, -10.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(84, 33).addBox(-2.5F, 1.2F, -5.5F, 5.0F, 2.0F, 6.0F)
				.texOffs(98, 51).addBox(-0.5F, -7.0F, -3.0F, 1.0F, 2.0F, 4.0F)
				.texOffs(28, 51).addBox(-2.5F, -5.5F, -2.5F, 5.0F, 1.0F, 5.0F)
				.texOffs(0, 51).addBox(-3.9F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(0, 51).addBox(2.9F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -9.3F, -0.3F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(108, 51).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(26, 58).addBox(-1.0F, -7.0F, -0.6F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -4.8F, 0.4F, -0.1396F, 0.0F, -0.3142F));
		PartDefinition p8 = p6.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(108, 51).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(26, 58).addBox(-1.0F, -7.0F, -0.6F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -4.8F, 0.4F, -0.1396F, 0.0F, 0.3142F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(96, 19).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.25F))
				.texOffs(34, 43).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.15F))
				.texOffs(66, 51).addBox(-2.0F, 11.0F, -2.2F, 4.0F, 2.0F, 4.0F)
				.texOffs(82, 51).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-3.5F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(96, 19).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.25F))
				.texOffs(34, 43).addBox(-1.5F, 6.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.15F))
				.texOffs(66, 51).addBox(-2.0F, 11.0F, -2.2F, 4.0F, 2.0F, 4.0F)
				.texOffs(82, 51).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(3.5F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.15F))
				.texOffs(18, 43).addBox(-2.0F, 3.5F, -1.1F, 4.0F, 4.0F, 4.0F)
				.texOffs(112, 43).addBox(-1.5F, 7.0F, -0.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.15F))
				.texOffs(66, 51).addBox(-2.0F, 11.0F, -1.2F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-3.6F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.15F))
				.texOffs(18, 43).addBox(-2.0F, 3.5F, -1.1F, 4.0F, 4.0F, 4.0F)
				.texOffs(112, 43).addBox(-1.5F, 7.0F, -0.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.15F))
				.texOffs(66, 51).addBox(-2.0F, 11.0F, -1.2F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(3.6F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
