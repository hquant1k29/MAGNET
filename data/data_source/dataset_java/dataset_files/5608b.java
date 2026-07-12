public class GPTCloneBench  {

public static void main (String [] args) throws ParseException  {
	
    String st1 = "2015-07-24T09:39:14.000Z";
		
    String st2 = "2015-07-24T09:45:44.000Z";
		
    int indexOfT1 = st1.indexOf("T");
		
    int indexOfT2 = st2.indexOf("T");
		
    String time1 = st1.substring (indexOfT1 + 1, st1.indexOf (".0"));
		
    String time2 = st2.substring (indexOfT2 + 1, st2.indexOf (".0"));
		
    Date dateTime1 = new java.text.SimpleDateFormat ("HH:mm").parse (time1);
		
    Date dateTime2 = new java.text.SimpleDateFormat ("HH:mm").parse (time2);
		
    System.out.println (dateTime1.after (dateTime2));
		

	}


}