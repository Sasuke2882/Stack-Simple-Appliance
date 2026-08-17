package Appliance;
import java.util.Stack;
import java.util.Scanner;
public class Book {
	private String name;
	public Book(String name) {this.name=name;}
	public String getName() {return name;}
	public void setName(String name) {this.name=name;}
	public static void TestBook() {
		Stack<Book> B=new Stack();
		Scanner s=new Scanner(System.in);
		Book a=new Book("Kite");
		Book b=new Book("Harry");
		Book c=new Book("Prince");
		B.push(a);
		B.push(b);
		B.push(c);
		System.out.println(B.peek().getName()=="Prince");
		B.pop();
		System.out.println(B.peek().getName()=="Prince");
		System.out.println(B.peek().getName()=="Harry");
		B.pop();
		System.out.println(B.peek().getName()=="Harry");
		System.out.println(B.peek().getName()=="Kite");
		B.pop();
		System.out.println(B.isEmpty());
	}
}
