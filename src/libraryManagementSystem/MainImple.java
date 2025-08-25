package libraryManagementSystem;

public class MainImple {

public static void main(String[] args) {
	Library l=new Library();
	l.addBook(new Book("Harry potter","J.K.Rowling"));
	l.addBook(new Book("Bahubali","RajaMouli"));
	l.addBook(new Book("Dwapara","Krishna"));
	l.addBook(new Book("Signs of Death","Karthik.B.R"));
	l.addBook(new Book("Wings Of Fire","Abdul Kalam"));
	
	l.listAvailableBooks();
	l.issueBook("Harry potter");
	l.issueBook("Harry potter");
	
	l.listAvailableBooks();
	
	l.returnBook("Harry potter");
	l.returnBook("Harry potter");
	l.listAvailableBooks();
}

}
