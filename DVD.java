public class DVD extends Item {
    private int duration;
    private String director;

    public DVD(String title, String author, int year, int duration, String director) {
        super(title, author, year);
        if (duration <= 0) throw new IllegalArgumentException("Некорректная продолжительность");
        this.duration = duration;
        this.director = director;
    }

    public int getDuration() { return duration; }
    public String getDirector() { return director; }

    @Override
    public String toString() {
        return super.toString() + ", Продолжительность: " + duration + " мин, Режиссёр: " + director;
    }
}