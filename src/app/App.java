import java.util.List;
import java.util.Scanner;

import controler.MovieController;
import model.Movie;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in, "UTF-8");
        MovieController movieController = new MovieController();
        int opcion = 0;
        String menu ="""
                1. save information
                2. delete informaction
                3. update informacion
                4. exit
                """;
        System.out.println("enter the opcion\n"+menu);
        opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
            String title, genre, synopsis;
            String year;
            System.out.println("input the movie title");
            title = sc.nextLine();
            System.out.println("input the movie year");
            year = sc.nextLine();
            System.out.println("input the movie genre");
            genre = sc.nextLine();
            System.out.println("input the movie synopsis");
            synopsis = sc.nextLine();

            if(movieController.createMovie(title, year, genre, synopsis)){
                if(movieController.saveInformationMovie("movies", movieController.showInformationMovie())){
                    System.out.println("The movie was created successfully");
                }
                else {
                    System.out.println("The movie was not created");
                }
            }
            else {
                System.out.println("The movie was not created");
            }

            List<Movie> movies = movieController.getMoviesFromFile("movies");

            for (Movie movie : movies) {
                System.out.println(movie);
            }    
                break;
            case 2:
                System.out.println("enter the title of the movie to be deleted");
                title = sc.nextLine();
                if(movieController.deleteInformation(title)){
                    System.out.println("movie successfully deleted");
                }else{
                    System.out.println("undeleted movie");
                }
                break;
            case 3:
                System.out.println("enter the old title of the movie to be updated");
                String oldTitle = sc.nextLine();
                System.out.println("input the new movie title");
                title = sc.nextLine();
                System.out.println("input the new movie year");
                year = sc.nextLine();
                System.out.println("input the new movie genre");
                genre = sc.nextLine();
                System.out.println("input the new movie synopsis");
                synopsis = sc.nextLine();
                if(movieController.updateInformation(oldTitle, title, year, genre, synopsis)){
                    System.out.println("movie successfully updated");
                }else{
                    System.out.println("movie not updated");
                }
                break;
            default:
                break;
        }

        

    }
}
