package com.academicerp.ta.controller;

import com.academicerp.ta.dto.AssignTaRequest;
import com.academicerp.ta.dto.CourseDto;
import com.academicerp.ta.dto.StudentDto;
import com.academicerp.ta.dto.TaDto;
import com.academicerp.ta.service.TaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
public class FacultyTaController {

    private final TaService taService;

    public FacultyTaController(TaService taService) {
        this.taService = taService;
    }

    @GetMapping("/courses")
    public List<CourseDto> myCourses(@AuthenticationPrincipal OidcUser user) {
        return taService.getCoursesTaughtBy(user.getEmail());
    }

    @GetMapping("/students")
    public List<StudentDto> students() {
        return taService.getAllStudents();
    }

    @GetMapping("/tas")
    public List<TaDto> myTas(@AuthenticationPrincipal OidcUser user) {
        return taService.getTasForFaculty(user.getEmail());
    }

    @PostMapping("/tas")
    public ResponseEntity<TaDto> registerTa(@AuthenticationPrincipal OidcUser user,
                                            @Valid @RequestBody AssignTaRequest request) {
        TaDto created = taService.registerTa(user.getEmail(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/tas/{id}")
    public ResponseEntity<Void> removeTa(@AuthenticationPrincipal OidcUser user,
                                         @PathVariable("id") Integer id) {
        taService.removeTaAsFaculty(user.getEmail(), id);
        return ResponseEntity.noContent().build();
    }
}
