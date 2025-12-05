package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.repository.mock.impl.BookReservationRepositoryImpl;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.springframework.stereotype.Service;

@Service
public class BookReservationServiceImpl implements BookReservationService {
    private final BookReservationRepositoryImpl bookReservationRepository;

    public BookReservationServiceImpl(BookReservationRepositoryImpl bookReservation) {
        this.bookReservationRepository = bookReservation;
    }

    @Override
    public BookReservation placeReservation(String bookTitle, String readerName, String readerAddress, int numberOfCopies) {
        if(bookTitle.isEmpty() || readerName.isEmpty() || readerAddress.isEmpty() || numberOfCopies == 0){
            throw new IllegalArgumentException();
        }
        BookReservation c = new BookReservation(bookTitle, readerName, readerAddress, (long)numberOfCopies);
        return bookReservationRepository.save(c);
    }
}
