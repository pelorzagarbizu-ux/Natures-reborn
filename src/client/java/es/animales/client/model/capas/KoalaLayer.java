package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KoalaLayer {
	private KoalaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -5.5F, -5.0F, 9.0F, 9.0F, 10.0F)
				.texOffs(38, 0).addBox(-5.0F, -4.0F, -4.0F, 10.0F, 7.0F, 8.0F, new CubeDeformation(0.1F))
				.texOffs(0, 19).addBox(-4.0F, -6.3F, -4.0F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(60, 19).addBox(-3.5F, 2.5F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.06F))
				.texOffs(106, 37).addBox(-4.0F, 1.0F, -5.6F, 8.0F, 3.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(34, 19).addBox(-5.0F, -3.5F, 2.0F, 10.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(34, 29).addBox(-5.5F, -2.0F, -4.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(34, 29).addBox(4.5F, -2.0F, -4.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 19).addBox(-3.5F, -6.1F, -3.5F, 7.0F, 1.0F, 7.0F)
				.texOffs(42, 37).addBox(-4.0F, -4.5F, -5.6F, 8.0F, 5.0F, 1.0F)
				.texOffs(62, 29).addBox(-3.5F, 2.1F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.12F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-5.5F, -5.0F, -5.0F, 11.0F, 9.0F, 6.0F)
				.texOffs(18, 44).addBox(-4.0F, 1.5F, -5.5F, 8.0F, 2.0F, 1.0F)
				.texOffs(94, 37).addBox(-2.0F, -0.5F, -6.8F, 4.0F, 3.0F, 2.0F)
				.texOffs(0, 44).addBox(-3.0F, 3.3F, -5.3F, 6.0F, 1.0F, 3.0F)
				.texOffs(54, 29).addBox(-6.3F, -1.0F, -3.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(54, 29).addBox(5.3F, -1.0F, -3.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(16, 37).addBox(-4.0F, -5.5F, -4.5F, 8.0F, 1.0F, 5.0F)
				.texOffs(44, 29).addBox(-5.9F, -0.5F, -4.0F, 1.0F, 4.0F, 4.0F)
				.texOffs(44, 29).addBox(4.9F, -0.5F, -4.0F, 1.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(88, 29).addBox(-3.5F, -4.5F, -1.0F, 7.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-5.0F, -3.5F, -1.5F, 0.0F, 0.0F, -0.8727F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(88, 29).addBox(-3.5F, -4.5F, -1.0F, 7.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(5.0F, -3.5F, -1.5F, 0.0F, 0.0F, 0.8727F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(106, 29).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(78, 37).addBox(-2.0F, 6.4F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(46, 44).addBox(-1.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 44).addBox(-0.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 44).addBox(0.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.4F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(18, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(106, 29).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(78, 37).addBox(-2.0F, 6.4F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(46, 44).addBox(-1.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 44).addBox(-0.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 44).addBox(0.5F, 7.4F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.4F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 3.0F, 5.0F)
				.texOffs(0, 37).addBox(-2.0F, 2.5F, -1.5F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(60, 37).addBox(-2.0F, 5.4F, -2.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(36, 44).addBox(-1.5F, 6.4F, -3.1F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.9F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 3.0F, 5.0F)
				.texOffs(0, 37).addBox(-2.0F, 2.5F, -1.5F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(60, 37).addBox(-2.0F, 5.4F, -2.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(36, 44).addBox(-1.5F, 6.4F, -3.1F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.9F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
