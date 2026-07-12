public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        runs = true;
			
        if (this.noColor < 2)  {
			
            this.changeBtnForeground(this.clr[++this.noColor]);
				
        
			} else  {
			
            this.noColor = 0;
				
            this.changeBtnForeground(this.clr[this.noColor]);
				 
        
			}
        
        for (int i = 0;
			 i < 4;
			 i++)  {
			
            this.changePnlBorder(new EmptyBorder(i*5, 10, 10-i*5, 0));
				
            this.changeBtnMargin(new Insets(this.initMargin.top, this.initMargin.left + (i%2 == 0 ? 10 : -10), this.initMargin.bottom, this.initMargin.right + (i%2 == 0 ? -10 : 10)));
				
            Thread.sleep(100);
				
        
			}
        this.changePnlBorder(new EmptyBorder(5, 5, 5, 5));
			
        this.changeBtnMargin(new Insets(this.initMargin.top, this.initMargin.left, this.initMargin.bottom, this.initMargin.right));
			
        Thread.sleep(100);
			        this.count++;
			    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}