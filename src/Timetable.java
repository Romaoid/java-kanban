import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
//        if (isCoachBuzy(trainingSession)) {
//            System.out.println("В это время тренер уже ведет занятие");
//            return;
//        }

        TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMap;
        ArrayList<TrainingSession> trainingSessionList;
        if (timetable.containsKey(trainingSession.getDayOfWeek())) {
            treeMap = timetable.get(trainingSession.getDayOfWeek());
            if (treeMap.containsKey(trainingSession.getTimeOfDay())) {
                trainingSessionList = treeMap.get(trainingSession.getTimeOfDay());
            } else {
                trainingSessionList = new ArrayList<>();
            }
        } else {
            treeMap = new TreeMap<>();
            trainingSessionList = new ArrayList<>();
        }
        trainingSessionList.add(trainingSession);
        treeMap.put(trainingSession.getTimeOfDay(), trainingSessionList);
        timetable.put(trainingSession.getDayOfWeek(), treeMap);
    }

    private boolean isCoachBuzy(TrainingSession trainingSession) {
        ArrayList<TrainingSession> trainingSessionList =
                getTrainingSessionsForDayAndTime(trainingSession.getDayOfWeek(), trainingSession.getTimeOfDay());
        if (trainingSessionList == null) {
            return false;
        }
        for (TrainingSession session : trainingSessionList) {
            if (session.getCoach().equals(trainingSession.getCoach())) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMap = timetable.get(dayOfWeek);
        return treeMap.get(timeOfDay);
    }

    public void showTrainings(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> sessionForDay = getTrainingSessionsForDay(dayOfWeek);
        if (sessionForDay == null) {
            System.out.println("Тренировок нет");
        } else {
            for (ArrayList<TrainingSession> sessionForCurrentTime : sessionForDay.values()) {
                for (TrainingSession session : sessionForCurrentTime) {
                    System.out.println(session);
                    System.out.println();
                }
            }
        }
    }

    public void showTrainings(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        ArrayList<TrainingSession> sessionForCurrentTime =
                getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay);
        if (sessionForCurrentTime == null) {
            System.out.println("Тренировок нет");
        } else {
            for (TrainingSession session : sessionForCurrentTime) {
                System.out.println(session);
                System.out.println();
            }
        }
    }

}
