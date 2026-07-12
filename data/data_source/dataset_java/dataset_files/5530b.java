public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    ImageIcon sizeIcon = new ImageIcon ("Size-icons.png");
		
    String scaleSize = (String) JOptionPane.showInputDialog (null, "What should the new size be?", "", JOptionPane.QUESTION_MESSAGE, sizeIcon, null, null);
		
    double s = Double.parseDouble (scaleSize);
		
    int newSize = (int) s;
		
    frame.setSize (newSize, newSize);
		
    scale (newSize, newSize);
		

	}


}