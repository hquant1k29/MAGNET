public class GPTCloneBench  {

  public void run()  {
	
        if(index < ARRAY_ELEMENTS.length)  {
		
            System.out.println(ARRAY_ELEMENTS[index]);
			
            index++;
			
            utilTimer.schedule(this, 500, 0);
			
        
		} else  {
		
            utilTimer.cancel();
			
        
		}

	}


}