package ru.otus.hw.actuator;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.actuate.health.AbstractHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.stereotype.Component;
import ru.otus.hw.repository.BookRepository;

@Component
@RequiredArgsConstructor
public class LibraryHealthIndicator extends AbstractHealthIndicator {

    private final BookRepository bookRepository;

    @Override
    protected void doHealthCheck(Health.Builder builder) {
        builder.up().withDetail("bookCount", bookRepository.count());
    }
}
