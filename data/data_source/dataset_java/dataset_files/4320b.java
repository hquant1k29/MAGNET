public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Runnable task = () ->  {
		
        MediaTypes mediaTypes = new MediaTypes ();
			
        JPanel panel = new JPanel ();
			
        mediaTypes.createGui (panel);
			
        JOptionPane.showMessageDialog (null, panel);
			
    
		};
    SwingUtilities.invokeLater (task);
		

	}


}