package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TapirLayer {
	private TapirLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -5.0F, -9.0F, 10.0F, 10.0F, 18.0F)
				.texOffs(56, 0).addBox(-5.0F, -5.0F, -2.0F, 10.0F, 7.0F, 10.0F, new CubeDeformation(0.15F))
				.texOffs(0, 28).addBox(-4.0F, -5.6F, -7.5F, 8.0F, 1.0F, 15.0F)
				.texOffs(0, 44).addBox(-4.5F, -4.0F, -9.6F, 9.0F, 7.0F, 1.0F)
				.texOffs(46, 28).addBox(-4.0F, 4.6F, -7.0F, 8.0F, 1.0F, 14.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(8, 52).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 8.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(90, 28).addBox(-3.0F, -3.5F, -7.0F, 6.0F, 7.0F, 7.0F)
				.texOffs(48, 44).addBox(-2.5F, -4.0F, -6.5F, 5.0F, 1.0F, 6.0F)
				.texOffs(36, 44).addBox(-3.4F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(36, 44).addBox(2.4F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(70, 44).addBox(-2.0F, 0.5F, -10.0F, 4.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 52).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, -3.5F, 0.0F, 0.0F, -0.2618F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 52).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, -3.5F, 0.0F, 0.0F, 0.2618F));
		PartDefinition p6 = p3.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(98, 44).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -10.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(110, 44).addBox(-1.8F, -1.5F, -1.8F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.3F))
				.texOffs(116, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
				.texOffs(84, 44).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 16.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(110, 44).addBox(-1.8F, -1.5F, -1.8F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.3F))
				.texOffs(116, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
				.texOffs(84, 44).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 16.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(116, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
				.texOffs(84, 44).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(116, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
				.texOffs(84, 44).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
