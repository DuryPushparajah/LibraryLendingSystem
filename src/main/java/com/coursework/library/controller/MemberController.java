package com.coursework.library.controller;

import com.coursework.library.model.Member;
import com.coursework.library.service.MemberService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@Tag(name = "Member Management",
        description = "APIs for managing library members")
public class MemberController {

    private final MemberService memberService;


    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }


    @PostMapping
    @Operation(
            summary = "Create a member",
            description = "Registers a new library member"
    )
    public ResponseEntity<Member> createMember(
            @RequestBody Member member) {

        Member createdMember = memberService.createMember(member);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdMember);
    }

    // Retrieve all members
    @GetMapping
    @Operation(
            summary = "Get all members",
            description = "Retrieves the complete list of library members"
    )
    public ResponseEntity<List<Member>> getAllMembers() {

        List<Member> members = memberService.getAllMembers();

        return ResponseEntity.ok(members);
    }


    @GetMapping("/{id}")
    @Operation(
            summary = "Get a member by ID",
            description = "Retrieves a specific member using their ID"
    )
    public ResponseEntity<Member> getMemberById(
            @PathVariable Long id) {

        Member member = memberService.getMemberById(id);

        return ResponseEntity.ok(member);
    }


    @PutMapping("/{id}")
    @Operation(
            summary = "Update a member",
            description = "Updates the details of an existing member"
    )
    public ResponseEntity<Member> updateMember(
            @PathVariable Long id,
            @RequestBody Member updatedMember) {

        Member member = memberService.updateMember(id, updatedMember);

        return ResponseEntity.ok(member);
    }


    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a member",
            description = "Deletes a member using their ID"
    )
    public ResponseEntity<Void> deleteMember(
            @PathVariable Long id) {

        memberService.deleteMember(id);

        return ResponseEntity.noContent().build();
    }
}

