public class GPTCloneBench  {

public Component getTableCellEditorComponent (JTable table, Object value, boolean isSelected, int row, int col)  {
	
    Component comp = super.getTableCellEditorComponent (table, value, isSelected, row, col);
		
    if (value instanceof java.lang.String)  {
		
        DefaultStyledDocument sty_doc = new DefaultStyledDocument ();
			
        try  {
			
            sty_doc.insertString (0, (String) value, null);
				
        
			} catch (BadLocationException e)  {
			
            e.printStackTrace ();
				
        
			}
        JTextArea jta_comp = new JTextArea ();
			
        jta_comp.setEditable (false);
			
        return jta_comp;
			
    
		}
    return comp;
		

	}


}