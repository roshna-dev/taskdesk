class MovieSecurity{
    void enterTheatre(String ticketCode, String screen, String seatNumber) throws Exception{
        if(!ticketCode.startsWith("TKT")){
            throw new InvalidTicketException("Invalid ticket number: "+ticketCode);
           // System.out.println("Exception handling");
        }
        System.out.println("Welcome to cinema");
        System.out.println("Screen: "+screen);
        System.out.println("Seat number: "+seatNumber);
    }
}

class InvalidTicketException extends RuntimeException{
    InvalidTicketException(String message){
        super(message);
    }
}

public class TheatreSecurity {
    public static void main(String[] args) {
        MovieSecurity movie = new MovieSecurity();
        try {
            movie.enterTheatre("TKL-123", "2", "18C");
        } catch (Exception e) {
            System.out.println(e.getClass());
            System.out.println(e.getMessage());
        }
    }
}
