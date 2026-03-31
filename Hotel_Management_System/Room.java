public class Room {
    int  roomNumber;
    int floor;
    double roomCost;
    RoomStatus status;
    boolean curr=false;
    public Room(int roomNumber, int floor, double roomCost,RoomStatus status) {
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.roomCost = roomCost;
        this.status = status;
    }
    public boolean isAvailable() {
        return status == RoomStatus.AVAILABLE;
    }
    public boolean chooesen(){
        return curr;
    }
    public void changeit(){
        curr=!curr;
    }

}
