public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    if (label.getBackground().equals(FLASH_COLOR))  {
		
        label.setBackground(null);
			
        label.setForeground(Color.black);
			
    
		} 
    else  {
		
        label.setBackground(FLASH_COLOR);
			
        label.setForeground(Color.white);
			
    
		}

	}


}