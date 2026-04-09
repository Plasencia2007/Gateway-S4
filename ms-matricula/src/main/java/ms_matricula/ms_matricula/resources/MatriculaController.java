package ms_matricula.ms_matricula.resources;

import ms_matricula.ms_matricula.entities.Matricula;
import ms_matricula.ms_matricula.repositories.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @GetMapping
    public List<Matricula> getAll() {
        return matriculaRepository.findAll();
    }

    @PostMapping
    public Matricula create(@RequestBody Matricula matricula) {
        return matriculaRepository.save(matricula);
    }

    @GetMapping("/test")
    public String test(@RequestHeader(value = "Usuario", required = false) String usuario) {
        return "Microservicio Matriculas funcionando. Usuario header: " + usuario;
    }
}
