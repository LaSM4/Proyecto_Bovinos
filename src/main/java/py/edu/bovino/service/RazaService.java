package py.edu.bovino.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import py.edu.bovino.dto.request.RazaRequest;
import py.edu.bovino.dto.response.RazaResponse;
import py.edu.bovino.repository.RazaRepository;

@Service
@RequiredArgsConstructor
public class RazaService {

    private final RazaRepository razaRepository;

    public List<RazaResponse> listarTodas() {
        return null;
    }

    public RazaResponse buscarPorId(Long id) {
        return null;
    }

    public RazaResponse crear(RazaRequest request) {
        return null;
    }
}
