import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.TreeMap;

public class TimetableTest {
    static Coach coachIvan;
    static Coach coach;
    static Group groupChild;
    static Group groupAdult;

    @BeforeEach
    void beforeEach(){
        coach = new Coach("Васильев", "Николай", "Сергеевич");
        coachIvan = new Coach("Иванов", "Иван", "Иванович");
        groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
    }

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        TrainingSession singleTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        //Проверить, что за понедельник вернулось одно занятие

        TreeMap<TimeOfDay, ArrayList<TrainingSession>> testMapFromGet =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        ArrayList<TrainingSession> testList = new ArrayList<>();
        testList.add(singleTrainingSession);
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> testMapByUser = new TreeMap<>();
        testMapByUser.put(new TimeOfDay(13, 0),testList);

        assertEquals(testMapFromGet, testMapByUser);

        //Проверить, что за вторник не вернулось занятий
        testMapFromGet = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertNull(testMapFromGet);
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> testMapFromGet =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        ArrayList<TrainingSession> testList13 = new ArrayList<>();
        testList13.add(mondayChildTrainingSession);
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> testMapByUser = new TreeMap<>();
        testMapByUser.put(new TimeOfDay(13, 0),testList13);

        assertEquals(testMapFromGet, testMapByUser);

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        testMapFromGet = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        ArrayList<TrainingSession> testList20 = new ArrayList<>();
        testList20.add(thursdayAdultTrainingSession);

        testList13.clear();
        testList13.add(thursdayChildTrainingSession);

        testMapByUser.clear();
        testMapByUser.put(new TimeOfDay(13, 0),testList13);
        testMapByUser.put(new TimeOfDay(20, 0),testList20);

        assertEquals(testMapFromGet, testMapByUser);

        // Проверить, что за вторник не вернулось занятий
        testMapFromGet = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertNull(testMapFromGet);
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeSingleSessions() {
        Timetable timetable = new Timetable();

        TrainingSession singleTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        ArrayList<TrainingSession> testListFromGet =
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        ArrayList<TrainingSession> testListByUser = new ArrayList<>();
        testListByUser.add(singleTrainingSession);

        assertEquals(testListFromGet, testListByUser);

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        testListFromGet = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(14, 0));
        assertNull(testListFromGet);
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeMultipleSessionsEquivalenceClassByTime() {
        Timetable timetable = new Timetable();

        TrainingSession mondayAdultTrainingSession11 = new TrainingSession(groupAdult, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(11, 0));
        TrainingSession mondayChildTrainingSession13 = new TrainingSession(groupChild, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession mondayChildTrainingSession14 = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        TrainingSession mondayAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayAdultTrainingSession11);
        timetable.addNewTrainingSession(mondayAdultTrainingSession13);
        timetable.addNewTrainingSession(mondayChildTrainingSession13);
        timetable.addNewTrainingSession(mondayChildTrainingSession14);

        //Проверить, что за понедельник в 13:00 вернулось 2 занятия
        ArrayList<TrainingSession> testListFromGet =
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        ArrayList<TrainingSession> testListByUser = new ArrayList<>();
        testListByUser.add(mondayAdultTrainingSession13);
        testListByUser.add(mondayChildTrainingSession13);

        assertEquals(testListFromGet, testListByUser);
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeMultipleSessionsEquivalenceClassByDay() {
        Timetable timetable = new Timetable();

        TrainingSession mondayAdultTrainingSession = new TrainingSession(groupAdult, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession tuesdayChildTrainingSession = new TrainingSession(groupChild, coachIvan,
                DayOfWeek.TUESDAY, new TimeOfDay(13, 0));
        TrainingSession wednesdayChildTrainingSession= new TrainingSession(groupChild, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0));
        TrainingSession tuesdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.TUESDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayAdultTrainingSession);
        timetable.addNewTrainingSession(tuesdayChildTrainingSession);
        timetable.addNewTrainingSession(tuesdayAdultTrainingSession);
        timetable.addNewTrainingSession(wednesdayChildTrainingSession);

        //Проверить, что за вторник в 14:00 вернулось 2 занятия
        ArrayList<TrainingSession> testListFromGet =
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.TUESDAY, new TimeOfDay(13, 0));

        ArrayList<TrainingSession> testListByUser = new ArrayList<>();
        testListByUser.add(tuesdayChildTrainingSession);
        testListByUser.add(tuesdayAdultTrainingSession);

