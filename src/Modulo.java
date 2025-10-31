public class Modulo {

    String moduloProfesional;
    int horasSemanales;
    String profesor;
    String curso;

    public String getModuloProfesional() {
        return moduloProfesional;
    }
    public int getHorasSemanales() {
        return horasSemanales;
    }
    public String getProfesor() {
        return profesor;
    }
    public String getCurso() {
        return curso;
    }
    public void setModuloProfesional(String moduloProfesional) {
        this.moduloProfesional = moduloProfesional;
    }
    public void setHorasSemanales(int horasSemanales) {
        this.horasSemanales = horasSemanales;
    }
    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Modulo(String moduloProfesional, int horasSemanales, String profesor, String curso) {
        this.moduloProfesional = moduloProfesional;
        this.horasSemanales = horasSemanales;
        this.profesor = profesor;
        this.curso = curso;
    }
    @Override
    public String toString() {
        return "Modulo: [moduloProfesional=" + moduloProfesional + ", horasSemanales=" + horasSemanales + ", profesor="
                + profesor + ", curso=" + curso + "]";
    }

}
