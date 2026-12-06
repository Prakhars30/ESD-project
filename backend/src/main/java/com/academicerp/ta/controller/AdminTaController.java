package com.academicerp.ta.controller;

import com.academicerp.ta.dto.TaDto;
import com.academicerp.ta.service.TaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminTaController {

    private final TaService taService;

    public AdminTaController(TaService taService) {
        this.taService = taService;
    }

    @GetMapping("/tas")
    public List<TaDto> allTas() {
        return taService.getAllTas();
    }

    @DeleteMapping("/tas/{id}")
    public ResponseEntity<Void> removeTa(@PathVariable("id") Integer id) {
        taService.removeTaAsAdmin(id);
        return ResponseEntity.noContent().build();
    }
}
