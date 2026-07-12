public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    int maxX = scrn.width - dialog.getWidth();
		
    int maxY = scrn.height - dialog.getHeight();
		
    if (x + 1 <= maxX && y + 1 <= maxY)  {
		
        x += 1;
			
        y += 1;
			
        dialog.setLocation (x, y);
			
    
		} else  {
		
        ((Timer) e.getSource()).stop();
			
    
		}

	}


}