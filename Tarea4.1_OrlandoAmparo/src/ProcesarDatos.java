/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author orlan
 */
public class ProcesarDatos {
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestreCursado;
    
    public ProcesarDatos()
    {
        this.matricula = "";
        this.nombres = "";
        this.apellidos = "";
        this.cuatrimestreCursado = "";
    }
    
    public String getMatricula()
    {
        return matricula;
    }
    
    public void setMatricula(String matricula)
    {
        this.matricula = matricula;
    }
    
    public String getNombres()
    {
        return nombres;
    }
    
    public void setNombres(String nombres)
    {
        this.nombres = nombres;
    }
    
    public String getApellidos()
    {
        return apellidos;
    }
    
    public void setApellidos(String apellidos)
    {
        this.apellidos = apellidos;
    }
    
    public String getCuatrimestreCursado()
    {
        return cuatrimestreCursado;
    }
    
    public void setCuatrimestreCursado(String cuatrimestreCursado)
    {
        this.cuatrimestreCursado = cuatrimestreCursado;
    }
    
    public void capturarDatos(String matricula, String nombres, String apellidos, String cuatrimestreCursado)
    {
        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestreCursado = cuatrimestreCursado;
    }
    
    public String presentarDatos()
    {
        return "Matricula: " + this.matricula + "\n\nNombres: " + this.nombres + "\n\nApellidos: " + this.apellidos + "\n\nCuatrimestre Cursado: " + this.cuatrimestreCursado;
    }
    
}
