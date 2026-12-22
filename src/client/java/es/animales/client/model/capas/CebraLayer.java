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
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -5.0F, 9.0F, 9.0F, 10.0F)
				.texOffs(70, 0).addBox(-5.0F, -5.0F, -9.0F, 10.0F, 10.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(38, 0).addBox(-5.0F, -5.5F, 3.5F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(0, 46).addBox(-4.0F, -6.3F, 4.5F, 8.0F, 1.0F, 4.0F)
				.texOffs(84, 39).addBox(-2.0F, -6.0F, -8.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(72, 19).addBox(-3.5F, 3.9F, -5.0F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(48, 31).addBox(-3.5F, -4.5F, 9.3F, 7.0F, 7.0F, 1.0F)
				.texOffs(64, 31).addBox(-3.5F, -3.5F, -10.0F, 7.0F, 7.0F, 1.0F)
				.texOffs(0, 31).addBox(-3.5F, -5.1F, -3.5F, 7.0F, 1.0F, 7.0F)
				.texOffs(106, 31).addBox(-4.0F, -3.5F, -5.6F, 8.0F, 6.0F, 1.0F)
				.texOffs(80, 31).addBox(-3.5F, 4.1F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(60, 39).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -4.5F, 9.5F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(38, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(54, 46).addBox(-0.5F, 5.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-2.5F, -4.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.15F))
				.texOffs(24, 19).addBox(-2.0F, -10.0F, -2.5F, 4.0F, 7.0F, 5.0F)
				.texOffs(54, 39).addBox(-0.5F, -6.0F, -4.0F, 1.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -7.0F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(100, 0).addBox(-0.5F, -13.0F, 2.3F, 1.0F, 13.0F, 2.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -4.0F, -3.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(104, 19).addBox(-2.5F, -3.2F, -7.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 39).addBox(-2.5F, -2.6F, -10.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(28, 31).addBox(-2.0F, 1.2F, -5.5F, 4.0F, 2.0F, 6.0F)
				.texOffs(102, 39).addBox(-0.5F, -6.0F, -3.0F, 1.0F, 2.0F, 4.0F)
				.texOffs(64, 39).addBox(-2.5F, -4.5F, -2.5F, 5.0F, 1.0F, 5.0F)
				.texOffs(28, 39).addBox(-3.4F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(28, 39).addBox(2.4F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -9.3F, -0.3F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(112, 39).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(48, 46).addBox(-1.0F, -7.0F, -0.6F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -3.8F, 0.4F, -0.1396F, 0.0F, -0.3142F));
		PartDefinition p8 = p6.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(112, 39).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F)
				.texOffs(48, 46).addBox(-1.0F, -7.0F, -0.6F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -3.8F, 0.4F, -0.1396F, 0.0F, 0.3142F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(60, 19).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.25F))
				.texOffs(46, 39).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.15F))
				.texOffs(24, 46).addBox(-1.5F, 11.0F, -1.7F, 3.0F, 2.0F, 3.0F)
				.texOffs(36, 46).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-3.1F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(60, 19).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.25F))
				.texOffs(46, 39).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.15F))
				.texOffs(24, 46).addBox(-1.5F, 11.0F, -1.7F, 3.0F, 2.0F, 3.0F)
				.texOffs(36, 46).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(3.1F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.15F))
				.texOffs(16, 39).addBox(-1.5F, 3.5F, -0.6F, 3.0F, 4.0F, 3.0F)
				.texOffs(120, 39).addBox(-1.0F, 7.0F, 0.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.15F))
				.texOffs(24, 46).addBox(-1.5F, 11.0F, -0.7F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-3.2F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.15F))
				.texOffs(16, 39).addBox(-1.5F, 3.5F, -0.6F, 3.0F, 4.0F, 3.0F)
				.texOffs(120, 39).addBox(-1.0F, 7.0F, 0.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.15F))
				.texOffs(24, 46).addBox(-1.5F, 11.0F, -0.7F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(3.2F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
