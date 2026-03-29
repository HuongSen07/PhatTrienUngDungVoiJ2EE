package com.example.BT05_2280602731_NguyenThiHuongSen.service.impl;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import com.example.BT05_2280602731_NguyenThiHuongSen.repository.BookRepository;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.BookService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Page<Book> findPaginated(int page, int size) {
        return bookRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public Page<Book> searchFilterAndSort(String keyword, Long categoryId, String sort, int page, int size) {
        Sort sortOption = Sort.by("id").ascending();

        if ("priceAsc".equals(sort)) {
            sortOption = Sort.by("price").ascending();
        } else if ("priceDesc".equals(sort)) {
            sortOption = Sort.by("price").descending();
        }

        Pageable pageable = PageRequest.of(page, size, sortOption);
        return bookRepository.searchAndFilter(keyword, categoryId, pageable);
    }
}