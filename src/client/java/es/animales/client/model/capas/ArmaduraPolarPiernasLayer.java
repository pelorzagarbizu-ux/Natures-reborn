package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraPolarPiernasLayer {
	private ArmaduraPolarPiernasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-4.45F, 8.0F, -2.5F, 9.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -0.42F, -2.465F, 5.0F, 10.0F, 5.0F)
				.texOffs(0, 25).addBox(-2.55F, 9.18F, -2.565F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("q23", CubeListBuilder.create()
				.texOffs(40, 25).addBox(-2.0F, -1.6F, -0.7F, 4.0F, 3.5F, 1.0F)
				.texOffs(0, 31).addBox(-0.9F, -0.7F, -1.0F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.98F, -2.465F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("q24", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-1.1F, 0.0F, -2.4F, 1.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 0.38F, 0.035F, 0.0F, 0.0F, 0.12F));
		PartDefinition p8 = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.5F, -0.4F, -2.5F, 5.0F, 10.0F, 5.0F)
				.texOffs(20, 25).addBox(-2.55F, 9.2F, -2.6F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("q25", CubeListBuilder.create()
				.texOffs(50, 25).addBox(-2.0F, -1.6F, -0.7F, 4.0F, 3.5F, 1.0F)
				.texOffs(5, 31).addBox(-0.9F, -0.7F, -1.0F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("q26", CubeListBuilder.create()
				.texOffs(40, 15).addBox(0.1F, 0.0F, -2.4F, 1.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 0.4F, 0.0F, 0.0F, 0.0F, -0.12F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
