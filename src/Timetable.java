import java.util.*;
import java.util.Collections;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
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

    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMap = timetable.get(dayOfWeek);
        return treeMap.get(timeOfDay);
    }

    public ArrayList<CounterOfTrainings> getCountByCoaches() {
        if (timetable.isEmpty()) {
            return null;
        }

        HashMap <Coach, Integer> counterOfTrainings = new HashMap<>();

        for (DayOfWeek day : timetable.keySet()) {
            TreeMap<TimeOfDay, ArrayList<TrainingSession>> sessionsForDay = timetable.get(day);
            for (TimeOfDay time : sessionsForDay.keySet()) {
                ArrayList<TrainingSession> sessionsForHour = sessionsForDay.get(time);
                for (TrainingSession session : sessionsForHour) {
                    Coach coach = session.getCoach();
                    boolean mapHaveCoach = counterOfTrainings.containsKey(coach);
                    int counter;
                    if (mapHaveCoach) {
                        counter = counterOfTrainings.get(coach);
                    } else {
                        counter = 0;
                    }
                    counter++;
                    counterOfTrainings.put(coach, counter);
                }
            }
        }

        ArrayList<CounterOfTrainings> counterOfTrainingsSorted = new ArrayList<>();
        for (Coach coach : counterOfTrainings.keySet()) {
            int value = counterOfTrainings.get(coach);
            CounterOfTrainings counter = new CounterOfTrainings(coach, value);
            counterOfTrainingsSorted.add(counter);
        }
        Collections.sort(counterOfTrainingsSorted);

        return counterOfTrainingsSorted;
    }
}
