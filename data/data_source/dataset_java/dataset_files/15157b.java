public class GPTCloneBench  {

 public synchronized void invoke()  {
	
        if (this.infinite)  {
		
            do  {
			
                this.command.run();
				
            
			} while (this.infinite);
			
        
		} else  {
		
            for (int i = this.repeatCounter;
			 i > 0;
			 i--)  {
			
                this.command.run();
				
            
			}
            this.control.cancel(false);
			
        
		}

	}


}