package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CeciliaLayer {
	private CeciliaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.593F, -1.4656F, 0.0F, 3.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 22.5344F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(13, 0).addBox(-1.5641F, -1.439F, -3.0F, 3.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0266F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-1.5145F, -1.3934F, -3.0F, 3.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0456F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(26, 7).addBox(-1.4476F, -1.3318F, -3.0F, 3.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0616F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 14).addBox(-1.5F, -1.5F, -2.25F, 3.0F, 2.0F, 3.0F)
				.texOffs(0, 20).addBox(-1.125F, -0.9F, -3.5F, 2.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(48, 14).addBox(-1.125F, -0.05F, -2.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.7F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(39, 0).addBox(-1.5994F, -1.4715F, 0.0F, 3.0F, 3.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -0.0059F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.5829F, -1.4562F, 0.0F, 3.0F, 3.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0152F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(13, 7).addBox(-1.5444F, -1.4209F, 0.0F, 3.0F, 3.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0354F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(39, 7).addBox(-1.4867F, -1.3677F, 0.0F, 3.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0532F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.4133F, -1.3003F, 0.0F, 3.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0675F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(13, 14).addBox(-1.2179F, -1.1205F, 0.0F, 2.5F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.1798F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(25, 14).addBox(-0.9795F, -0.9012F, 0.0F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.2193F, 2.6F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
