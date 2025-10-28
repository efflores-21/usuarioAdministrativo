package services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import model.usuarioAdministrativo;

import java.util.List;

public class DAO implements IDAO{
    @Override
    public void create(Object entity) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
    }

    @Override
    public usuarioAdministrativo findById(Integer id) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        return em.find(usuarioAdministrativo.class, id);
    }

    @Override
    public List<usuarioAdministrativo> listAll() {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        TypedQuery<usuarioAdministrativo> query = em.createQuery("SELECT u FROM usuarioAdministrativo u", usuarioAdministrativo.class);
        return query.getResultList();
    }

    @Override
    public void update(Object entity) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        em.getTransaction().begin();
        em.merge(entity);
        em.getTransaction().commit();
    }

    @Override
    public void delete(Object entity) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        em.getTransaction().begin();
        em.remove(entity);
        em.getTransaction().commit();
    }

    public void desactivarUsuario(Integer id) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        em.getTransaction().begin();
        usuarioAdministrativo user = em.find(usuarioAdministrativo.class, id);
        if (user != null&& user.getActivo()) {
            user.setActivo(false);
            em.merge(user);
            System.out.println("Usuario" + id + " desactivado.");
        } else {
            System.out.println("Usuario no encontrado o ya desactivado.");
        }
        em.getTransaction().commit();
    }
}
