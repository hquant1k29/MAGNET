public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    Color c = label.getBackground ();
		
    if (FLASH_COLOR.equals (c))  {
		
        label.setBackground (Color.black);
			
        label.setForeground (Color.white);
			
    
		} else  {
		
        label.setBackground (FLASH_COLOR);
			
        label.setForeground (Color.black);
			
    
		}

	}


}