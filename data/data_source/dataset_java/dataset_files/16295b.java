public class GPTCloneBench  {

private String fetchContactName(Context cxt, String phNumber)  {
	
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phNumber));
		
    String[] projection = new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		};
    Cursor cursor = cxt.getContentResolver().query(uri, projection, null, null, null);
		
    String contactName = "";
		
    if(cursor.moveToFirst())  {
		
        contactName = cursor.getString(cursor.getColumnIndex(ContactsContract.PhoneLookup.DISPLAY_NAME));
			
    
		}
    cursor.close();
		
    return contactName;
		

	}


}