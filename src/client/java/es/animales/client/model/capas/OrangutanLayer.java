package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrangutanLayer {
	private OrangutanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-5.0F, -11.0F, -3.5F, 10.0F, 11.0F, 7.0F)
				.texOffs(30, 31).addBox(-5.5F, -6.0F, -4.0F, 11.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-3.0F, -6.0F, -2.5F, 6.0F, 6.0F, 5.0F)
				.texOffs(32, 42).addBox(-2.0F, -3.5F, -4.5F, 4.0F, 3.0F, 2.0F)
				.texOffs(12, 42).addBox(-5.0F, -5.0F, -2.0F, 2.0F, 5.0F, 1.0F)
				.texOffs(12, 42).addBox(3.0F, -5.0F, -2.0F, 2.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 8.15F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 42).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 42).addBox(0.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 16.0F, 3.0F)
				.texOffs(44, 42).addBox(-1.5F, 15.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(22, 31).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 10.0F, 1.0F),
			PartPose.offsetAndRotation(-6.5F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("umbrella", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 0.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 16.0F, 3.0F)
				.texOffs(44, 42).addBox(-1.5F, 15.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(22, 31).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 10.0F, 1.0F),
			PartPose.offsetAndRotation(6.5F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(18, 42).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(18, 42).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.0F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
