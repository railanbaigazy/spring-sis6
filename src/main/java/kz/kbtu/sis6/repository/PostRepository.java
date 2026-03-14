package kz.kbtu.sis6.repository;

import kz.kbtu.sis6.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
}