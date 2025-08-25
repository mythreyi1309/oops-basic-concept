package libraryManagementSystem;

public class Library {
	
	private Book[] books=new Book[5];
	private int count=0;
	
	

	public void addBook(Book b) {
		if(count<books.length) {
			books[count]=b;
			count++;
		}else {
			System.out.println("Library is full . Cannot add more books");
		}
	}
	
	public void issueBook(String title) {
		for(int i=0;i<count;i++) {
			if(books[i].getTitle().equalsIgnoreCase(title)) {
				if(!books[i].isIssued()) {
					books[i].issue();
				    System.out.println("now "+title+" has been issued.");
				}else {
					System.out.println(title+" has already issued");
				}
				return;
				
			}
			System.out.println("Book not found: "+title);
		}
	}
	
	public void listAvailableBooks() {
		System.out.println("Available books: ");
		boolean found =false;
		for(int i=0;i<count;i++) {
			if(!books[i].isIssued()) {
				System.out.println(books[i]);
				found=true;
			}
		}if(!found) {
			System.out.println("No books available !!");
		}
	}
	
	public void returnBook(String title) {
		for(int i=0;i<count;i++) {
			if(books[i].getTitle().equalsIgnoreCase(title)) {
				if(books[i].isIssued()) {
					books[i].returnBook();
				    System.out.println(title+" has been returned.");
				}else {
					System.out.println(title+" was not issued");
				}return;
				
			}
			System.out.println("Book not found: "+title);
		
			
		}
		
	}
}
