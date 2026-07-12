public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame("Password");
		
    String pass = "admin";
		
    String test = JOptionPane.showInputDialog(frame,"Enter password: ");
		
    int tryCount = 0;
		
    while (tryCount < 2 && !pass.equals(test))  {
		
        test = JOptionPane.showInputDialog(frame,"Enter password: ");
			
        tryCount++;
			
    
		}
    if(pass.equals(test))  {
		
        JOptionPane.showMessageDialog(frame,"Access granted");
			
    
		} else  {
		
        JOptionPane.showMessageDialog(frame,"Access denied");
			
    
		}

	}


}