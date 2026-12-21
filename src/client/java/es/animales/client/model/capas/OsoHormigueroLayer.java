package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoHormigueroLayer {
	private OsoHormigueroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -8.0F, 7.0F, 8.0F, 9.0F)
				.texOffs(80, 0).addBox(-3.2F, -3.8F, 1.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(100, 17).addBox(-2.5F, -4.6F, -6.5F, 5.0F, 1.0F, 6.0F)
				.texOffs(20, 29).addBox(-3.0F, -3.0F, -8.6F, 6.0F, 5.0F, 1.0F)
				.texOffs(0, 29).addBox(-2.5F, 3.6F, -6.0F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(32, 0).addBox(0.0F, -2.0F, 0.0F, 0.0F, 2.0F, 14.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 9.0F)
				.texOffs(60, 0).addBox(0.0F, 1.5F, 0.0F, 0.0F, 6.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(68, 17).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(50, 17).addBox(-1.0F, -1.0F, -11.0F, 2.0F, 2.0F, 7.0F)
				.texOffs(74, 29).addBox(-1.5F, -2.5F, -3.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(98, 29).addBox(-2.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(98, 29).addBox(1.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -8.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(34, 29).addBox(-0.5F, -0.3F, -6.0F, 1.0F, 0.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, -10.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(112, 29).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.8F, -2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(112, 29).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.8F, -2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(26, 17).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(86, 29).addBox(-1.5F, 9.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(104, 29).addBox(-1.5F, 8.5F, 1.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 29).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-2.2F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(26, 17).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(86, 29).addBox(-1.5F, 9.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(104, 29).addBox(-1.5F, 8.5F, 1.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 29).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(2.2F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(60, 29).addBox(-1.5F, 9.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(84, 17).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(60, 29).addBox(-1.5F, 9.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(84, 17).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.2F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
