package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoPolarLayer {
	private OsoPolarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -10.0F, 13.0F, 12.0F, 20.0F)
				.texOffs(66, 0).addBox(-5.5F, -6.6F, -8.5F, 11.0F, 1.0F, 17.0F)
				.texOffs(0, 61).addBox(-6.0F, -5.0F, -10.6F, 12.0F, 8.0F, 1.0F)
				.texOffs(0, 32).addBox(-5.5F, 4.6F, -8.0F, 11.0F, 1.0F, 16.0F)
				.texOffs(58, 49).addBox(-5.0F, -7.0F, 1.0F, 10.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 70).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(78, 32).addBox(-4.5F, -4.0F, -7.0F, 9.0F, 7.0F, 7.0F)
				.texOffs(88, 61).addBox(-3.0F, -4.5F, -6.5F, 6.0F, 1.0F, 6.0F)
				.texOffs(76, 61).addBox(-4.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(76, 61).addBox(3.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(112, 61).addBox(-2.0F, 0.0F, -11.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(94, 49).addBox(-5.5F, -3.0F, -3.0F, 11.0F, 7.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(14, 70).addBox(-5.9F, 0.0F, -5.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(14, 70).addBox(3.9F, 0.0F, -5.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 70).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(30, 70).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, -4.0F, -3.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(30, 70).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, -4.0F, -3.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(26, 61).addBox(-3.3F, -1.5F, -3.3F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.2F))
				.texOffs(54, 32).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(50, 61).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(28, 49).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.9F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(26, 61).addBox(-3.3F, -1.5F, -3.3F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.2F))
				.texOffs(54, 32).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(50, 61).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(28, 49).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.9F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 5.0F, 7.0F)
				.texOffs(54, 32).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(50, 61).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(28, 49).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.9F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 5.0F, 7.0F)
				.texOffs(54, 32).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F)
				.texOffs(50, 61).addBox(-3.0F, 9.0F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(28, 49).addBox(-3.5F, 7.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.9F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
