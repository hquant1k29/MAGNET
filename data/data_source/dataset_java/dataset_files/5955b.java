public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    ImageIcon widthIcon = new ImageIcon ("LR-arrows.png");
		
    String scaleWidth = (String) JOptionPane.showInputDialog (null, "What should the new width be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    ImageIcon heightIcon = new ImageIcon ("UD-arrows.png");
		
    String scaleHeight = (String) JOptionPane.showInputDialog (null, "What should the new height be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    int newWidth = Integer.parseInt (scaleWidth);
		
    int newHeight = Integer.parseInt (scaleHeight);
		
    frame.setSize (newWidth, newHeight);
		
    resize (newWidth, newHeight);
		

	}


}