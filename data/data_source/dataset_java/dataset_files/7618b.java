public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    MediaTypes mt = new MediaTypes ();
		
    JPanel p = new JPanel ();
		 
    mt.createGui (p);
		    SwingUtilities.invokeLater (() ->  {
		
        JOptionPane.showMessageDialog (null, p);
			
    
		});
		

	}


}