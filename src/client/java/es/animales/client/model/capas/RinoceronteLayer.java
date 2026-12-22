package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RinoceronteLayer {
	private RinoceronteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -7.0F, -11.0F, 13.0F, 13.0F, 22.0F)
				.texOffs(0, 71).addBox(-6.0F, -8.5F, -10.0F, 12.0F, 2.0F, 8.0F)
				.texOffs(32, 55).addBox(-6.0F, -6.5F, 10.0F, 12.0F, 11.0F, 3.0F)
				.texOffs(0, 35).addBox(-5.5F, -7.6F, -9.5F, 11.0F, 1.0F, 19.0F)
				.texOffs(82, 55).addBox(-6.0F, -6.0F, -11.6F, 12.0F, 10.0F, 1.0F)
				.texOffs(60, 35).addBox(-5.5F, 5.6F, -9.0F, 11.0F, 1.0F, 18.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(96, 81).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 13.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 90).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 55).addBox(-3.5F, -3.0F, -9.0F, 7.0F, 7.0F, 9.0F)
				.texOffs(64, 71).addBox(-3.0F, -1.5F, -13.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(6, 90).addBox(-1.0F, 4.0F, -13.6F, 2.0F, 2.0F, 1.0F)
				.texOffs(84, 71).addBox(-4.0F, -2.5F, -1.0F, 8.0F, 8.0F, 2.0F)
				.texOffs(52, 81).addBox(-3.8F, 1.0F, -8.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(52, 81).addBox(2.8F, 1.0F, -8.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(0, 81).addBox(-3.0F, -3.5F, -8.5F, 6.0F, 1.0F, 8.0F)
				.texOffs(104, 71).addBox(-3.9F, 0.0F, -8.0F, 1.0F, 3.0F, 7.0F)
				.texOffs(104, 71).addBox(2.9F, 0.0F, -8.0F, 1.0F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -11.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("horn", CubeListBuilder.create()
				.texOffs(84, 81).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(100, 81).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(12, 90).addBox(-0.5F, -9.0F, -0.2F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, -11.5F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("horn2", CubeListBuilder.create()
				.texOffs(108, 81).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(122, 81).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, -7.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(116, 81).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, -3.0F, -1.0F, -0.2618F, 0.0F, -0.4363F));
		PartDefinition p8 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(116, 81).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, -3.0F, -1.0F, -0.2618F, 0.0F, 0.4363F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(62, 55).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F)
				.texOffs(64, 81).addBox(-2.5F, -0.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(28, 81).addBox(-3.0F, 6.0F, -3.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-4.0F, 16.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(62, 55).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F)
				.texOffs(64, 81).addBox(-2.5F, -0.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(28, 81).addBox(-3.0F, 6.0F, -3.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(4.0F, 16.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(62, 55).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F)
				.texOffs(40, 71).addBox(-3.0F, -0.8F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(28, 81).addBox(-3.0F, 6.0F, -3.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-4.0F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(62, 55).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F)
				.texOffs(40, 71).addBox(-3.0F, -0.8F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(28, 81).addBox(-3.0F, 6.0F, -3.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(4.0F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
