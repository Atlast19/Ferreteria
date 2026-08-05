package com.PracticaFerreteria.Ferreteria.controllers;

import com.PracticaFerreteria.Ferreteria.models.Productos;
import com.PracticaFerreteria.Ferreteria.services.interfaces.IProductoService;


import org.hibernate.annotations.NotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/productos")
public class ProductoController {

    private final IProductoService _service;

    public ProductoController(IProductoService service) {
        _service = service;
    }

    @GetMapping("/GetAllProductos")
    public List<Productos> GetAllProductos(){
        return _service.GetAllProductos();
    }

    @GetMapping("/GetProductoById/{id}")
    public ResponseEntity<?> GetProductoById (@PathVariable Long id)
    {
        Productos producto = _service.GetProductosById(id);

        if(producto == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontraron los datos solicitados");
        }

        return ResponseEntity.ok(producto);
    }


    @PostMapping("/CreateProducto")
    public ResponseEntity<?> CreateProducto (@RequestBody Productos prod)
    {
        Productos producto = _service.CreateProducto(prod);

        if(producto == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear el producto");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(producto);

    }

    @DeleteMapping("/DeleteProducto/{id}")
    public ResponseEntity<?> DeleteProducto(@PathVariable Long id)
    {
        boolean producto = _service.DeleteProductoById(id);

        if(producto == false)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Registro a eliminar no encontrado");
        }

        return ResponseEntity.ok("Producto eliminado correctamente");
    }

        @PutMapping("/UpdateProducto/{id}")
        public ResponseEntity<?> UpdateProductoById (@PathVariable Long id, @RequestBody Productos prod)
        {
            Productos producto = _service.UpdateProductoById(id, prod);

            if(producto == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron los datos a actualizar");
            }

            return ResponseEntity.ok(producto);
        }
}
