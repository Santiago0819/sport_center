package com.centrodeportivo.reservas.controller;

import com.centrodeportivo.reservas.model.Service;
import com.centrodeportivo.reservas.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    public List<Service> listar() {
        return serviceService.listar();
    }

    @GetMapping("/{id}")
    public Service obtener(@PathVariable Long id) {
        return serviceService.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Service crear(@RequestBody Service s) {
        return serviceService.crear(s);
    }

    @PutMapping("/{id}")
    public Service actualizar(@PathVariable Long id, @RequestBody Service s) {
        return serviceService.actualizar(id, s);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        serviceService.eliminar(id);
    }
}
