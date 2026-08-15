package Service;

import Model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class MeetingSchedulingService {
    ConcurrentHashMap<String, User> users;
    ConcurrentHashMap<String, MeetingReservation> reservations;
    ConcurrentHashMap<String, MeetingRoom> meetingRooms;
    private final AtomicInteger meetingIdCounter = new AtomicInteger(100);
    private final NotificationService notificationService;

    public MeetingSchedulingService(NotificationMethod method) {
        this.notificationService =new NotificationService(method);
        this.reservations= new ConcurrentHashMap<>();
        this.meetingRooms=new ConcurrentHashMap<>();
        this.users=new ConcurrentHashMap<>();
    }

    public void addUser(User user) {
        String userId = user.getId();
        if (users.containsKey(userId)) {
            System.out.println("User is already created: " + user);
            return;
        }
        System.out.println("Users is successfully registered:" + user);
        users.put(userId, user);
    }

    public void addMeetingRooms(MeetingRoom room) {
        String meetingRoomId = room.getId();
        if (meetingRooms.containsKey(meetingRoomId)) {
            System.out.println("Meeting room is already created: " + room);
            return;
        }
        System.out.println("Room id successfully added:" + room);
        meetingRooms.put(meetingRoomId, room);
    }

    public List<MeetingRoom> findAvailableRooms(Interval interval, Integer capacity) {
        List<MeetingRoom> availableRooms = new ArrayList<>();
        for (MeetingRoom room : meetingRooms.values()) {
            if (room.getCapacity() >= capacity && isRoomAvailable(room.getId(), interval)) {
                availableRooms.add(room);
            }

        }
        return availableRooms;

    }

    public boolean isRoomAvailable(String roomId, Interval interval) {
        return reservations.values().stream()
                .filter(m -> m.getStatus() == MeetingStatus.BOOKED)
                .noneMatch(m -> m.getInterval().isOverLap(interval));

    }

    public synchronized MeetingReservation scheduleMeeting(String title, List<User> participants, Interval interval, String preferedRoomId, Integer capacity) throws Exception {
        MeetingRoom meetingRoom = null;
        if (preferedRoomId == null) {
            List<MeetingRoom> availableRooms = findAvailableRooms(interval, capacity);
            if (Objects.nonNull(availableRooms)) {
                meetingRoom = availableRooms.getFirst();

            }
        } else {
            if (isRoomAvailable(preferedRoomId, interval))
                meetingRoom = meetingRooms.get(preferedRoomId);

            else
                throw new Exception("Room Not available");
        }
        String meetingId = "Meeting_" + meetingIdCounter.incrementAndGet();
        MeetingReservation meetingReservation = new MeetingReservation(meetingId, "New Meeting", meetingRoom, interval);
        meetingReservation.addParticipants(participants);
        meetingReservation.setStatus(MeetingStatus.BOOKED);
        reservations.put(meetingId, meetingReservation);
        for (User user : participants) {
            notificationService.sendMessage("Room is booked for meetingId" + meetingId + meetingRoom, user);
        }
        return meetingReservation;
    }

}
