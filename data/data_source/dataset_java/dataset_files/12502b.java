public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    setContentView (new TextView (this));
		
    String timeOld = "19.02.2018, 12:00";
		
    String timeNew = "20.02.2018, 14:00";
		
    long diff = 0;
		
    try  {
		
        diff = (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(timeNew).getTime() - 
               (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(timeOld).getTime();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    new MyCount (diff, 1000).start();
		

	}


}