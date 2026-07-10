import java.util.Scanner;
public class Start {
	public static void main (String [] args ){
		
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
	
	int size;
	System.out.print("Enter number of books: ");
	size= scNum.nextInt();
	Book books[]= new Book[size];
	
	    for (int i=0; i<books.length; i++){
	
	Book b = new Book ();
    System.out.print("Enter book name: ");
	b.setBookName(scStr.nextLine());
	System.out.print("Enter book author name: ");
	b.setBookAuthor(scStr.nextLine());
	System.out.print("Enter book id: ");
	b.setBookId(scStr.nextLine());
	System.out.print("Enter book type: ");
	b.setBookType(scStr.nextLine());
	System.out.print("Enter book copy: ");
	b.setBookCopy(scNum.nextInt());
	System.out.print("Enter number of adding book: ");
	  b.addBookCopy(scNum.nextInt());
	    b.showDetails();
	  
	    } 
	   
	}
	
}