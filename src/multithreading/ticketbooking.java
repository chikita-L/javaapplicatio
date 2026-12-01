package multithreading;

public class ticketbooking {

    public static void main(String[] args) {

    	TicketResource sr = new TicketResource();

        Thread t1 = new Thread(() -> {

            while (true) {

                try {
                    sr.bookTicket("Chikita");
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }

                try {
                    Thread.sleep(1000);
                }
                catch (InterruptedException e) {
                    break;
                }
            }
        });

        Thread t2 = new Thread(() -> {

            while (true) {

                try {
                    sr.bookTicket("Priya");
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }

                try {
                    Thread.sleep(1500);
                }
                catch (InterruptedException e) {
                    break;
                }
            }
        });

        t1.start();
        t2.start();
    }
}

class TicketResource{

    int availableSeats = 5;

    public synchronized void bookTicket(String name)
            throws InterruptedException {

        while (availableSeats == 0) {

            System.out.println("No seats available for " + name);

            wait();
        }

        System.out.println(name + " is booking ticket");

        availableSeats--;

        System.out.println("Ticket booked successfully");

        System.out.println("Available seats: " + availableSeats);

        notify();

    }
}