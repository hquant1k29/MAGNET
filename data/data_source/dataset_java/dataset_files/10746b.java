public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String cost = text.toString ().trim ();
		
    if (cost.contains ("."))  {
		
        cost = cost.replaceAll("([^\\.]*)(\\.)(.*)", "$1.$3").substring(0, cost.indexOf('.')+3);
			
    
		}
    costEditText.removeTextChangedListener (this);
		
    costEditText.setText (cost);
		
    costEditText.setSelection (cost.length ());
		
    costEditText.addTextChangedListener (this);
		

	}


}