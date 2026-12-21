package py.edu.bovino.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import py.edu.bovino.dto.request.AnimalRequest;
import py.edu.bovino.dto.response.AnimalResponse;
import py.edu.bovino.repository.AnimalRepository;

@Service
@RequiredArgsConstructor
public class AnimalService {

    private final AnimalRepository animalRepository;

    public List<AnimalResponse> listarTodas() {
        return null;
    }

    public AnimalResponse buscarPorId(Long id) {
        return null;
    }

    public AnimalResponse crear(AnimalRequest request) {
        return null;
    }
}
