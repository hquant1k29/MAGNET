public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = XSSFFont.builder()
            .copy(fontOld)
            .build();
		
    return fontNew;
		

	}


}