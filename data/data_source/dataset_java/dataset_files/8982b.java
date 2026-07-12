public class GPTCloneBench  {

private String obtainContactName(Context context, String number)  {
	
    String contact = null;
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number));
		
    String[] projection = new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		};
    Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null);
		
    if(cursor != null)  {
		
        if(cursor.moveToFirst())  {
			
            contact = cursor.getString(0);
				
        
			}
        cursor.close();
			
    
		}
    return contact;
		

	}


}