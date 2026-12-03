package com.youngsun.auth_api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberRepository repo;

    public MemberController(MemberRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Member> create(@RequestBody CreateRequest req) {
        if (repo.existsByEmail(req.email())) {
            return ResponseEntity.status(409).build();
        }
        Member saved = repo.save(new Member(req.email()));
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> get(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    record CreateRequest(String email) {}
}