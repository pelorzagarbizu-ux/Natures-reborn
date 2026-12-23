package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraSabanaPiernasLayer {
	private ArmaduraSabanaPiernasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-4.4F, 8.4F, -2.5F, 9.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("q63", CubeListBuilder.create()
				.texOffs(39, 15).addBox(-2.2F, 0.0F, -0.3F, 4.5F, 6.5F, 0.5F)
				.texOffs(11, 30).addBox(-2.2F, 6.2F, -0.25F, 4.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 11.4F, -2.7F, -0.06F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("q64", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-2.5F, 0.0F, -0.2F, 5.0F, 7.0F, 0.5F)
				.texOffs(0, 30).addBox(-2.5F, 6.8F, -0.15F, 5.0F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 11.4F, 2.7F, 0.06F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.45F, -0.42F, -2.465F, 5.0F, 9.5F, 5.0F)
				.texOffs(0, 24).addBox(-2.55F, 7.98F, -2.565F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("q65", CubeListBuilder.create()
				.texOffs(40, 24).addBox(-1.8F, -1.4F, -0.6F, 3.5F, 3.0F, 1.0F)
				.texOffs(21, 30).addBox(-1.45F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F)
				.texOffs(23, 30).addBox(-0.35F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F)
				.texOffs(25, 30).addBox(0.75F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.58F, -2.365F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.45F, -0.4F, -2.5F, 5.0F, 9.5F, 5.0F)
				.texOffs(20, 24).addBox(-2.55F, 8.0F, -2.6F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("q66", CubeListBuilder.create()
				.texOffs(49, 24).addBox(-1.8F, -1.4F, -0.6F, 3.5F, 3.0F, 1.0F)
				.texOffs(27, 30).addBox(-1.45F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F)
				.texOffs(29, 30).addBox(-0.35F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F)
				.texOffs(31, 30).addBox(0.75F, 1.4F, -0.55F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.6F, -2.4F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
