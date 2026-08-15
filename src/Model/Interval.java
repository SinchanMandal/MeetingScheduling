package Model;

import java.time.LocalDateTime;

public class Interval {
    LocalDateTime startTime;
    LocalDateTime endtime;

    public Interval(LocalDateTime startTime, LocalDateTime endtime) {
        this.startTime = startTime;
        this.endtime = endtime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndtime() {
        return endtime;
    }

    public boolean isOverLap(Interval otherInterval) {
        LocalDateTime otherIntervalStartTime = otherInterval.startTime;
        LocalDateTime otherIntervalEndTime = otherInterval.endtime;

        return startTime.isBefore(otherIntervalEndTime) && otherIntervalStartTime.isAfter(endtime);
    }

    @Override
    public String toString() {
        return "Interval{" +
                "startTime=" + startTime +
                ", endtime=" + endtime +
                '}';
    }
}
