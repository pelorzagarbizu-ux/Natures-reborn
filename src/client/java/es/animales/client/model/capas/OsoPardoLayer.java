package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoPardoLayer {
	private OsoPardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -8.5F, 13.0F, 12.0F, 17.0F)
				.texOffs(28, 44).addBox(-5.5F, -7.1F, -8.0F, 11.0F, 3.0F, 8.0F)
				.texOffs(60, 0).addBox(-5.5F, -6.6F, -7.0F, 11.0F, 1.0F, 14.0F)
				.texOffs(32, 56).addBox(-6.0F, -5.0F, -9.1F, 12.0F, 8.0F, 1.0F)
				.texOffs(24, 29).addBox(-5.5F, 4.6F, -6.5F, 11.0F, 1.0F, 13.0F)
				.texOffs(0, 56).addBox(-4.5F, -8.0F, -7.0F, 9.0F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, 0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(90, 66).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 8.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(72, 29).addBox(-5.0F, -4.5F, -6.0F, 10.0F, 8.0F, 6.0F)
				.texOffs(0, 66).addBox(-3.5F, -5.0F, -5.5F, 7.0F, 1.0F, 5.0F)
				.texOffs(108, 56).addBox(-5.4F, 0.0F, -5.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(108, 56).addBox(4.4F, 0.0F, -5.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(24, 66).addBox(-2.5F, 0.5F, -9.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(72, 66).addBox(-3.5F, 0.5F, -6.5F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.1F))
				.texOffs(66, 44).addBox(-6.0F, -3.5F, -3.0F, 12.0F, 8.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(40, 66).addBox(-6.4F, 0.5F, -5.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(40, 66).addBox(4.4F, 0.5F, -5.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(48, 66).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(62, 66).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, -4.5F, -3.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(62, 66).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, -4.5F, -3.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 56).addBox(-3.3F, -1.5F, -3.3F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.2F))
				.texOffs(0, 29).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(82, 56).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(96, 44).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.9F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 56).addBox(-3.3F, -1.5F, -3.3F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.2F))
				.texOffs(0, 29).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(82, 56).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(96, 44).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.9F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 5.0F, 7.0F)
				.texOffs(0, 29).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(82, 56).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(96, 44).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.9F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 5.0F, 7.0F)
				.texOffs(0, 29).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(82, 56).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(96, 44).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.9F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
