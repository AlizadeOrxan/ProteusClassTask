package classTask;

public class ClassMain {
    public static void main(String[] args) {


        ClassRoom classRoom = new ClassRoom(4,4);

        classRoom.createSeat(1,0,"Senan");
        classRoom.createSeat(1,1,"Omer");
        classRoom.createSeat(1,2,"Shamil");
        classRoom.createSeat(2,0,"Esmira xanim");
        classRoom.createSeat(2,1,"Xelil");
        classRoom.createSeat(2,2,"Rasim");
        classRoom.createSeat(2,3,"Cavanshir");
        classRoom.createSeat(3,0,"Lale xanim");
        classRoom.createSeat(3,1,"Rufet");
        classRoom.createSeat(3,2,"Qehreman");
        System.out.println("\n");

        classRoom.displaySeats();
        System.out.println("\n");

        classRoom.updateSeat("Shamil","Rehim");
        classRoom.updateSeat("Cavanshir","Orkhan");
        System.out.println("\n");

        classRoom.displaySeats();

        classRoom.removeStudent("Rasim");
        classRoom.displaySeats();

        System.out.println("\n");

        classRoom.findStudent("Rufet");



    }
}
