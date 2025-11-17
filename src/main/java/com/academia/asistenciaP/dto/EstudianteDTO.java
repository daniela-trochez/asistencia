package com.academia.asistenciaP.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class EstudianteDTO {
    @NotBlank(message = "dato obligatorio")
    @Size(min = 3, max = 50, message = "rango entre  3  y 50  caracteres")

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "debe tener formato valido")
    private String nombre;
    private String correo;

    public EstudianteDTO() {}
    public EstudianteDTO( String nombre, String correo) {

        this.nombre = nombre;
        this.correo = correo;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
//lo que el backend devuelve