import Config.ConexionSQLite;
import Modelo.Alumno;
import Modelo.Asignatura;
import Repositorio.AlumnoDAO;
import Repositorio.AsignaturaDAO;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ConexionSQLite Objconexion = new ConexionSQLite();
        boolean resultado= Objconexion.esConexionCorrecta();

        if (resultado) {
            AlumnoDAO ObjAlumnoDAO = new AlumnoDAO();
            AsignaturaDAO ObjAsignaturaDAO = new AsignaturaDAO();
            ObjAlumnoDAO.crearTabla();
            Alumno ObjAlumno1=new Alumno(0,"Pedro",24);
            Alumno ObjAlumno2=new Alumno(0,"Maria",25);
            Alumno ObjAlumno3=new Alumno(0,"Juan",26);

            Asignatura ObjAsignatura1=new Asignatura(0,"Mate");
            Asignatura ObjAsignatura2=new Asignatura(0,"Lengua");
            Asignatura ObjAsignatura3=new Asignatura(0,"Sociales");

//            ObjAlumnoDAO.insertarAlumno(ObjAlumno1);
//            ObjAlumnoDAO.insertarAlumno(ObjAlumno2);
//            ObjAlumnoDAO.insertarAlumno(ObjAlumno3);
//            ObjAsignaturaDAO.insertarAsignatura(ObjAsignatura1);
//            ObjAsignaturaDAO.insertarAsignatura(ObjAsignatura2);

            ArrayList<Alumno> ObjArray=new ArrayList<Alumno>();
            ObjArray= ObjAlumnoDAO.MostrarRegistros();
            for (Alumno objAlumno : ObjArray) {
                System.out.println(objAlumno);
            }

            ObjAsignaturaDAO.MostrarAsignaturas();
            System.out.println("Conexion establecida con la base de datos");

        }
        else {
            System.out.println("Error al conectar con la base de datos");
        }
    }
}
