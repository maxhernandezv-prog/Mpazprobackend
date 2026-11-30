package com.duoc.mpazprobackend.controller;

import com.duoc.mpazprobackend.model.AsignaturaEntity;
import com.duoc.mpazprobackend.model.RegistroProgresoEntity;
import com.duoc.mpazprobackend.model.UnidadEntity;
import com.duoc.mpazprobackend.model.UsuarioEntity;
import com.duoc.mpazprobackend.repository.AsignaturaRepository;
import com.duoc.mpazprobackend.repository.RegistroProgresoRepository;
import com.duoc.mpazprobackend.repository.UnidadRepository;
import com.duoc.mpazprobackend.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MpazController {

    private final UsuarioRepository usuarioRepo;
    private final AsignaturaRepository asignaturaRepo;
    private final UnidadRepository unidadRepo;
    private final RegistroProgresoRepository registroProgresoRepository;

    public MpazController(UsuarioRepository usuarioRepo,
                          AsignaturaRepository asignaturaRepo,
                          UnidadRepository unidadRepo, RegistroProgresoRepository registroProgresoRepository) {
        this.usuarioRepo = usuarioRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.unidadRepo = unidadRepo;
        this.registroProgresoRepository = registroProgresoRepository;
    }

    // REGISTRO DE USUARIOS
    @PostMapping("/auth/registro")
    public ResponseEntity registrar(@RequestBody UsuarioEntity nuevo) {
        Map<String, Object> resp = new HashMap<>();
        if (usuarioRepo.findByCorreoIgnoreCase(nuevo.getCorreo()).isPresent()) {
            resp.put("exito", false);
            resp.put("mensaje", "El correo ya está registrado.");
            return ResponseEntity.badRequest().body(resp);
        }
        UsuarioEntity guardado = usuarioRepo.save(nuevo);
        resp.put("exito", true);
        resp.put("mensaje", "Cuenta creada correctamente.");
        resp.put("usuario", guardado);
        return ResponseEntity.ok(resp);
    }

    // INICIO DE SESIÓN
    @PostMapping("/auth/login")
    public ResponseEntity login(@RequestBody Map<String, String> credenciales) {
        String correo = credenciales.getOrDefault("correo", "").trim();
        String contrasena = credenciales.getOrDefault("contrasena", "");
        Map<String, Object> resp = new HashMap<>();

        return usuarioRepo.findByCorreoIgnoreCase(correo)
                .filter(u -> u.getContrasena().equals(contrasena))
                .map(u -> {
                    resp.put("exito", true);
                    resp.put("mensaje", "Bienvenido, " + u.getNombre());
                    resp.put("usuario", u);
                    return ResponseEntity.ok(resp);
                })
                .orElseGet(() -> {
                    resp.put("exito", false);
                    resp.put("mensaje", "Correo o contraseña incorrectos.");
                    return ResponseEntity.status(401).body(resp);
                });
    }

    // ASIGNATURAS Y UNIDADES
    @GetMapping("/asignaturas")
    public List<AsignaturaEntity> listarAsignaturas() {
        return asignaturaRepo.findAll();
    }

    @PostMapping("/asignaturas")
    public AsignaturaEntity crearAsignatura(@RequestBody AsignaturaEntity asignatura) {
        return asignaturaRepo.save(asignatura);
    }

    @GetMapping("/unidades")
    public List<UnidadEntity> listarUnidades(@RequestParam(required = false) String estado) {
        if (estado != null && !estado.isBlank()) {
            return unidadRepo.findByEstado(estado);
        }
        return unidadRepo.findAll();
    }

    @PostMapping("/unidades")
    public UnidadEntity crearUnidad(@RequestBody UnidadEntity unidad) {
        if (unidad.getEstado() == null || unidad.getEstado().isBlank()) {
            unidad.setEstado("En revisión");
        }
        return unidadRepo.save(unidad);
    }

    //ACTUALIZAR ESTADO (UTP / DOCENTE)
    @PutMapping("/unidades/{id}/estado")
    public ResponseEntity<UnidadEntity> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return unidadRepo.findById(id).map(u -> {
            if (body.containsKey("estado")) {
                u.setEstado(body.get("estado"));
            }
            if (body.containsKey("observacionUtp")) {
                u.setObservacionUtp(body.get("observacionUtp"));
            }
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

// REGISTRO DE PROGRESO Y CALIFICACIONES
    @GetMapping("/api/progreso")
    public List<RegistroProgresoEntity> listarProgreso() {
    return registroProgresoRepository.findAllByOrderByIdRegistroDesc();
}

    @PostMapping("/api/progreso")
    public RegistroProgresoEntity guardarProgreso(@RequestBody RegistroProgresoEntity registro) {
        return registroProgresoRepository.save(registro);
    }
}