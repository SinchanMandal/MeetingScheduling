package Model;

public class MeetingRoom {
    String id;
    Integer capacity;

    public MeetingRoom(String id, Integer capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "MeetingRoom{" +
                "id='" + id + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}
