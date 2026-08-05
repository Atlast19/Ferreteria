package com.PracticaFerreteria.Ferreteria.services;

import com.PracticaFerreteria.Ferreteria.models.Productos;
import com.PracticaFerreteria.Ferreteria.repository.IproductoRepository;
import com.PracticaFerreteria.Ferreteria.services.interfaces.IProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService implements IProductoService {

    private  final IproductoRepository _repository;

    public ProductoService(IproductoRepository repository) {
        _repository = repository;
    }

    @Override
    public List<Productos> GetAllProductos() {
        try {
            var producto = _repository.findAll();

            if(producto == null)
            {
                return  null;
            }

            return producto;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Productos GetProductosById(Long id) {
        try {
            if(id == null){
                return null;
            }

            return _repository.findById(id).orElse(null);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Productos CreateProducto(Productos prod) {
        try {

            if(prod == null){
                return null;
            }

            return _repository.save(prod);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean DeleteProductoById(Long id) {
        try {

            var producto = GetProductosById(id);

            if(producto == null){
                return false;
            }

            _repository.delete(producto);
            return true;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Productos UpdateProductoById(Long id, Productos prod) {
        try {
            Productos producto = GetProductosById(id);

            if (producto == null)
            {
                return null;
            }

            producto.setNombreProducto(prod.getNombreProducto());
            producto.setMarca(prod.getMarca());
            producto.setPrecio(prod.getPrecio());
            producto.setStock(prod.getStock());
            producto.setDescripcion(prod.getDescripcion());

            return _repository.save(producto);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
