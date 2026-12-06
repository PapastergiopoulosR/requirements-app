package oi.lebentes.services;

import java.util.List;

import org.springframework.stereotype.Service;

import oi.lebentes.domain.Comment;
import oi.lebentes.repositories.CommentRepository;

@Service
public class CommentService {

	private CommentRepository commentRepository;

	public CommentService(CommentRepository commentRepository) {
		this.commentRepository = commentRepository;
	}

	public List<Comment> list(Integer projectId, String targetType, Integer targetId) {
		return commentRepository.findByProjectIdAndTargetTypeAndTargetIdOrderByIdAsc(
				projectId, targetType, targetId
		);
	}

	public void add(Integer projectId, String targetType, Integer targetId, String authorEmail, String text) {
		if (text == null || text.trim().isEmpty()) {
			throw new IllegalArgumentException("Comment text is required");
		}
		String clean = text.trim();
		commentRepository.save(new Comment(projectId, targetType, targetId, authorEmail, clean));
	}
}