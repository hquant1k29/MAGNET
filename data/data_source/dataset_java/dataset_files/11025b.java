public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon;
		
    if (isImageExist (strfilename))
        icon = new ImageIcon (strfilename + ".jpg");
		
    else
        icon = new ImageIcon ("NOIMAGE.jpg");
		
    JLlabel.setIcon (icon);
		

	}


}