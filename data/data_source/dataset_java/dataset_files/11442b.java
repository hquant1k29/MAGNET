public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    this.setContentView (new TextView (this));
		
    long oldLong = 0, NewLong = 0;
		
    try  {
		
        oldLong = (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(
            "19.02.2018, 12:00").getTime();
			
        NewLong = (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(
            "20.02.2018, 14:00").getTime();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    (new MyCount (NewLong -oldLong, 1000)).start();
		

	}


}