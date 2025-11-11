public class TrainingSession {

    //группа
    private Group group;
    //тренер
    private Coach coach;
    //день недели
    private DayOfWeek dayOfWeek;
    //время начала занятия
    private TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrainingSession session = (TrainingSession) obj;
        return this.group.equals(session.group) &&
                this.coach.equals(session.coach) &&
                (this.dayOfWeek == session.dayOfWeek) &&
                this.timeOfDay.equals(session.timeOfDay);
    }

    @Override
    public int hashCode() {
        int hash = 17;
        if (group != null) {
            hash += group.hashCode();
            hash = hash * 23;
        }
        if (coach != null) {
            hash += coach.hashCode();
            hash = hash * 31;
        }
        if (dayOfWeek != null) {
            hash += dayOfWeek.hashCode();
            hash = hash * 37;
        }
        if (timeOfDay != null) {
            hash += timeOfDay.hashCode();
        }
        return hash;
    }

    @Override
    public String toString() {
        return "Тренировка: " +
                dayOfWeek + " " + timeOfDay + " " +
                "\nГруппа: " + group.getTitle() +
                "\nТренер: " + coach;
    }
}
