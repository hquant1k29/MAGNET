public class GPTCloneBench  {

public void actionPerformed(ActionEvent event)  {
	
    int boundaryX = scrn.width - dialog.getWidth();
		
    int boundaryY = scrn.height - dialog.getHeight();
		
    if(x < boundaryX && y < boundaryY)  {
		
        dialog.setLocation(++x, ++y);
			
    
		} else  {
		
        ((Timer) event.getSource()).stop();
			
    
		}

	}


}