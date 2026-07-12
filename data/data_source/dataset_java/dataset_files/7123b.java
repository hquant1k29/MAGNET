public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    setContentView (new TextView (this));
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    String time1 = "19.02.2018, 12:00";
		
    String time2 = "20.02.2018, 14:00";
		
    long diff = 0;
		
    try  {
		
        diff = formatter.parse (time2).getTime() - formatter.parse (time1).getTime();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    MyCount counter = new MyCount (diff, 1000);
		
    counter.start ();
		

	}


}