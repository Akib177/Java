import java.util.Scanner;
public class Start {
	public static void main (String [] args ){
		
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
	
	Book b1 = new Book ();

	b1.setBookName(scStr.nextLine());
	b1.setBookAuthor(scStr.nextLine());
	b1.setBookId(scStr.nextLine());
	b1.setBookType(scStr.nextLine());
	b1.setBookCopy(scNum.nextInt());
	
	
	Book b2 = new Book ();
	b2.setBookName(scStr.nextLine());
	b2.setBookAuthor(scStr.nextLine());
	b2.setBookId(scStr.nextLine());
	b2.setBookType(scStr.nextLine());
	b2.setBookCopy(scNum.nextInt());
	
	Book b3 = new Book ();
	b3.setBookName(scStr.nextLine());
	b3.setBookAuthor(scStr.nextLine());
	b3.setBookId(scStr.nextLine());
	b3.setBookType(scStr.nextLine());
	b3.setBookCopy(scNum.nextInt());
	
	Book b4 = new Book ();
	b4.setBookName(scStr.nextLine());
	b4.setBookAuthor(scStr.nextLine());
	b4.setBookId(scStr.nextLine());
	b4.setBookType(scStr.nextLine());
	b4.setBookCopy(scNum.nextInt());
	
	
	  b1.showDetails();
	  b1.addBookCopy(5);
	  b2.showDetails();
	  b2.addBookCopy(10);
	  b3.showDetails();
	  b3.addBookCopy(4);
	  b4.showDetails();
	  b4.addBookCopy(9);
	}
	
}