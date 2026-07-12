public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    boolean checkColor = label.getBackground().equals(FLASH_COLOR);
		
    label.setBackground(checkColor ? null : FLASH_COLOR);
		
    label.setForeground(checkColor ? Color.black : Color.white);
		

	}


}