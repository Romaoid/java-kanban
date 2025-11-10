public class Main {

    public static void main(String[] args) {
        System.out.println("Поехали!");

        Coach coach1 = new Coach("Фамилия", "Имя", "Отчество");
        Coach coach2 = new Coach("Smith", "John", "Johnson");

        Group groupChild = new Group("Children 10-12 year", Age.CHILD, 90);
        Group groupAdult = new Group("Adult people all years after 12", Age.ADULT, 60);

        TimeOfDay tenAM = new TimeOfDay(10,00);
        TimeOfDay elevenAM = new TimeOfDay(11, 00);
        TimeOfDay onePM = new TimeOfDay(13, 00);
        TimeOfDay halfToFourPM = new TimeOfDay(15, 30);

        TrainingSession session11 = new TrainingSession(groupChild, coach1, DayOfWeek.MONDAY, tenAM);
        TrainingSession session15 = new TrainingSession(groupChild, coach1, DayOfWeek.FRIDAY, elevenAM);
        TrainingSession session13 = new TrainingSession(groupChild, coach1, DayOfWeek.WEDNESDAY, onePM);
        TrainingSession session1111 = new TrainingSession(groupChild, coach1, DayOfWeek.MONDAY, elevenAM);

        TrainingSession session22 = new TrainingSession(groupAdult, coach2, DayOfWeek.TUESDAY, halfToFourPM);
        TrainingSession session21 = new TrainingSession(groupAdult, coach2, DayOfWeek.MONDAY, tenAM);
        TrainingSession session25 = new TrainingSession(groupAdult, coach1, DayOfWeek.FRIDAY, elevenAM);
        TrainingSession session2113 = new TrainingSession(groupAdult, coach2, DayOfWeek.MONDAY, onePM);


        Timetable timetable = new Timetable();
        timetable.addNewTrainingSession(session11);
        timetable.addNewTrainingSession(session13);
        timetable.addNewTrainingSession(session15);
        timetable.addNewTrainingSession(session22);
        timetable.addNewTrainingSession(session21);
        timetable.addNewTrainingSession(session25);
        timetable.addNewTrainingSession(session2113);
        timetable.addNewTrainingSession(session1111);

        timetable.showTrainings(DayOfWeek.MONDAY);
        //timetable.showTrainings(DayOfWeek.MONDAY,tenAM);



    }
}
