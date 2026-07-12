public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String expenditure = text.toString().trim();
		
    if (! expenditure.endsWith(".") && expenditure.contains("."))  {
		
        expenditure = new DecimalFormat("#.##").format(Double.parseDouble(expenditure));
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(expenditure);
		
    costEditText.setSelection(expenditure.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}