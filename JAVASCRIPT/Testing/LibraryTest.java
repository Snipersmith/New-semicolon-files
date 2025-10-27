import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class LibraryTest{

  @Test
  public void testThatLibraryHasNoBook(){

	// Arrange
	Library library = new Library();
	
	// Assert
	int result = library.totalNumberOfBooks();
	

	// Assert
	assertEquals(result, 0);
	
	@Test
	public void testThatOneBookIsAddedToTheLibraryAndTheAndTheTotalNumberOfBookIsOne(){



		Library library = new Library();
 
	



	}

}
}