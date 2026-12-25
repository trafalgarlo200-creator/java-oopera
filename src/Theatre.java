import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {
        Actor actor1 = new Actor("Иван", "Иванов", Gender.MALE, 180);
        Actor actor2 = new Actor("Анна", "Петрова", Gender.FEMALE, 168);
        Actor actor3 = new Actor("Сергей", "Сидоров", Gender.MALE, 175);

        Director director1 = new Director("Алексей", "Смирнов", Gender.MALE, 12);
        Director director2 = new Director("Елена", "Кузнецова", Gender.FEMALE, 7);

        Person musicAuthor = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Мариус", "Петипа", Gender.MALE);

        Show show = new Show(
                "Гамлет",
                150,
                director1,
                new ArrayList<>()
        );

        Opera opera = new Opera(
                "Евгений Онегин",
                180,
                director2,
                new ArrayList<>(),
                musicAuthor,
                "Либретто оперы о судьбе Евгения Онегина и Татьяны Лариной.",
                40
        );

        Ballet ballet = new Ballet(
                "Лебединое озеро",
                140,
                director1,
                new ArrayList<>(),
                musicAuthor,
                "Либретто балета о заколдованной принцессе Одетте и принце Зигфриде.",
                choreographer
        );

        show.addActor(actor1);
        show.addActor(actor2);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        System.out.println("\nАктёры спектакля «" + show.getTitle() + "»:");
        show.printActorsList();

        System.out.println("\nАктёры оперы «" + opera.getTitle() + "»:");
        opera.printActorsList();

        System.out.println("\nАктёры балета «" + ballet.getTitle() + "»:");
        ballet.printActorsList();

        System.out.println("\nЗамена актёра в спектакле «" + show.getTitle() + "»:");
        show.replaceActor("Петрова", actor3);
        show.printActorsList();

        System.out.println("\nПопытка заменить несуществующего актёра в опере:");
        opera.replaceActor("Миронов", actor1);

        System.out.println("\nЛибретто оперы:");
        opera.printLibretto();

        System.out.println("\nЛибретто балета:");
        ballet.printLibretto();
    }
}