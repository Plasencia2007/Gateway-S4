package ms_curso.ms_curso.resources;

import ms_curso.ms_curso.entities.Curso;
import ms_curso.ms_curso.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public List<Curso> getAll() {
        return cursoService.findAll();
    }

    @PostMapping
    public Curso create(@RequestBody Curso curso) {
        return cursoService.save(curso);
    }

    @GetMapping("/test")
    public String test(@RequestHeader(value = "Usuario", required = false) String usuario) {
        return "Microservicio Cursos funcionando. Usuario header: " + usuario;
    }
}
