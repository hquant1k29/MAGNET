public class GPTCloneBench  {

public void actionPerformed(ActionEvent event)  {
	
    int maxX = scrn.width - dialog.getWidth();
		
    int maxY = scrn.height - dialog.getHeight();
		
    Timer timer = (Timer) event.getSource();
		
    if(x < maxX && y < maxY)  {
		
        dialog.setLocation(++x, ++y);
			
    
		} else  {
		
        timer.stop();
			
    
		}

	}


}