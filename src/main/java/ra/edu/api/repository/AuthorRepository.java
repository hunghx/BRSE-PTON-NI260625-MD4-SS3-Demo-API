package ra.edu.api.repository;

import org.springframework.stereotype.Repository;
import ra.edu.api.model.Author;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuthorRepository {
    private static final List<Author> authors = new ArrayList<>();
    static {
        authors.add(new Author(1, "Nguyễn Nhật Ánh", "ann@gmail.com"));
        authors.add(new Author(2, "Nam Cao", "namcao@gmail.com"));
        authors.add(new Author(3, "Tô Hoài", "tohoai@gmail.com"));
    }
    public List<Author> findAll(){
        return authors;
    }
}
