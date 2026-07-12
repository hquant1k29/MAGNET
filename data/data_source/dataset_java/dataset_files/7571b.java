public class GPTCloneBench  {

 public static void main (String [] args) throws ParseException  {
	
    //Parse the String
	String st1 = "2015-07-24T09:39:14.000Z";
		
	String st2 = "2015-07-24T09:45:44.000Z";
		    //Create substrings for each of the datetimes
	String time1 = st1.substring(st1.indexOf("T") + 1, st1.indexOf(".0"));
		
	String time2 = st2.substring(st2.indexOf("T") + 1, st2.indexOf(".0"));
		    //Create LocalDateTime objects for each of the datetimes
	LocalDateTime dateTime1 = LocalDateTime.parse(time1);
		
	LocalDateTime dateTime2 = LocalDateTime.parse(time2);
		    //Compare two LocalDateTime objects
	System.out.println (dateTime1.isAfter(dateTime2));
		

	}


}