package com.turing.demo.model.dto;

import com.turing.demo.model.Comment;

import lombok.Data;

@Data
public class CommentDto {

	Comment comment;

	public Comment getComment() {
		return comment;
	}

	public void setComment(Comment comment) {
		this.comment = comment;
	}
	
}
