package model;

import jakarta.persistence.*;

@Entity
@Table(name = "rol")
public class rol {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rol_seq")
    @SequenceGenerator(name = "rol_seq", sequenceName = "rol_seq", allocationSize = 1)
    private Integer id;

    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id")
    private usuarioAdministrativo usuario;

    public rol() {}

    public rol(String nombre) {
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public usuarioAdministrativo getUsuario() {
        return usuario;
    }

    public void setUsuario(usuarioAdministrativo usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "Rol{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", usuarioId=" + (usuario != null ? usuario.getId() : null) +
                '}';
    }
}