package com.example.bibliotecaduoc.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class libro {

    private int id;
    private String titulo;
    private String isdn;
    private String editorial;
    private String autor;
    private int fechaPublicacion;


}
