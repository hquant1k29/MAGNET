public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    ImageIcon widthIcon = new ImageIcon ("LR-arrows.png");
		
    String scaleWidthStr = (String) JOptionPane.showInputDialog (null, "What should the new width be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    ImageIcon heightIcon = new ImageIcon ("UD-arrows.png");
		
    String scaleHeightStr = (String) JOptionPane.showInputDialog (null, "What should the new height be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    int newWidth = Integer.parseInt (scaleWidthStr);
		
    int newHeight = Integer.parseInt (scaleHeightStr);
		
    frame.setSize (newWidth, newHeight);
		
    scale (newWidth, newHeight);
		

	}


}