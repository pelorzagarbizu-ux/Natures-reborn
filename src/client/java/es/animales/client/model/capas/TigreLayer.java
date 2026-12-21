package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TigreLayer {
	private TigreLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -5.0F, -11.0F, 10.0F, 10.0F, 9.0F)
				.texOffs(38, 0).addBox(-4.5F, -4.5F, -2.0F, 9.0F, 9.0F, 7.0F)
				.texOffs(0, 19).addBox(-4.7F, -5.0F, 5.0F, 9.0F, 9.0F, 6.0F)
				.texOffs(30, 19).addBox(-3.5F, 3.5F, -7.0F, 7.0F, 2.0F, 12.0F, new CubeDeformation(0.03F))
				.texOffs(62, 54).addBox(-4.0F, -6.0F, -10.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(78, 54).addBox(1.0F, -6.0F, -10.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(80, 34).addBox(-5.2F, -4.5F, -12.0F, 10.0F, 7.0F, 2.0F)
				.texOffs(70, 45).addBox(-4.0F, -5.6F, -9.5F, 8.0F, 1.0F, 6.0F)
				.texOffs(34, 45).addBox(-4.5F, -4.0F, -11.6F, 9.0F, 7.0F, 1.0F)
				.texOffs(36, 54).addBox(-4.0F, 4.6F, -9.0F, 8.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(116, 19).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 11.0F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(68, 34).addBox(-1.3F, 0.0F, -1.3F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.2F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-4.5F, -4.0F, -7.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(104, 34).addBox(-5.5F, -0.5F, -6.0F, 2.0F, 5.0F, 4.0F)
				.texOffs(116, 34).addBox(3.5F, -0.5F, -6.0F, 2.0F, 5.0F, 4.0F)
				.texOffs(94, 54).addBox(-2.5F, 0.5F, -10.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(36, 61).addBox(-3.0F, -3.0F, -7.5F, 6.0F, 1.0F, 1.0F)
				.texOffs(8, 61).addBox(-7.0F, 1.0F, -6.5F, 14.0F, 3.0F, 0.0F)
				.texOffs(98, 45).addBox(-4.0F, -4.5F, -6.5F, 8.0F, 1.0F, 6.0F)
				.texOffs(0, 45).addBox(-4.9F, -0.5F, -6.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 45).addBox(3.9F, -0.5F, -6.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 8.5F, -12.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(110, 54).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(50, 61).addBox(-1.5F, -0.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(54, 61).addBox(0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 61).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, -3.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 61).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, -3.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(28, 34).addBox(-2.3F, 0.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(20, 54).addBox(-2.0F, 5.5F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(12, 45).addBox(-2.5F, 8.5F, -3.5F, 5.0F, 2.0F, 6.0F)
				.texOffs(0, 54).addBox(-2.3F, -0.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-3.0F, 13.5F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(48, 34).addBox(-2.3F, 0.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(20, 54).addBox(-2.0F, 5.5F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(12, 45).addBox(-2.5F, 8.5F, -3.5F, 5.0F, 2.0F, 6.0F)
				.texOffs(0, 54).addBox(-2.3F, -0.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(3.0F, 13.5F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(68, 19).addBox(-2.5F, -1.0F, -3.0F, 5.0F, 7.0F, 7.0F)
				.texOffs(54, 45).addBox(-1.8F, 5.5F, -1.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(12, 45).addBox(-2.5F, 9.5F, -3.0F, 5.0F, 2.0F, 6.0F)
				.texOffs(0, 34).addBox(-3.0F, -1.8F, -3.5F, 6.0F, 3.0F, 8.0F),
			PartPose.offsetAndRotation(-3.0F, 12.5F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(92, 19).addBox(-2.5F, -1.0F, -3.0F, 5.0F, 7.0F, 7.0F)
				.texOffs(54, 45).addBox(-1.8F, 5.5F, -1.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(12, 45).addBox(-2.5F, 9.5F, -3.0F, 5.0F, 2.0F, 6.0F)
				.texOffs(0, 34).addBox(-3.0F, -1.8F, -3.5F, 6.0F, 3.0F, 8.0F),
			PartPose.offsetAndRotation(3.0F, 12.5F, 7.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
