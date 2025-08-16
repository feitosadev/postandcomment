package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import model.entities.Comment;
import model.entities.Post;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		Comment comment1 = new Comment("Bla");
		Comment comment2 = new Comment("Blabla");
		
		Post post1 = new Post(
				simpleDateFormat.parse("04/01/2001 12:00:00"),
				"Bla",
				"Blabla",
				27);
		
		post1.addComment(comment1);
		post1.addComment(comment2);
		
		System.out.println(post1);

	}
}