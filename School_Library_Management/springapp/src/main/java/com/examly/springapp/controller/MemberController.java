package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService service;

    @PostMapping
    public ResponseEntity<Member> add(@RequestBody Member m) {
        return new ResponseEntity<>(service.addMember(m), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAll() {
        return ResponseEntity.ok(service.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> get(@PathVariable int id) {
        return ResponseEntity.ok(service.getMemberById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> update(@PathVariable int id, @RequestBody Member m) {
        return ResponseEntity.ok(service.updateMember(id, m));
    }

    @GetMapping("/phone/{phone}")
public ResponseEntity<?> byPhone(@PathVariable String phone) {
    List<Member> list = service.getMemberByPhone(phone);
    if (list.isEmpty()) return new ResponseEntity<>("No member found with phone: " + phone, HttpStatus.NO_CONTENT);
    return ResponseEntity.ok(list);
}


    @GetMapping("/email/{email}")
    public ResponseEntity<List<Member>> byEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getMemberByEmail(email));
    }
}
