package test.core.lambdaInAnonymous;

import java.util.ArrayList;
import java.util.List;

public class BookDAO {
	
	List<Book> getBookList(){
		Book b1= new Book(23, "test/core");
		Book b2 = new Book(42, "spring");
		Book b3 = new Book(12, "hibernate");
		Book b4 = new Book(12, "jpa");
		Book b5 = new Book(12, "webservice");
		
		List<Book> bookList = new ArrayList<Book>();
		bookList.add(b1);
		bookList.add(b2);
		bookList.add(b3);
		bookList.add(b4);
		bookList.add(b5);
		return bookList;
	}

}
