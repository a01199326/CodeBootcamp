class Alumno {
    private String nombre;
    private int edad;
    private String grupo = "1";
    private String matricula = "";
    private int grado = -1;
    private String sexo = "";
    private double calificacion[] = {};

    public Alumno(String nombre, int edad, String matricula, String sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.matricula = matricula;
        this.sexo = sexo;
    }

    public String nombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
}
