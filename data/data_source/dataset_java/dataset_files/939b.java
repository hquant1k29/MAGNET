public class GPTCloneBench  {

 public void run() {
	
    try {
		
        run = true;
			
        if(noColour < 2) {
			
            noColour++;
				
            changeButtonForeground(clr[noColour]);
				
        
			} else {
			
            noColour = 0;
				
            changeButtonForeground(clr[noColour]);
				
        
			}
        changeButtonMargin(new Insets(initMargin.top,initMargin.left+5, initMargin.bottom, initMargin.right-5));
			
        border = new EmptyBorder(0,7,10,7);
			
        changePnlBorder(border);
			
        Thread.sleep(150);
			
        changeButtonMargin(new Insets(initMargin.top,initMargin.left-5,initMargin.bottom,initMargin.right+5));
			
        border = new EmptyBorder(0,2,10,2);
			
        changePnlBorder(border);
			
        Thread.sleep(150);
			
        changeButtonMargin(new Insets(initMargin.top,initMargin.left+5,initMargin.bottom,initMargin.right-5));
			
        border = new EmptyBorder(7,7,7,0);
			
        changePnlBorder(border);
			
        Thread.sleep(150);
			
        changeButtonMargin(new Insets(initMargin.top,initMargin.left-5,initMargin.bottom,initMargin.right+5));
			
        border = new EmptyBorder(10,10,0,0);
			
        changePnlBorder(border);
			
        Thread.sleep(150);
			
        changeButtonMargin(new Insets(initMargin.top, initMargin.left, initMargin.bottom, initMargin.right ));
			
        border = new EmptyBorder(7,7,7,7);
			
        changePnlBorder(border);
			
        Thread.sleep(150);
			
        count++;
			
    
		} catch (Exception e)  {
		
        System.out.println(e);
			
    
		}

	}


}