public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p;
		
        p = service.getDatabase(request.getProductId());
		
    if(p == null)  {
		
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			
    
		}
    return new ResponseEntity<>(p, HttpStatus.OK);
		

	}


}