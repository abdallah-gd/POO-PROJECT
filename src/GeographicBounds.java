import java.util.ArrayList;

public class GeographicBounds {
    private double northBounds;
    private double eastBounds;
    private double westBounds;
    private double southBounds;

    public GeographicBounds(double northBounds, double eastBounds, double westBounds, double southBounds) {
        this.northBounds = northBounds;
        this.eastBounds = eastBounds;
        this.westBounds = westBounds;
        this.southBounds = southBounds;
    }

    @Override
    public String toString() {
        return "GeographicBounds{" +
                "northBounds=" + northBounds +
                ", eastBounds='" + eastBounds + '\'' +
                ", westBounds='" + westBounds + '\'' +
                ", southBounds=" + southBounds +
                '}';
    }

}


