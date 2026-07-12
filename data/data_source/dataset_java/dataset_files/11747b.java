public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        runs = true;
			
        noColor++;
			
        noColor %= 3;
			
        changeBtnForeground(clr[noColor]);
			        for (int i = 0;
			 i < 5;
			 i++)  {
			
            int top = initMargin.top;
				
            int left = initMargin.left;
				
            int bottom = initMargin.bottom;
				
            int right = initMargin.right;
				
            if (i % 2 == 0)  {
				
                left += 10;
					
                right -= 10;
					
            
				} else  {
				
                left -= 10;
					
                right += 10;
					
            
				}
            changeBtnMargin(new Insets(top, left, bottom, right));
				
            changePnlBorder(new EmptyBorder(0, 5, 10, 5));
				
            Thread.sleep(100);
				
        
			}
        count++;
			
    
		} catch (Exception e)  {
		
        System.out.println("Exception: " + e.getMessage());
			
    
		}

	}


}