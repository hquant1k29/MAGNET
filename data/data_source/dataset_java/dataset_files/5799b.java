public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    ImageIcon widthIcon = new ImageIcon ("LR-arrows.png");
		
    String scaleWidth = (String) JOptionPane.showInputDialog (null, "What should the new width be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    ImageIcon heightIcon = new ImageIcon ("UD-arrows.png");
		
    String scaleHeight = (String) JOptionPane.showInputDialog (null, "What should the new height be?", "", JOptionPane.QUESTION_MESSAGE, widthIcon, null, null);
		
    ImageIcon sizeIcon = new ImageIcon ("Size-icons.png");
		
    String scaleSize = (String) JOptionPane.showInputDialog (null, "What should the new size be?", "", JOptionPane.QUESTION_MESSAGE, sizeIcon, null, null);
		
    double x = Double.parseDouble (scaleWidth);
		
    double y = Double.parseDouble (scaleHeight);
		
    double s = Double.parseDouble (scaleSize);
		
    int newWidth = (int) x;
		
    int newHeight = (int) y;
		
    int newSize = (int) s;
		
    frame.setSize (newWidth, newHeight);
		
    frame.setSize (newSize, newSize);
		 
    scale (newWidth, newHeight);
		
    scale (newSize, newSize);
		

	}


}