public class GPTCloneBench  {

  public void run()  {
	
        if(index < ARRAY_ELEMENTS.length)  {
		
            System.out.println(ARRAY_ELEMENTS[index]);
			
            index++;
			
            utilTimer.schedule(this, 0, 250);
			
        
		} else  {
		
            utilTimer.cancel();
			
        
		}

	}


}