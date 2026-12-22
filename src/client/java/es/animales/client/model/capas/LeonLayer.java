package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeonLayer {
	private LeonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-4.5F, -4.0F, -10.0F, 9.0F, 9.0F, 9.0F)
				.texOffs(72, 0).addBox(-4.0F, -3.5F, -1.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(80, 19).addBox(-4.2F, -3.8F, 7.0F, 8.0F, 8.0F, 5.0F)
				.texOffs(0, 19).addBox(-4.0F, -4.6F, -8.0F, 8.0F, 1.0F, 14.0F)
				.texOffs(0, 47).addBox(-3.5F, -4.6F, -8.5F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(26, 47).addBox(-4.0F, -3.0F, -10.6F, 8.0F, 6.0F, 1.0F)
				.texOffs(66, 47).addBox(-3.5F, 4.6F, -8.0F, 7.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane_body", CubeListBuilder.create()
				.texOffs(44, 19).addBox(-5.0F, -5.5F, -11.0F, 10.0F, 5.0F, 8.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 11.5F, -0.9599F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(72, 54).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(112, 47).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(16, 54).addBox(-4.0F, 0.0F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(16, 54).addBox(3.0F, 0.0F, -4.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(24, 54).addBox(-3.0F, -3.6F, -4.5F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 47).addBox(-3.0F, -4.0F, -4.5F, 6.0F, 1.0F, 5.0F)
				.texOffs(56, 47).addBox(-3.9F, -0.5F, -4.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(56, 47).addBox(2.9F, -0.5F, -4.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(44, 54).addBox(-2.0F, 0.0F, -3.8F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(82, 54).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.6F, -3.3F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(82, 54).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.6F, -3.3F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -6.5F, -2.5F, 12.0F, 13.0F, 6.0F)
				.texOffs(74, 34).addBox(-5.0F, 5.0F, -3.5F, 10.0F, 3.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(46, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 54).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 2.0F, 4.0F)
				.texOffs(60, 54).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-3.0F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(46, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 54).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 2.0F, 4.0F)
				.texOffs(60, 54).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(3.0F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(58, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(44, 47).addBox(-1.5F, 4.0F, -1.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 54).addBox(-2.0F, 8.0F, -1.8F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(58, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(44, 47).addBox(-1.5F, 4.0F, -1.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 54).addBox(-2.0F, 8.0F, -1.8F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
