public class GPTCloneBench  {

 public View getView(int position, View convertView, ViewGroup parent)  {
	
    convertView = mInflater.inflate(R.layout.listview_row, null);
		
    RatingBar ratingBar = convertView.findViewById(R.id.ratingBar);
		
    TextView tv3 = convertView.findViewById(R.id.textView3);
		
    RatingItem rating = data.get(position);
		
    ratingBar.setRating(rating.getStars());
		
    tv3.setText(rating.getReviewText());
		
    return convertView;
		

	}


}