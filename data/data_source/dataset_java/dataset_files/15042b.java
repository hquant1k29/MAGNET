public class GPTCloneBench  {

  public ResponseEntity<Object> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response) {
	
           Optional<Product> product = service.getProduct(request.getProductId());
		
           if(product.isPresent())
               return new ResponseEntity<>(product.get(), HttpStatus.OK);
		
           else 
               return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}


}