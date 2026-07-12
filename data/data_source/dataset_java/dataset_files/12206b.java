public class GPTCloneBench  {

public void actionPerformed(ActionEvent event)  {
	
    int maxX = scrn.width - dialog.getWidth();
		
    int maxY = scrn.height - dialog.getHeight();
		
    Timer t = (Timer) event.getSource();
		
    if (x >= maxX || y >= maxY)  {
		
        t.stop();
			
    
		}else {
		
        dialog.setLocation(++x, ++y);
			
    
		}

	}


}