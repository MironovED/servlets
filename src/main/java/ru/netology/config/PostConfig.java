package ru.netology.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.controller.PostController;
import ru.netology.controller.PostControllerImpl;
import ru.netology.repository.PostRepository;
import ru.netology.repository.PostRepositoryImpl;
import ru.netology.service.PostService;
import ru.netology.service.PostServiceImpl;
import ru.netology.servlet.MainServlet;

@Configuration
public class PostConfig {

    @Bean
    public PostRepository postRepository() {
        return new PostRepositoryImpl();
    }

    @Bean
    public PostService postService(PostRepository postRepository) {
        return new PostServiceImpl(postRepository);
    }

    @Bean
    public PostController postController(PostService postService) {
        return new PostControllerImpl(postService);
    }
}
