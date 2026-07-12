public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String imgWidth = "LR-arrows.png", imgHeight = "UD-arrows.png";
		
    ImageIcon widthIcon = new ImageIcon (imgWidth), heightIcon = new ImageIcon (imgHeight);
		
    String scaleWidth = (String) JOptionPane.showInputDialog (null, "What should the new width be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    String scaleHeight = (String) JOptionPane.showInputDialog (null, "What should the new height be?", "", JOptionPane.QUESTION_MESSAGE, heightIcon, null, null);
		
    int newWidth = Integer.parseInt(scaleWidth), newHeight = Integer.parseInt(scaleHeight);
		
    frame.setSize (newWidth, newHeight);
		
    scale (newWidth, newHeight);
		

	}


}