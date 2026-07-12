public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = (XSSFFont) fontOld.clone();
		
    return fontNew;
		

	}


}