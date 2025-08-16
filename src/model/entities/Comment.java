package model.entities;

public class Comment {

	private String post;
	
	public Comment() {}

	public Comment(String post) {
		super();
		this.post = post;
	}

	public String getPost() {
		return post;
	}

	public void setPost(String post) {
		this.post = post;
	}
}