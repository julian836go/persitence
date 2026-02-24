package model;

public class Movie {
    private String title;
    private String year;
    private String genre;
    private String synopsis;
    public Movie() {
    }
    public Movie(String title, String year, String genre, String synopsis) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.synopsis = synopsis;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getYear() {
        return year;
    }
    public void setYear(String year) {
        this.year = year;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public String getSynopsis() {
        return synopsis;
    }
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
    @Override
    public String toString() {
        return "Movie [title=" + this.title + ", year=" + this.year + ", genre=" + this.genre + ", synopsis=" + this.synopsis + "]";
    }
    
}
