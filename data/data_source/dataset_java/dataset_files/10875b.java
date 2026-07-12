public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    boolean isFlashColor = FLASH_COLOR.equals(label.getBackground());
		
    label.setBackground(isFlashColor ? null : FLASH_COLOR);
		
    label.setForeground(isFlashColor ? Color.black : Color.white);
		

	}


}