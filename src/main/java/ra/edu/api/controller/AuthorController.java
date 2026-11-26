package ra.edu.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.api.model.Author;
import ra.edu.api.service.AuthorService;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class AuthorController {
    private AuthorService authorService;
    public AuthorController(AuthorService authorService){
        this.authorService = authorService;
    }
    @GetMapping("/authors")
    public List<Author>  getAllAuthors(){
        return authorService.getAllAuthors();
    }
}