        assertEquals(testListFromGet, testListByUser);
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeNull() {
        Timetable timetable = new Timetable();

        TrainingSession mondayAdultTrainingSession11 = new TrainingSession(groupAdult, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(11, 0));
        TrainingSession mondayChildTrainingSession12 = new TrainingSession(groupChild, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(12, 0));
        TrainingSession mondayChildTrainingSession14 = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        TrainingSession mondayAdultTrainingSession15 = new TrainingSession(groupAdult, coach,
                DayOfWeek.MONDAY, new TimeOfDay(15, 0));
        TrainingSession tueAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 0));
        TrainingSession wedAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(15, 0));
        TrainingSession thuAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(15, 0));
        TrainingSession friAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.FRIDAY, new TimeOfDay(15, 0));
        TrainingSession satAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(15, 0));
        TrainingSession sunAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.SUNDAY, new TimeOfDay(15, 0));

        timetable.addNewTrainingSession(mondayAdultTrainingSession11);
        timetable.addNewTrainingSession(mondayAdultTrainingSession15);
        timetable.addNewTrainingSession(mondayChildTrainingSession12);
        timetable.addNewTrainingSession(mondayChildTrainingSession14);
        timetable.addNewTrainingSession(tueAdultTrainingSession13);
        timetable.addNewTrainingSession(wedAdultTrainingSession13);
        timetable.addNewTrainingSession(thuAdultTrainingSession13);
        timetable.addNewTrainingSession(friAdultTrainingSession13);
        timetable.addNewTrainingSession(satAdultTrainingSession13);
        timetable.addNewTrainingSession(sunAdultTrainingSession13);

        //Проверить, что за понедельник в 13:00 не вернулось занятий
        ArrayList<TrainingSession> testListFromGet =
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        assertNull(testListFromGet);

        //Проверить, что за понедельник в 15:30 не вернулось занятий
        testListFromGet = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(15, 30));

        assertNull(testListFromGet);
    }

    @Test
    void testGetCountByCoachesIsSorted() {
        Timetable timetable = new Timetable();

        TrainingSession mondayAdultTrainingSession11 = new TrainingSession(groupAdult, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(11, 0));
        TrainingSession mondayChildTrainingSession12 = new TrainingSession(groupChild, coachIvan,
                DayOfWeek.MONDAY, new TimeOfDay(12, 0));
        TrainingSession mondayChildTrainingSession14 = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        TrainingSession mondayAdultTrainingSession15 = new TrainingSession(groupAdult, coach,
                DayOfWeek.MONDAY, new TimeOfDay(15, 0));
        TrainingSession tueAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 0));
        TrainingSession wedAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(15, 0));
        TrainingSession thuAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(15, 0));
        TrainingSession friAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.FRIDAY, new TimeOfDay(15, 0));
        TrainingSession satAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(15, 0));
        TrainingSession sunAdultTrainingSession13 = new TrainingSession(groupAdult, coach,
                DayOfWeek.SUNDAY, new TimeOfDay(15, 0));

        timetable.addNewTrainingSession(mondayAdultTrainingSession11);
        timetable.addNewTrainingSession(mondayAdultTrainingSession15);
        timetable.addNewTrainingSession(mondayChildTrainingSession12);
        timetable.addNewTrainingSession(mondayChildTrainingSession14);
        timetable.addNewTrainingSession(tueAdultTrainingSession13);
        timetable.addNewTrainingSession(wedAdultTrainingSession13);
        timetable.addNewTrainingSession(thuAdultTrainingSession13);
        timetable.addNewTrainingSession(friAdultTrainingSession13);
        timetable.addNewTrainingSession(satAdultTrainingSession13);
        timetable.addNewTrainingSession(sunAdultTrainingSession13);

        //Проверить, что список тренеров за неделю вернулся отсортированным по числи тренировок
        ArrayList<CounterOfTrainings> coachListFromGet = timetable.getCountByCoaches();
        ArrayList<CounterOfTrainings> coachListByTester = new ArrayList<>();

        CounterOfTrainings counterIvan = new CounterOfTrainings(coachIvan, 2);
        CounterOfTrainings counterCoach = new CounterOfTrainings(coach, 8);
        coachListByTester.add(counterCoach);
        coachListByTester.add(counterIvan);

        assertEquals(coachListFromGet, coachListByTester);
    }

    @Test
    void testGetCountByCoachesIsNull() {
        Timetable timetable = new Timetable();

        //Проверить, что список тренеров за неделю пуст
        ArrayList<CounterOfTrainings> coachListFromGet = timetable.getCountByCoaches();

        assertNull(coachListFromGet);
    }
}
