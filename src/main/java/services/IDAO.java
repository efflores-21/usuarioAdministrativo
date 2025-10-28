package services;

import model.usuarioAdministrativo;

import java.util.List;

public interface IDAO<T> {
    void create(T entity);
    T findById(Integer id);
    List<T> listAll();
    void update(T entity);
    void delete(T entity);
}
