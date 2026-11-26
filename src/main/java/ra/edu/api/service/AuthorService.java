package ra.edu.api.service;

import org.springframework.stereotype.Service;
import ra.edu.api.model.Author;
import ra.edu.api.repository.AuthorRepository;

import java.util.List;

@Service
public class AuthorService {
    private AuthorRepository authorRepository;
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }
    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }
}
