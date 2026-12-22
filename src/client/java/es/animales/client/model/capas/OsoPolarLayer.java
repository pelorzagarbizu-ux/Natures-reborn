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
				.texOffs(0, 0).addBox(-6.0F, -5.5F, -10.0F, 12.0F, 11.0F, 20.0F)
				.texOffs(64, 0).addBox(-5.0F, -6.1F, -8.5F, 10.0F, 1.0F, 17.0F)
				.texOffs(0, 48).addBox(-5.5F, -4.5F, -10.6F, 11.0F, 8.0F, 1.0F)
				.texOffs(0, 31).addBox(-5.0F, 5.1F, -8.0F, 10.0F, 1.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 57).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(72, 31).addBox(-3.5F, -3.0F, -7.0F, 7.0F, 6.0F, 7.0F)
				.texOffs(56, 48).addBox(-3.0F, -3.5F, -6.5F, 6.0F, 1.0F, 6.0F)
				.texOffs(44, 48).addBox(-3.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(44, 48).addBox(2.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(102, 48).addBox(-1.5F, 0.0F, -11.0F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 57).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(22, 57).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.0F, -3.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(22, 57).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.0F, -3.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(24, 48).addBox(-2.8F, -1.5F, -2.8F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.2F))
				.texOffs(52, 31).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(80, 48).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(24, 48).addBox(-2.8F, -1.5F, -2.8F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.2F))
				.texOffs(52, 31).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(80, 48).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(100, 31).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 5.0F, 6.0F)
				.texOffs(52, 31).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(80, 48).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(100, 31).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 5.0F, 6.0F)
				.texOffs(52, 31).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(80, 48).addBox(-2.5F, 9.0F, -3.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
