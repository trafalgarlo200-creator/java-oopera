import java.util.ArrayList;
import java.util.Objects;

public class Show {
    private String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void printDirectorInfo() {
        System.out.println(this.director);
    }

    public void printActorsList() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor newActor) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Такой актёр уже добавлен в список!");
        } else {
            System.out.println("Актёр успешно добавлен в спектакль!");
            listOfActors.add(newActor);
        }
    }

    public void replaceActor(String oldActorSurname, Actor newActor) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if (Objects.equals(listOfActors.get(i).getSurname(), oldActorSurname)) {
                listOfActors.set(i, newActor);
                System.out.println("Актёр успешно заменён");
                return;
            }
        }
        System.out.println("Актёр с такой фамилией не найден");
    }
}
