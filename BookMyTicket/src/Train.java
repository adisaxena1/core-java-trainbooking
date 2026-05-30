public class Train {
    private int id;
    private int totalSeats;
    private String name;
    private String source;
    private String destination;
    private int availableSeats;
    Train(int id,int totalSeats,String name,String source,String destination){
        this.id=id;
        this.name=name;
        this.totalSeats=totalSeats;
        this.source=source;
        this.availableSeats=totalSeats;
        this.destination=destination;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public int getTotalSeats(){return totalSeats;}
    public int getAvailableSeats(){return availableSeats;}
    public String getSource(){return source;}
    public String getDestination(){return destination;}

    public void setId(int id) {
        this.id = id;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public boolean bookSeats(int count){
        if(count<=availableSeats) {
                availableSeats-=count;
                return true;
        }else{return false;}
    }

    public void cancelSeats(int count){
        availableSeats=+count;
    }
    @Override
    public String toString(){
        return "Train{"
                + "trainId= " + id
                +" trainName= "+name
                +" trainSource= "+source
                +" trainDestination= "+destination
                +" totalSeats= "+totalSeats
                +" availableSeats "+availableSeats;
    }

}
