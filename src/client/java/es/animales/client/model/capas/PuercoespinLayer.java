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
				.texOffs(106, 0).addBox(-3.0F, -3.0F, -7.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(38, 0).addBox(-3.5F, -3.5F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(62, 19).addBox(-3.0F, -3.0F, 3.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(76, 0).addBox(-2.5F, 3.0F, -6.0F, 5.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("quills", CubeListBuilder.create()
				.texOffs(80, 19).addBox(-3.0F, -9.0F, 0.0F, 6.0F, 9.0F, 0.0F)
				.texOffs(32, 19).addBox(-4.0F, -10.0F, 2.0F, 8.0F, 10.0F, 0.0F)
				.texOffs(0, 19).addBox(-4.0F, -11.0F, 4.0F, 8.0F, 11.0F, 0.0F)
				.texOffs(16, 19).addBox(-4.0F, -11.0F, 6.0F, 8.0F, 11.0F, 0.0F)
				.texOffs(48, 19).addBox(-3.5F, -10.0F, 8.0F, 7.0F, 10.0F, 0.0F)
				.texOffs(92, 19).addBox(-3.0F, -9.0F, 10.0F, 6.0F, 9.0F, 0.0F)
				.texOffs(0, 0).addBox(0.0F, -10.0F, 1.0F, 0.0F, 10.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, -4.0F, -1.0123F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_quills", CubeListBuilder.create()
				.texOffs(18, 0).addBox(0.0F, -8.0F, -4.0F, 0.0F, 8.0F, 10.0F)
				.texOffs(64, 0).addBox(0.0F, -6.0F, -2.0F, 0.0F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(-3.5F, -2.0F, 0.0F, 0.0F, 0.0F, -0.6632F));
		PartDefinition p4 = p1.addOrReplaceChild("left_quills", CubeListBuilder.create()
				.texOffs(18, 0).addBox(0.0F, -8.0F, -4.0F, 0.0F, 8.0F, 10.0F)
				.texOffs(64, 0).addBox(0.0F, -6.0F, -2.0F, 0.0F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(3.5F, -2.0F, 0.0F, 0.0F, 0.0F, 0.6632F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(104, 19).addBox(-2.0F, -2.5F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(12, 30).addBox(-1.5F, -0.5F, -6.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(84, 30).addBox(-2.5F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(84, 30).addBox(1.5F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(0, 30).addBox(-1.0F, -4.5F, -2.5F, 2.0F, 3.0F, 4.0F)
				.texOffs(24, 30).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(90, 30).addBox(-2.5F, -3.0F, -1.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(90, 30).addBox(1.5F, -3.0F, -1.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(36, 30).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(60, 30).addBox(-1.5F, 1.0F, -2.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(94, 30).addBox(-1.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(94, 30).addBox(0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(36, 30).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(60, 30).addBox(-1.5F, 1.0F, -2.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(94, 30).addBox(-1.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(94, 30).addBox(0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.6F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 30).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(72, 30).addBox(-1.5F, 1.0F, -2.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(94, 30).addBox(-1.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(94, 30).addBox(0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, 21.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 30).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(72, 30).addBox(-1.5F, 1.0F, -2.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(94, 30).addBox(-1.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(94, 30).addBox(0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, 21.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
