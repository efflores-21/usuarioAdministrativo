package test;

import model.rol;
import model.usuarioAdministrativo;
import services.IDAO;
import services.DAO;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DAO dao = new DAO();
        usuarioAdministrativo user1 = new usuarioAdministrativo("usuario1","numero1");
        usuarioAdministrativo user2 = new usuarioAdministrativo("usuario2","numero2");
        dao.create(user1);
        dao.create(user2);

        rol rolAdmin = new rol();
        rolAdmin.setNombre("ADMIN");
        rolAdmin.setUsuario(user1);
        dao.create(rolAdmin);

        rol rolUser = new rol();
        rolUser.setNombre("USER");
        rolUser.setUsuario(user1);
        dao.create(rolUser);

        System.out.println("Lista de usuarios");
        dao.listAll().forEach(System.out::println);

        System.out.println("Buscar por ID 1");
        usuarioAdministrativo foundUser = dao.findById(1);
        System.out.println(foundUser);

        if(foundUser!=null){
            foundUser.setApellido("Gonzalez");
            dao.update(foundUser);
            System.out.println("Usuario actualizado:" + dao.findById(1));
        }

        System.out.println("Desactivar usuario con ID 2");
        dao.desactivarUsuario(2);

        System.out.println("Lista Final");
        dao.listAll().forEach(System.out::println);
    }
}
