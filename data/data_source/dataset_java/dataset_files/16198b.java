public class GPTCloneBench  {

private String getPersonName(Context context, String number)  {
	
    String personName = null;
		
    Uri lookupUri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number));
		
    String[] projection = new String[] {
		 ContactsContract.PhoneLookup.DISPLAY_NAME 
		};
    Cursor cur = context.getContentResolver().query(lookupUri, projection, null, null, null);
		
    try  {
		
        if (cur.moveToFirst()) personName = cur.getString(0);
			
    
		} finally  {
		
        if (cur != null) cur.close();
			
    
		}
    return personName;
		

	}


}