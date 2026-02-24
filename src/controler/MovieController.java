package controler;

import java.util.ArrayList;
import java.util.List;

import model.Movie;
import util.FileManagement;

public class MovieController {
    Movie movie;
    FileManagement fm;
    public boolean createMovie(String title, String year, String genre, String synopsis){
        movie = new Movie();
        movie.setTitle(title);
        movie.setYear(year);
        movie.setGenre(genre);
        movie.setSynopsis(synopsis);
        if (movie.getTitle().equals(title)&&movie.getYear().equals(year)&&movie.getGenre().equals(genre)&&movie.getSynopsis().equals(synopsis)){
            return true;
            
        }else{
            return false;
        }
    
    }
    public boolean saveInformationMovie(String fileName,String data){
        fm = new FileManagement();
        if (fm.createFile(fileName)) {
            fm.writeFiles(fileName, data);
            return true;
        } else {
            return false;            
        }
    }
    public String showInformationMovie(){
        return movie.toString();
    }
    public List<Movie> getMoviesFromFile(String fileName){
        fm = new FileManagement();
        List<String> lines = fm.readFile(fileName);
        List<Movie> movies = new ArrayList<>();
        for (String line : lines) {
            Movie movie = parseMovie(line);
            if(movie!=null){
                movies.add(movie);
            }
        }
        return movies;
        
    }
    private Movie parseMovie(String line) {
        if (line.startsWith("Movie")) {
            Movie movie = new Movie();
            //COMO ESTRUCTURAR EL ARCHIVO
            //
            // linesubstring permite tomar una parte de un string 
            //donde incia donde termina
            //line.indexOf("[") + 1 sirve para buscar en una cadena y devuelve la posicion donde se encuentra
            // .split (",") que haga un salto de linea cada , del string 
            String[] parts = line.substring(line.indexOf("[") + 1, line.indexOf("]")).split(", ");
            for (String part : parts) {
                String[] keyValue = part.split("=");
                switch (keyValue[0]) {
                    case "title":
                        movie.setTitle(keyValue[1]);
                        break;
                    case "year":
                        movie.setYear((keyValue[1]));
                        break;
                    case "genre":
                        movie.setGenre(keyValue[1]);
                        break;
                    case "synopsis":
                        movie.setSynopsis(keyValue[1]);
                        break;
                }
            }
            return movie;
        }
        return null;
    }
    public boolean deleteInformation(String title){
        fm = new FileManagement();
      
        return fm.deleteline("movies", title);
    }
    public boolean updateInformation(String oldTitle, String title, String year, String genre, String synopsis){
        movie = new Movie();
        movie.setTitle(title);
        movie.setYear(year);
        movie.setGenre(genre);
        movie.setSynopsis(synopsis);
        fm = new FileManagement();
        return fm.updateLine("movies", oldTitle, movie.toString());
    }
}
