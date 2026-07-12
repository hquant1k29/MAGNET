public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        runs = true;
			
        noColor = noColor < 2 ? noColor + 1 : 0;
			
        changeBtnForeground(clr[noColor]);
			
    
        for (int i = 0;
			 i < 4;
			 i++)  {
			
            changeBtnMargin(new Insets(initMargin.top, initMargin.left + 10 * (i % 2 == 0 ? 1 : -1), initMargin.bottom, initMargin.right + 10 * (i % 2 == 0 ? -1 : 1)));
				
            changePnlBorder(i < 2 ? new EmptyBorder(0, 5, 10, 5) : new EmptyBorder(5, 10, 5, 0));
				
            Thread.sleep(100);
				
        
			}
    
        changeBtnMargin(new Insets(initMargin.top, initMargin.left, initMargin.bottom, initMargin.right));
			
        changePnlBorder(new EmptyBorder(5, 5, 5, 5));
			
        Thread.sleep(100);
			
    
        count++;
			
    
		} catch (Exception e)  {
		
        System.out.println(e);
			
    
		}

	}


}