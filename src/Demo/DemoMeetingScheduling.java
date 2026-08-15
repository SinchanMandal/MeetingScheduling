package Demo;

import Model.*;
import Service.MeetingSchedulingService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DemoMeetingScheduling {

    public static void main(String[] args) {
        MeetingSchedulingService meetingSchedulingService = new MeetingSchedulingService(NotificationMethod.EMAIl);
        User user1 = new User("1", "Sinchan", "sin@gmail.com");
        User user2 = new User("2", "Bhulo", "sinchan@gmail.com");

        MeetingRoom room1 = new MeetingRoom("1", 10);
        MeetingRoom room2 = new MeetingRoom("2", 12);

        meetingSchedulingService.addMeetingRooms(room1);
        meetingSchedulingService.addMeetingRooms(room2);

        meetingSchedulingService.addUser(user1);
        meetingSchedulingService.addUser(user2);
        List<User> participants = new ArrayList<>();
        participants.add(user1);
        participants.add(user2);
        LocalDateTime now = LocalDateTime.now();
        Interval interval = new Interval(now.plusHours(1), now.plusHours(2));
        try {
          MeetingReservation meetingReservation= meetingSchedulingService.scheduleMeeting("Daily Stand Up", participants, interval, null, 8);
          System.out.println("Succesfully booked the room"+meetingReservation);

        } catch (Exception e) {
            System.out.println("Not possible to book room");
        }

    }

}