//Name: Bondam Christopher Kweku | ID: 22455820 | Question 4

public class EmailNotification extends Notification implements Schedulable{
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }
    @Override
    public String getChannel(){
        return "Email";
    }
    @Override
    public boolean isValidRecipient(){
        String email = getRecipient();
        if (email == null) return false;
        int atIndex = email.indexOf("@");
        if (atIndex == -1) return false;

        int dotIndex = email.lastIndexOf('.');
        return dotIndex > atIndex;
    }
    @Override
     public double getCost(){
        return 0.0;
    }
    @Override
    public String schedule(String dateTime){
        return "Email scheduled for " + dateTime;
    }


}