package com.example.Library_Management.service;

import com.example.Library_Management.entity.Book;
import com.example.Library_Management.entity.IssueRecord;
import com.example.Library_Management.repository.BookRepository;
import com.example.Library_Management.repository.IssueRecordRepository;
import com.example.Library_Management.repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class IssueRecordService {
    @Autowired
    private IssueRecordRepository issueRecordRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;



    public IssueRecord IssueBook(Long  Bookid){
        Book book = bookRepository.findById(Bookid).orElseThrow(()-> new RuntimeException("Book Not Found"));
        if(book.getQuantity() >=0 || !book.isIsavailable()){
            throw new RuntimeException("Book Not Available");
        }
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User Not Found"));

        IssueRecord issueRecord = new IssueRecord();
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setReturned(false);
        issueRecord.setBook(book);
        issueRecord.setUser(user);

        book.setQuantity(book.getQuantity()-1);
        if(book.getQuantity()<=0){
            book.setIsavailable(false);
        }
        bookRepository.save(book);
        return  issueRecordRepository.save(issueRecord);

    }
    public IssueRecord Returnbook(Long issueRecordId){

          IssueRecord issueRecord = issueRecordRepository.findById(issueRecordId)
                  .orElseThrow(()-> new RuntimeException("IssueRecord Not Found"));

          if(issueRecord.isReturned()){
              throw new RuntimeException("Already Returned");
          }
          Book book = issueRecord.getBook();
          book.setQuantity(book.getQuantity()+1);
          book.setIsavailable(true);
          bookRepository.save(book);
          issueRecord.setReturned(true);
          issueRecord.setIssueDate(LocalDate.now());
          return  issueRecordRepository.save(issueRecord);


    }

}
