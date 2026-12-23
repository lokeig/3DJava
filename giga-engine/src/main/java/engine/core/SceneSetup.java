package engine.core;

import engine.lighting.AmbientLight;
import engine.lighting.DirectionalLight;
import engine.lighting.LightManager;
import engine.lighting.PointLight;
import engine.mesh.MeshMaker;
import engine.scene.Material;
import engine.scene.MaterialNode;
import engine.scene.Model;
import engine.scene.ModelManager;
import engine.scene.Texture;

public class SceneSetup {

    private static DirectionalLight directional1;
    private static DirectionalLight directional2;
    private static AmbientLight ambient;
    private static PointLight point;

    public static void init(LightManager lights, ModelManager models) {
        setupModels(models);
        setupLights(lights);
    }

    public static void update(float deltaTime, ModelManager models) {
        models.getModel("cube1").rotation().x += deltaTime;
        models.getModel("cube2").rotation().y += deltaTime;
        models.getModel("cube2").rotation().z += deltaTime;
    }

    private static void setupLights(LightManager lights) {
        directional1 = new DirectionalLight();
        directional2 = new DirectionalLight();

        directional1.direction().set(-0.7f, -1.0f, -0.5f);
        directional2.direction().set(0.5f, 0.7f, 1.0f);

        ambient = new AmbientLight();
        point = new PointLight();

        point.setRange(50.0f);

        lights.addDirectionalLight(directional1);
        lights.addDirectionalLight(directional2);
        lights.setAmbientLight(ambient);
    }

    private static void setupModels(ModelManager models) {
        MaterialNode ambient = new MaterialNode(0.1f);
        // MaterialNode diffuse = new MaterialNode(new
        // Texture("resources/textures/brickwall.jpg"));
        MaterialNode diffuse = new MaterialNode(1.0f);
        MaterialNode specular = new MaterialNode(0.5f);
        MaterialNode normalTexture = new MaterialNode(new Texture("resources/textures/normal.png"));
        MaterialNode normal = new MaterialNode(0.5f, 0.5f, 1.0f);

        Material defaultMat = new Material(ambient, diffuse, specular, normal, 32.0f);
        Material texturedMat = new Material(ambient, diffuse, specular, normalTexture, 32.0f);

        MaterialNode VespaDiffuse = new MaterialNode(new Texture("resources/textures/Vespa/T_Vespa_C.png"));
        MaterialNode VespaSpecular = new MaterialNode(new Texture("resources/textures/Vespa/T_Vespa_R.png"));
        MaterialNode VespaNormal = new MaterialNode(new Texture("resources/textures/Vespa/T_Vespa2_NM.png"));

        Material vespaMat = new Material(ambient, VespaDiffuse, VespaSpecular, VespaNormal, 32.0f);

        Model cube1 = new Model(MeshMaker.cube(), defaultMat);
        cube1.position().x = 5;

        Model cube2 = new Model(MeshMaker.cube(), texturedMat);
        cube2.position().x = -5;

        Model cube3 = new Model(MeshMaker.cube(), defaultMat);
        cube3.position().y = 5;

        Model cube4 = new Model(MeshMaker.cube(), defaultMat);
        cube4.position().y = -5;

        Model cube5 = new Model(MeshMaker.cube(), defaultMat);
        cube5.position().z = 5;

        Model cube6 = new Model(MeshMaker.cube(), defaultMat);
        cube6.position().z = -5;

        // List<MeshCombo> vespaMeshes = ObjLoader.load("giga-engine/src/main/java/resources/models/vespa.obj");

        // for (MeshCombo mesh : vespaMeshes) {
        //     if (mesh.getName().equals("mesh_0_1")) {
        //         models.addModel(mesh.getName(), new Model(mesh.getMesh(), vespaMat));
        //     } else {
        //         models.addModel(mesh.getName(), new Model(mesh.getMesh(), defaultMat));
        //     }
        // }

        models.addModel("cube1", cube1);
        models.addModel("cube2", cube2);
        models.addModel("cube3", cube3);
        models.addModel("cube4", cube4);
        models.addModel("cube5", cube5);
        models.addModel("cube6", cube6);
    }
}
