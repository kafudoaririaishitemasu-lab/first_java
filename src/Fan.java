public class Fan {
    int no0fwings;
    int speedoffan;
    String colour;

    public static void main(String[] args) {

        System.out.println("         Toofan fan details");

        Fan toofan = new Fan();
        toofan.no0fwings = 3;
        toofan.speedoffan = 1200;
        toofan.colour = "white";
        System.out.println("No of wings in toofan fan is "+toofan.no0fwings);
        System.out.println("Speed of fan in RPM is "+toofan.speedoffan);
        System.out.println("Colour of fan is "+toofan.colour);

        System.out.println("         crompton fan details");

        Fan crompton = new Fan();
        crompton.no0fwings = 3;
        crompton.speedoffan = 1500;
        crompton.colour = "Gold grey";
        System.out.println("No of wings in Crompton fan is "+crompton.no0fwings);
        System.out.println("Speed of fan in RPM is "+crompton.speedoffan);
        System.out.println("Colour of fan is "+crompton.colour);

        System.out.println("         Havells fan details");

        Fan Havells = new Fan();
        Havells.no0fwings = 4;
        Havells.speedoffan = 1100;
        Havells.colour = "Green megenta";
        System.out.println("No of wings in Havells fan is "+Havells.no0fwings);
        System.out.println("Speed of fan in RPM is "+Havells.speedoffan);
        System.out.println("Colour of fan is "+Havells.colour);
    }
}
