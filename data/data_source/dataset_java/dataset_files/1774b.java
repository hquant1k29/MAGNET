public class GPTCloneBench  {

 public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p;
		
    try  {
		
        p = service.getProductByMatchIdAndBody(matchId, body);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity(p, HttpStatus.OK);
		

	}


}