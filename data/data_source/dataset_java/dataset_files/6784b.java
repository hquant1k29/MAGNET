public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    SwingUtilities.invokeLater (() ->  {
		
        MediaTypes types = new MediaTypes ();
			
        JPanel pan = new JPanel ();
			
        types.createGui (pan);
			
        JOptionPane.showMessageDialog (null, pan);
			
    
		});
		

	}


}