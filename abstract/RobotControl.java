
abstract class RobotModule {

    final int moduleId;
    String moduleName;

    RobotModule(int moduleId, String moduleName) {
        this.moduleId = moduleId;
        this.moduleName = moduleName;
    }

    void initialize() {
        System.out.println(moduleName +
            " module initialized");
    }

    abstract void executeOperation();

    void displayModule() {
        System.out.println("Module ID: " + moduleId);
        System.out.println("Module Name: " + moduleName);
    }
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id, "Navigation");
    }

    @Override
    void executeOperation() {
        System.out.println("Robot navigation started");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id, "Object Detection");
    }

    @Override
    void executeOperation() {
        System.out.println("Object detection started");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id, "Obstacle Avoidance");
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle avoidance started");
    }
}

public class RobotControl {
    public static void main(String[] args) {

        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);

        r1.displayModule();
        r1.initialize();
        r1.executeOperation();

        System.out.println();

        r2.displayModule();
        r2.initialize();
        r2.executeOperation();

        System.out.println();

        r3.displayModule();
        r3.initialize();
        r3.executeOperation();
    }
}
