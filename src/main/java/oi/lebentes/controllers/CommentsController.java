package oi.lebentes.controllers;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import oi.lebentes.domain.Comment;
import oi.lebentes.domain.UseCase;
import oi.lebentes.domain.User;
import oi.lebentes.services.CommentService;
import oi.lebentes.services.ProjectService;
import oi.lebentes.services.UseCaseService;
import oi.lebentes.services.UserService;

@Controller
public class CommentsController {

	private CommentService commentService;
	private ProjectService projectService;
	private UserService userService;
	private UseCaseService useCaseService;

	public CommentsController(CommentService commentService,
			ProjectService projectService,
			UserService userService,
			UseCaseService useCaseService) {
		this.commentService = commentService;
		this.projectService = projectService;
		this.userService = userService;
		this.useCaseService = useCaseService;
	}

	@GetMapping("/projects/{projectId}/usecases/{useCaseId}/comments")
	public String useCaseComments(@PathVariable Integer projectId,
			@PathVariable Integer useCaseId,
			Model model,
			Authentication auth) {

		User me = userService.getByEmail(auth.getName());
		if (!projectService.canAccess(projectId, me.getId())) {
			throw new IllegalArgumentException("No access to project");
		}

		UseCase uc = useCaseService.get(projectId, useCaseId);
		List<Comment> comments = commentService.list(projectId, "USECASE", useCaseId);

		model.addAttribute("projectId", projectId);
		model.addAttribute("useCase", uc);
		model.addAttribute("comments", comments);
		model.addAttribute("form", new CommentForm());
		return "usecase_comments";
	}

	@PostMapping("/projects/{projectId}/usecases/{useCaseId}/comments")
	public String addUseCaseComment(@PathVariable Integer projectId,@PathVariable Integer useCaseId,@ModelAttribute CommentForm form,Authentication auth) {

		User me = userService.getByEmail(auth.getName());
		if (!projectService.canAccess(projectId, me.getId())) {
			throw new IllegalArgumentException("No access to project");
		}

		commentService.add(projectId, "USECASE", useCaseId, me.getName(), form.getText());
		return "redirect:/projects/" + projectId + "/usecases/" + useCaseId + "/comments";
	}

	@GetMapping("/projects/{projectId}/crccards/{crcCardId}/comments")
	public String crcCardComments(@PathVariable Integer projectId,@PathVariable Integer crcCardId,Model model,Authentication auth) {

		User me = userService.getByEmail(auth.getName());
		if (!projectService.canAccess(projectId, me.getId())) {
			throw new IllegalArgumentException("No access to project");
		}

		List<Comment> comments = commentService.list(projectId, "CRC", crcCardId);

		model.addAttribute("projectId", projectId);
		model.addAttribute("crcCardId", crcCardId);
		model.addAttribute("comments", comments);
		model.addAttribute("form", new CommentForm());
		return "crccard_comments";
	}

	@PostMapping("/projects/{projectId}/crccards/{crcCardId}/comments")
	public String addCrcCardComment(@PathVariable Integer projectId,@PathVariable Integer crcCardId,@ModelAttribute CommentForm form,Authentication auth) {

		User me = userService.getByEmail(auth.getName());
		if (!projectService.canAccess(projectId, me.getId())) {
			throw new IllegalArgumentException("No access to project");
		}

		commentService.add(projectId, "CRC", crcCardId, me.getName(), form.getText());
		return "redirect:/projects/" + projectId + "/crccards/" + crcCardId + "/comments";
	}
}
