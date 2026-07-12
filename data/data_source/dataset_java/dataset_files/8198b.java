public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JDialog dialog = new JDialog();
		
    System.out.println();
		
    System.out.println("Create Dialog");
		
    dialog.setLayout(new BorderLayout());
		
    for (int i = 0;
		 i < 5;
		 i++)  {
		
        dialog.add(new JTextArea("Area text"), BorderLayout.CENTER);
			
    
		}
    dialog.setTitle("Dialog " + count++);
		
    dialog.setLocation(count * 40, count * 40);
		
    dialog.setVisible(true);
		
    System.out.println("\tCreated " + dialog.getTitle());
		

	}


}