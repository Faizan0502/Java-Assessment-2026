import Sun.Stars;
import Sun.Planet;
public class Satellite {
    public static void main(String[] args) {
        Stars s = new Stars();
        Planet p = new Planet();
        s.showStars();
        p.showPlanet();
        System.out.println("A satellite revolves around a planet.");
    }
}
