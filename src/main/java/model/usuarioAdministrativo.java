package model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario_administrativo")
public class usuarioAdministrativo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_admin_seq")
    @SequenceGenerator(name = "usuario_admin_seq", sequenceName = "usuario_admin_seq", allocationSize = 1)
    private Integer id;
    private String nombre;
    private String apellido;

    public usuarioAdministrativo(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.activo = true;
    }
    public usuarioAdministrativo() {
    }
    @Column(nullable = false)
    private Boolean activo = true;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private java.util.Set<rol> roles;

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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Boolean getActivo() {
        return  activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "usuarioAdministrativo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", activo=" + activo +
                '}';
    }
}
