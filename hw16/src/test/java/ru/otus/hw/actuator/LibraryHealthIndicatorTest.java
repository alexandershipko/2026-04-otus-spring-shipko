package ru.otus.hw.actuator;

import org.junit.jupiter.api.Test;
import org.springframework.boot.actuate.health.Status;
import org.springframework.dao.DataAccessResourceFailureException;
import ru.otus.hw.repository.BookRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class LibraryHealthIndicatorTest {

    @Test
    void shouldReportDownWhenCatalogIsUnavailable() {
        var repository = mock(BookRepository.class);
        when(repository.count()).thenThrow(new DataAccessResourceFailureException("Database unavailable"));

        assertThat(new LibraryHealthIndicator(repository).health().getStatus()).isEqualTo(Status.DOWN);
    }
}
