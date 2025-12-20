package br.com.dio.desafio.dominio;

public class Course extends Content{

    private int duration;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public double calculateXP() {
        return Content.DEFAULT_XP * duration;
    }

    @Override
    public String toString() {
        return "Course{" +
                "title='" + this.getTitle() + '\'' +
                ", description='" + this.getDescription() + '\'' +
                ", duration=" + duration +
                '}';
    }
}
