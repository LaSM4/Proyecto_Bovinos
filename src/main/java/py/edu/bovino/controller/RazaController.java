package py.edu.bovino.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import py.edu.bovino.dto.request.RazaRequest;
import py.edu.bovino.dto.response.RazaResponse;
import py.edu.bovino.service.RazaService;

@RestController
@RequestMapping("/api/razas")
@RequiredArgsConstructor
public class RazaController {

    private final RazaService razaService;

    @GetMapping
    public ResponseEntity<List<RazaResponse>> listarTodas() {
        return ResponseEntity.ok(razaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RazaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(razaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<RazaResponse> crear(@RequestBody RazaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(razaService.crear(request));
    }
}