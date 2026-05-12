public class Sismo {
    private String Region;
    private String Epicentro;
    private float Magnitud;

    public Sismo(String Region, String Epicentro, float Magnitud) {
        this.Region = Region;
        this.Epicentro = Epicentro;
        this.Magnitud = Magnitud;
    }

    @Override
    public String toString() {
        return "[Región: " + Region + " | Epicentro: " + Epicentro + " | Magnitud: " + Magnitud + "]";
    }
}
