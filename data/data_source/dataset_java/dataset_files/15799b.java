public class GPTCloneBench  {

 public static void main (String [] args) throws ParseException  {
	
    //Parse the String
	String st1 = "2015-07-24T09:39:14.000Z";
		
	String st2 = "2015-07-24T09:45:44.000Z";
		    //Parse the strings and split them into two parts, one for the date and one for the time
	String [] dateAndTime1 = st1.split("T");
		
	String [] dateAndTime2 = st2.split("T");
		    //Create substrings for each of the datetimes
	String time1 = dateAndTime1[1].substring(0, dateAndTime1[1].indexOf(".0"));
		
	String time2 = dateAndTime2[1].substring(0, dateAndTime2[1].indexOf(".0"));
		    //Create OffsetTime objects for each of the datetimes
	OffsetTime dateTime1 = OffsetTime.parse(time1);
		
	OffsetTime dateTime2 = OffsetTime.parse(time2);
		    //Compare two OffsetTime objects
	System.out.println (dateTime1.isAfter(dateTime2));
		

	}


}