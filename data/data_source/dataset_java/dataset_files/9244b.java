public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    SwingUtilities.invokeLater (() ->  {
		
        MediaTypes mediaTypes = new MediaTypes ();
			
        JPanel panel = new JPanel ();
			
        mediaTypes.createGui (panel);
			
        JOptionPane.showMessageDialog (null, panel);
			
    
		});
		

	}


}