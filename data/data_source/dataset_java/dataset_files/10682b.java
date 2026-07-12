public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    if (label.getBackground().equals(FLASH_COLOR))  {
		
        label.setForeground(Color.black);
			
        label.setBackground(null);
			
    
		} else  {
		
        label.setForeground(Color.white);
			
        label.setBackground(FLASH_COLOR);
			
    
		}

	}


}