package Model;

import java.util.ArrayList;
import java.util.List;

import static Model.MeetingStatus.BOOKED;

public class MeetingReservation {
    String id;
    String title;
    List<User> participants;
    MeetingRoom meetingRoom;
    Interval interval;
    MeetingStatus status;

    public MeetingReservation(String id, String title, MeetingRoom meetingRoom, Interval interval) {
        this.id = id;
        this.title = title;
        this.participants = new ArrayList<>();
        this.meetingRoom = meetingRoom;
        this.interval = interval;
        this.status = BOOKED;
    }

    public void addParticipants(List<User> participants) {
        this.participants.addAll(participants);
    }

    public void setStatus(MeetingStatus status) {
        this.status = status;
    }

    public MeetingStatus getStatus() {
        return status;
    }

    public Interval getInterval() {
        return interval;
    }

    @Override
    public String toString() {
        return "MeetingReservation{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", participants=" + participants +
                ", meetingRoom=" + meetingRoom +
                ", interval=" + interval +
                '}';
    }
}
