public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    if (label.getBackground() == FLASH_COLOR)  {
		
        label.setBackground(null);
			
        label.setForeground(Color.black);
			
    
		} else  {
		
        label.setBackground(FLASH_COLOR);
			
        label.setForeground(Color.white);
			
    
		}

	}


}