public class GPTCloneBench  {

 public View getView(int position, View convertView, ViewGroup parent)  {
	
    convertView = mInflater.inflate(R.layout.listview_row, null);
		
    Spinner spinner = convertView.findViewById(R.id.spinner);
		
    TextView tv4 = convertView.findViewById(R.id.textView4);
		
    SpinnerItem spinnerItem = data.get(position);
		
    spinner.setAdapter(spinnerItem.getAdapter());
		
    tv4.setText(spinnerItem.getSpinnerText());
		
    return convertView;
		

	}


}