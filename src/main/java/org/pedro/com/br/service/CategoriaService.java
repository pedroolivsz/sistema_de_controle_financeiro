package org.pedro.com.br.service;

import org.pedro.com.br.model.Categoria;
import org.pedro.com.br.repository.CategoriaRepository;

import java.util.List;

public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public boolean duplicationOfCategories(Categoria category) {

        List<Categoria> categories = listAll();

        for(Categoria compareCategory : categories) {
            if(compareCategory.equals(category)) {
                return true;
            }
        }

        return false;

    }

    public boolean create(Categoria category) {

        if(duplicationOfCategories(category)) {
            return false;
        }

        categoriaRepository.create(category);

        return true;

    }

    public List<Categoria> listAll() {

        return categoriaRepository.list();

    }

    public void update(int id, Categoria category) {

        categoriaRepository.update(id, category);

    }

    public void delete(int id) {

        categoriaRepository.delete(id);

    }

    public Categoria searchId(int id) {

        return categoriaRepository.searchIdCategory(id);

    }

}
