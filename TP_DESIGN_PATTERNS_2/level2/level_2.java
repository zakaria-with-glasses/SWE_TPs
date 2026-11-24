import java.util.ArrayList;
import java.util.List;

public class level_2 {
    public static void main(String[] args) {
        MissionGroup preparation = new MissionGroup("Preparation");
        preparation.add(new SimpleMission("Check fuel", 5));
        preparation.add(new SimpleMission("Load robots", 10));

        MissionGroup launch = new MissionGroup("Launch Operation");
        launch.add(preparation);
        launch.add(new SimpleMission("Deploy", 8));

        Mission mission = launch;
        mission.display("");
        System.out.println("Total duration: " + mission.getDuration() + " min");
    }
}

interface Mission {
    void display(String indent);
    int getDuration();
}

class SimpleMission implements Mission {
    private final String name;
    private final int duration;

    public SimpleMission(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + name + ": " + duration + " min");
    }

    @Override
    public int getDuration() { return duration; }
}

class MissionGroup implements Mission {
    private final String name;
    private final List<Mission> children = new ArrayList<>();

    public MissionGroup(String name) {
        this.name = name;
    }

    public void add(Mission mission) { children.add(mission); }
    public void remove(Mission mission) { children.remove(mission); }

    @Override
    public void display(String indent) {
        System.out.println(indent + name);
        for(Mission mission : children) mission.display(indent + "  ");
    }

    @Override
    public int getDuration() {
        int duration = 0;
        for(Mission mission : children) duration += mission.getDuration();
        return duration;
    }
}
