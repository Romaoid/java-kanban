public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int countOfTrainings;

    public CounterOfTrainings(Coach coach, int countOfTrainings) {
        this.coach = coach;
        this.countOfTrainings = countOfTrainings;
    }

    @Override
    public int compareTo(CounterOfTrainings counter) {
        return Integer.compare(counter.getCountOfTrainings(), this.countOfTrainings);
    }

    public int getCountOfTrainings() {
        return countOfTrainings;
    }

    @Override
    public String toString() {
        return coach + " " + countOfTrainings + " занятий";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CounterOfTrainings counter = (CounterOfTrainings) obj;
        return this.coach.equals(counter.coach) &&
                (this.countOfTrainings == counter.countOfTrainings);
    }
}
