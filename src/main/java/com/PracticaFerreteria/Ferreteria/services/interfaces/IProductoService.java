package com.PracticaFerreteria.Ferreteria.services.interfaces;

import com.PracticaFerreteria.Ferreteria.models.Productos;

import java.util.List;


public interface IProductoService {

    List<Productos> GetAllProductos();

    Productos GetProductosById (Long id);

    Productos CreateProducto (Productos prod);

    Boolean DeleteProductoById (Long id);

    Productos UpdateProductoById (Long id, Productos prod);
}
