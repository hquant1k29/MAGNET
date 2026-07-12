public class GPTCloneBench  {

 public CharSequence filter(CharSequence s, int begin, int finish, Spanned spanned, int start, int end)  {
	
    String str = s.subSequence(begin, finish).toString();
		
    String newVal = spanned.subSequence(0, start).toString() + str + spanned.subSequence(end, spanned.length()).toString();
		
    Matcher m = mPattern.matcher(newVal);
		
    return m.matches() ? null : (TextUtils.isEmpty(s) ? spanned.subSequence(start, end) : "");
		

	}


}