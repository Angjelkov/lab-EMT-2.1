package mk.ukim.finki.wp.laba.service.domain.impl;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.domain.Author;
import mk.ukim.finki.wp.laba.model.exception.AuthorNotFoundException;
import mk.ukim.finki.wp.laba.repository.AuthorRepository;
import mk.ukim.finki.wp.laba.service.domain.AuthorService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    public Author getAuthorById(Long id) {
        Optional<Author> authorOptional = authorRepository.findById(id);

        if (authorOptional.isPresent()) {
            return authorOptional.get();
        } else {
            throw new AuthorNotFoundException("Author not found");
        }
    }
}
