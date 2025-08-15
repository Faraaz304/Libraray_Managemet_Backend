package com.example.Library_Management.controller;

import com.example.Library_Management.entity.IssueRecord;
import com.example.Library_Management.service.IssueRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/issueRecords")
public class IssueRecordController {
    @Autowired
    IssueRecordService issueRecordService;

    @GetMapping("/issuebook/{Bookid}")
    public ResponseEntity<IssueRecord> IssueBook(@PathVariable Long Bookid){
        return ResponseEntity.ok(issueRecordService.IssueBook(Long  Bookid));
    }

    @PostMapping("/returnbook/{issueRecordId}")
    public ResponseEntity<IssueRecord> ReturnBook(@PathVariable Long issueRecordId){
        return ResponseEntity.ok(issueRecordService.Returnbook(Long issueRecordId));
    }
}
