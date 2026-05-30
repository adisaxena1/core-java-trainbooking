import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
public class BookingService {

    ArrayList<Train> trainList = new ArrayList<>();
    ArrayList<Ticket> ticketList= new ArrayList<>();

    public BookingService(){
        trainList.add(new Train(101,200,"Rajdhani Express","delhi","new delhi"));
        trainList.add(new Train(102,200,"Ganga Express","delhi","Uttarakhand"));
        trainList.add(new Train(103,200,"Jammu Express","delhi","jammu"));
        trainList.add(new Train(104,200,"Chennai Express","delhi","chennai"));
        trainList.add(new Train(105,200,"Kerala Express","delhi","kerala"));
        trainList.add(new Train(106,200,"Goa Express","delhi","goa"));
        trainList.add(new Train(107,200,"Odissa Express","delhi","odissa"));
    }
    public List<Train> searchTrain(String source,String destination){
        List<Train> res=new ArrayList<>();
        for(Train train:trainList ){
            if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination)){
                res.add(train);
            }
        }

        return res;
    }

    public Ticket bookTicket(User user,int trainId,int seatCount) {
        for (Train train : trainList) {
            if (train.getId() == (trainId)) {
                if (train.bookSeats(seatCount)) {
                    Ticket ticket = new Ticket(seatCount, user, train);
                    ticketList.add(ticket);
                    return ticket;
                }else
                {
                    System.out.println("no available seats");
                    return null;
                }


            }
        }
        System.out.println("No TrainId found");
        return null;
    }
    public List<Ticket> getTicketByUser(User user){
        List<Ticket> res=new ArrayList<>();
        for(Ticket ticket :ticketList){
            if(ticket.getUser().getUsername().equals(user.getUsername())){
                res.add(ticket);
            }
        }
        return res;
    }
    public boolean cancelTicket(int ticketId,User user){
        Iterator<Ticket> itr= ticketList.iterator();
        while(itr.hasNext()){
            Ticket ticket = itr.next();
            if(ticket.getTicketId()==(ticketId) && ticket.getUser().getUsername().equals(user.getUsername()) ){
                Train train = ticket.getTrain();
                train.cancelSeats(ticket.getSeatBooked());
                itr.remove();
                System.out.println("ticket cancelled");
return true;
            }
        }
        System.out.println("no ticket found");
        return false;
    }
    public void listAllTrains(){

        for(Train train:trainList){
            System.out.println(train);
        }

    }

}
