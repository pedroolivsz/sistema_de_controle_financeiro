package org.pedro.com.br.controller;

import org.pedro.com.br.model.Categoria;
import org.pedro.com.br.model.Tipo;
import org.pedro.com.br.service.CategoriaService;

import java.util.List;

public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    public boolean createCategory(String name, Tipo type) {

        Categoria newCategory = new Categoria(name, type);

        return categoriaService.create(newCategory);

    }

    public List<Categoria> listCategories() { return categoriaService.listAll(); }

    public boolean updateCategories(int searchId, String nameCategory, Tipo typeCategory) {

        Categoria novaCategoria = new Categoria(nameCategory, typeCategory);

        if(categoriaService.duplicationOfCategories(novaCategoria)) {
            return false;
        }

        categoriaService.update(searchId, novaCategoria);

        return true;

    }

    public boolean deleteCategory(int serachId) {

        if(buscarPorId(serachId) == null) {
            return false;
        }

        categoriaService.delete(serachId);

        return true;

    }

    public Categoria buscarPorId(int buscarId) {

        return categoriaService.searchId(buscarId);

    }

}
