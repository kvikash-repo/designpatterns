package test.core.lambdaInAnonymous;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookService {

	public List<Book> getBookListInSort(){
		BookDAO dao = new BookDAO();
		//System.out.println(dao.getBookList());
		
		List<Book> blist = dao.getBookList();
		//Collections.sort(blist,new MyComparator());
		
		//using lambda
		Collections.sort(blist,(o1,o2)->o1.getName().compareTo(o2.getName()));
		
		return blist;
	}
	
	public static void main(String[] args) {
		
		System.out.println(new BookService().getBookListInSort());
		
	}	
	
	
}

class MyComparator implements Comparator<Book>{

	@Override
	public int compare(Book o1, Book o2) {
		return o1.getName().compareTo(o2.getName());
	}
	
}