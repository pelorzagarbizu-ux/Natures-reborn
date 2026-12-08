package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PuercoespinLayer {
	private PuercoespinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(18, 0).addBox(-3.0F, -2.5F, -4.5F, 6.0F, 5.0F, 9.0F)
				.texOffs(16, 15).addBox(-2.0F, -3.1F, -3.0F, 4.0F, 1.0F, 6.0F)
				.texOffs(26, 29).addBox(-2.5F, -1.5F, -5.1F, 5.0F, 2.0F, 1.0F)
				.texOffs(0, 23).addBox(-2.0F, 2.1F, -2.5F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("quills", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-4.0F, -8.0F, 0.0F, 8.0F, 8.0F, 0.0F)
				.texOffs(36, 15).addBox(-3.5F, -7.0F, 3.0F, 7.0F, 7.0F, 0.0F)
				.texOffs(18, 23).addBox(-3.0F, -6.0F, 6.0F, 6.0F, 6.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, -3.0F, -0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_quills", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, -6.0F, -4.0F, 0.0F, 6.0F, 9.0F),
			PartPose.offsetAndRotation(-3.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p4 = p1.addOrReplaceChild("left_quills", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, -6.0F, -4.0F, 0.0F, 6.0F, 9.0F),
			PartPose.offsetAndRotation(3.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(48, 23).addBox(-1.5F, -2.5F, -3.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(20, 29).addBox(-2.4F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(20, 29).addBox(1.4F, 0.0F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 29).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(30, 23).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(38, 29).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -2.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(38, 29).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(10, 29).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 20.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(10, 29).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 20.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(10, 29).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 20.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(40, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(10, 29).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 20.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
