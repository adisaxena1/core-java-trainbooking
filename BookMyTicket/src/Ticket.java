public class Ticket {
    private int counter =1001;
    private  int ticketId;
    private Train train;
    private User user;
    private int seatBooked;

    public Ticket( int seatBooked, User user, Train train) {

        this.ticketId =counter++;
        this.seatBooked = seatBooked;
        this.user = user;
        this.train = train;
    }

    public int getCounter() {
        return counter;
    }

    public int getSeatBooked() {
        return seatBooked;
    }

    public User getUser() {
        return user;
    }

    public Train getTrain() {
        return train;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setSeatBooked(int seatBooked) {
        this.seatBooked = seatBooked;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String toString(){
        return "ticketId: "+ticketId +" trainName: "+train.getName()+" Route: "+train.getSource() +" to "+ train.getDestination()+
                " Seats:"+seatBooked+" BookedBy: "+user.getFullname();
    }
}
