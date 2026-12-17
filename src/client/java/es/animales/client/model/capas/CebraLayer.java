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
				.texOffs(0, 0).addBox(-5.0F, -5.0F, -10.0F, 10.0F, 10.0F, 21.0F)
				.texOffs(76, 31).addBox(-4.5F, -5.5F, 8.0F, 9.0F, 9.0F, 3.0F)
				.texOffs(62, 0).addBox(-4.0F, -5.6F, -8.5F, 8.0F, 1.0F, 18.0F)
				.texOffs(12, 49).addBox(-4.5F, -4.0F, -10.6F, 9.0F, 7.0F, 1.0F)
				.texOffs(0, 31).addBox(-4.0F, 4.6F, -8.0F, 8.0F, 1.0F, 17.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(64, 49).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 11.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(100, 49).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(50, 31).addBox(-2.0F, -9.0F, -2.5F, 4.0F, 11.0F, 6.0F)
				.texOffs(108, 49).addBox(-0.5F, -5.0F, -4.5F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(70, 31).addBox(-0.5F, -11.0F, 2.5F, 1.0F, 11.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(100, 31).addBox(-2.5F, -4.0F, -6.0F, 5.0F, 5.0F, 7.0F)
				.texOffs(32, 49).addBox(-2.0F, -2.5F, -10.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(12, 60).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(26, 60).addBox(-3.2F, -8.0F, 0.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(26, 60).addBox(1.2F, -8.0F, 0.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(68, 49).addBox(-2.0F, -4.5F, -5.5F, 4.0F, 1.0F, 6.0F)
				.texOffs(88, 49).addBox(-2.9F, -2.0F, -5.0F, 1.0F, 2.0F, 5.0F)
				.texOffs(88, 49).addBox(1.9F, -2.0F, -5.0F, 1.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(20, 60).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.6F, -4.0F, 0.0F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p8 = p6.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(20, 60).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.6F, -4.0F, 0.0F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(114, 49).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 60).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-3.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(114, 49).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 60).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(3.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(114, 49).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(48, 49).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 14.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F)
				.texOffs(114, 49).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(48, 49).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 14.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
