import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;
public class IRCTCapp {

    private final UserService userService=new UserService();
    private final BookingService bookingService=new BookingService();
    private final Scanner sc = new Scanner(System.in);
    public static void main(String[] args){

        IRCTCapp app = new IRCTCapp();
        app.start();

    }
    private void start(){
        System.out.println("---------------Welcome to IRCTC---------------");

        while(true){
            if(!userService.isLoggedIn()){
                System.out.println("1.Register");
                System.out.println("2.Login");
                System.out.println("3.exit");
                System.out.println("Enter choice");
                int choice = sc.nextInt();
                switch(choice){
                   case 1 -> register();
                   case 2 -> login();
                   case 3 -> exit();
                   default -> System.out.println("invalid choice");

                }
            }else {
                    showUserMenu();
            }
            }

    }
    public void exit(){
        System.out.println("Exiting");
        System.exit(0);
    }
    public void register(){

        System.out.println("Enter your username");
        String username=sc.next();
        System.out.println("enteryour password");
        String password=sc.next();
        System.out.println("Enter your full name");
        sc.nextLine();
        String fullName=sc.nextLine();
        System.out.println("Enter your contact");
        String cont = sc.next();
        userService.registerUser(username,password,fullName,cont);
    }
    public void login(){
        System.out.println("Enter your username");
        String username=sc.next();
        System.out.println("Enter your password");
        String password=sc.next();
        userService.userLogin(username,password);

    }

    public void showUserMenu(){
    while(userService.isLoggedIn()){
        System.out.println("--------User Menu--------");
        System.out.println("1.SearchTrains");
        System.out.println("2.Book tickets");
        System.out.println("3.View my ticket");
        System.out.println("4.Cancel ticket");
        System.out.println("5.View all train");
        System.out.println("6.Logout\n") ;
        int choice = sc.nextInt();
        switch(choice){
            case 1 -> searchTrain();
            case 2 -> bookTicket();
            case 3 -> viewMyTicket();
            case 4 -> cancelTicket();
            case 5 -> viewAllTrain();
            case 6 -> logout();
            default -> System.out.println("invalid choice");

        }
    }
    }
    private void viewAllTrain(){
        bookingService.listAllTrains();
    }
    private void searchTrain(){
        System.out.println("Enter your source");
        String source = sc.next();
        System.out.println("Enter your destination");
        String destination = sc.next();
        List<Train> trains= bookingService.searchTrain(source,destination);
        if(trains.isEmpty()){
            System.out.println("NO trains found ");
            return;
        }
        System.out.println("Trains found:");
        for(Train train:trains){
            System.out.println(train);
        }
        System.out.println("Do you want to book your tickets.(yes/no)");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes")){

            System.out.println("Enter train id");
            int trainId=sc.nextInt();
            System.out.println("Enter number of seats");
            int seats=sc.nextInt();
            Ticket ticket = bookingService.bookTicket(userService.getCurrentuser(),trainId,seats);
            if(ticket!=null){
                System.out.println("booking succesfull!");
                System.out.println(ticket);
            }


        }else{
            System.out.println("going back to usermenu");
        }


    }
    private void bookTicket(){
        System.out.println("Enter your source");
        String source = sc.next();
        System.out.println("Enter your destination");
        String destination = sc.next();
        List<Train> trains= bookingService.searchTrain(source,destination);
        if(trains.isEmpty()){
            System.out.println("NO  train found ");
            return;
        }
        System.out.println("Available Trains :");
        for(Train train:trains){
            System.out.println(train);
        }
        System.out.println("Enter train id to book");
        int trainId=sc.nextInt();
        System.out.println("Enter number of seats");
        int seats=sc.nextInt();
        Ticket ticket = bookingService.bookTicket(userService.getCurrentuser(),trainId,seats);
        if(ticket!=null){
            System.out.println("booking succesfull!");
            System.out.println(ticket);
        }

    }

    private void viewMyTicket(){
       List<Ticket> tickets= bookingService.getTicketByUser(userService.getCurrentuser());
       if(tickets.isEmpty()){
           System.out.println("no ticket booked");
           return;
       }

        System.out.println("List of tickets booked by you:");
        for(Ticket ticket:tickets){
            System.out.println(ticket);
        }

    }
    private void cancelTicket(){
        System.out.println("ENter the ticket id to cancel");
        int id = sc.nextInt();
        bookingService.cancelTicket(id, userService.getCurrentuser());


    }
    private void logout(){
        userService.setCurrentuser(null);
        System.out.println("logged out");
    }
}

