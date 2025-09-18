package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.Authorities;
import ru.netology.model.Post;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
@Repository
public class PostRepository {
  public List<Post> all() {
    return Collections.emptyList();
  }

  public Optional<Post> getById(long id) {
    return Optional.empty();
  }

  public Post save(Post post) {
    return post;
  }

  public List<Authorities> getUserAuthorities(String user, String password) {
    if ("admin".equals(user) && "adminpass".equals(password)) {
      return Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE);
    } else if ("user".equals(user) && "userpass".equals(password)) {
      return Collections.singletonList(Authorities.READ);
    } else {
      return Collections.emptyList();
    }
  }
}
