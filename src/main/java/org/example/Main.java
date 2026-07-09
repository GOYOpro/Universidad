package org.example;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner lee = new Scanner(System.in);
        Listas l = new Listas();
        ArrayList<Alumnos> LGA = new ArrayList<>();
        ArrayList <Alumnos> LGB = new ArrayList<>();

        ArrayList<Materia> LmP = new ArrayList<>();
        ArrayList<Materia> LmBD = new ArrayList<>();

        ArrayList<Grupos> Listagrupos = new ArrayList<>();

        Grupos grupoA = new Grupos(3,"A","Matutino",LGA,LmP);
        Grupos grupoB = new Grupos(9,"B","Vespertino",LGB,LmBD);

        Listagrupos.add(grupoA);
        Listagrupos.add(grupoB);

        int opcion = 0;
        int opcion1 = 0;
       Grupos grupos1 = null;
       Alumnos alumnos = null;
       Materia materia = null;

       Universidad UTT = new Universidad("UTT",new Direccion("Coahuila","Torreon","Aguila","Matamoros",27020),Listagrupos);

       l.AgergarGrupos(new Grupos(3,"A","Matutino",LGA,LmP));
       l.AgergarGrupos(new Grupos(9,"B","Vespertino",LGB,LmBD));

       l.AgregarAlumnos(new Alumnos(25420063,"Jesus","Reyes",871921,"Jesi946@","Masculino"));
       l.AgregarAlumnos(new Alumnos(25420058,"Gabriel","Cabrera",872545,"GabitoPro946@","Masculino"));

        LmP.add(new Materia("Poo",new Profesor("Ramiro", 36,"Programador")));
        LmBD.add(new Materia("BaseDeDatos",new Profesor("Ana",32,"Programadora")));

       LGB.add(new Alumnos(25420064,"Gerardo","Montoya",879635,"Gerita67@","Masculino"));
       LGA.add(new Alumnos(25420069,"Said","Valenzuela",873654,"SaidV@","Masculino"));

       l.AgregarMaterias(new Materia("Poo",new Profesor("Ramiro",36,"Programdor")));
       l.AgregarMaterias(new Materia("Bd",new Profesor("Ana",32,"Bd")));

        try{

            do {
                System.out.println("---------------UTT---------------");
                System.out.println("1.Universidad");
                System.out.println("2.Grupos");
                System.out.println("3.Alumnos");
                System.out.println("4.Materias");
                opcion = lee.nextInt();
                lee.nextLine();
                switch (opcion){
                    case 1:
                        System.out.println("1.Ver direccion de la U");
                        System.out.println("2.Inf general de la U");
                        System.out.println("3.Salir");

                        opcion1 = Integer.parseInt(lee.nextLine());

                            switch (opcion1){
                                case 1:
                                    System.out.println("Nombre de la Universidad: " + UTT.getNombre());
                                    System.out.println("Direccion: " + UTT.getDireccion());
                                    break;
                                case 2:


                                    if (l.grupos.isEmpty()){
                                        System.out.println("No hay ningun grupo existente");
                                    }else{
                                        for (int i = 0; i < l.grupos.size(); i++){
                                            System.out.println("Grupos: " + (i + 1)  + " - " + l.grupos.get(i).getGrado() + l.grupos.get(i).getSeccion());
                                        }
                                        System.out.println("Ingrese la seccion del grupo");
                                        int infG = lee.nextInt();

                                        int Grupo = infG - 1;

                                        Grupos grupoSelect = l.getGrupos().get(Grupo);

                                        System.out.println("Alumnos en el Grupo: " + grupoSelect.getGrado()  + grupoSelect.getSeccion());
                                        //for para mostrar a los alumonos de X Grupo
                                        for (Alumnos alumnosenelGrupo : grupoSelect.getListaalumnos()){
                                            System.out.println(alumnosenelGrupo.getNombre());
                                        }

                                        System.out.println("Materia asignada: ");
                                        for (Materia materiadelGrupo : grupoSelect.getListamaterias()){
                                            System.out.println(materiadelGrupo.getNombre());
                                        }
                                    }
                                    break;
                                case 3:
                                    break;
                        }
                        break;
                    case 2:
                        System.out.println("1.Añadir Grupos");
                        System.out.println("2.Ver lista de Grupos");
                        System.out.println("3.Buscar a un grupo por su seccion");
                        System.out.println("4.Salir");
                        opcion1 = lee.nextInt();
                        lee.nextLine();
                            switch (opcion1){
                                case 1:
                                    System.out.println("Ingrese el grado del grupo");
                                    int grado = Integer.parseInt(lee.nextLine());

                                    System.out.println("Ingrese la seccion del grupo");
                                    String seccion = lee.nextLine();

                                    System.out.println("Ingrese el turno del grupo");
                                    String turno = lee.nextLine();

                                    grupos1 = new Grupos(grado, seccion,turno,l.alumnos,l.materias);
                                    l.grupos.add(grupos1);
                                    break;
                                case 2:
                                    for (Grupos grupos2:l.grupos){
                                        System.out.println("Grupos existentes: " + grupos2.getSeccion() + ": " + "Grado: " + grupos2.getGrado() + ": " + "Turno: " + grupos2.getTurno());
                                    }
                                    break;
                                case 3:
                                    System.out.println("Ingrese el grado del gurpo");
                                    int BuscarGrado = Integer.parseInt(lee.nextLine());

                                    Grupos SeccionGrado = l.GradoGrupo(BuscarGrado);

                                    System.out.println("Ingrese la seccion del grupo");
                                    String BuscarSeccion = lee.nextLine();

                                    Grupos SeccionEncontrada = l.SeccionGrupo(BuscarSeccion);

                                    if (SeccionEncontrada != null && SeccionGrado != null){
                                        System.out.println("Grado: " + SeccionGrado.getGrado() + ": " + "Turno: " + SeccionEncontrada.getTurno() + "Seccion: " + SeccionEncontrada.getSeccion());
                                    }else {
                                        System.out.println("!ntrodusca bein los datos¡");
                                    }
                                    break;
                                    case 4:
                                        System.out.println("Saliendo...");
                                        break;
                            }
                        break;
                    case 3:
                        System.out.println("1.Añadir Alumnos");
                        System.out.println("2.Ver lista Alumnos");
                        System.out.println("3.Buscar alumno por su matricula");
                        System.out.println("4.Añadir alumno a un grupo");
                        System.out.println("5.Salir");
                        opcion1 = Integer.parseInt(lee.nextLine());
                        switch (opcion1){
                            case 1:
                                if (l.grupos.isEmpty()){
                                    System.out.println("No hay ningun grupo existente");
                                    break;
                                }else {
                                    System.out.println("Ingrese la matricula del alumno");
                                    int matricula = Integer.parseInt(lee.nextLine());

                                    System.out.println("Ingresa el nombre del alumno");
                                    String nombre = lee.nextLine();

                                    System.out.println("Ingrese el apellido del alumno");
                                    String apellido = lee.nextLine();

                                    System.out.println("Ingrese el telefono del alumno");
                                    int telefono = Integer.parseInt(lee.nextLine());

                                    System.out.println("Ingresa el correo del alumno");
                                    String correo = lee.nextLine();

                                    System.out.println("Ingrese el sexo del alumno");
                                    String sexo = lee.nextLine();

                                     alumnos = new Alumnos(matricula, nombre, apellido, telefono, correo, sexo);
                                     l.alumnos.add(alumnos);

                                }
                                break;
                            case 2:
                                for(Alumnos alumnos1 :l.alumnos){
                                    System.out.println("Cantidad de alumnos: ");
                                    System.out.println("Lista de alumnos: " + alumnos1.getNombre() + "|" + "Matricula: " + alumnos1.getMatricula());
                                }
                                break;
                            case 3:
                                System.out.println("Ingrese la matricula del alumno: ");
                                int BuscarMatri = lee.nextInt();

                                Alumnos Alumnoencontrado = l.MatriculaAlumno(BuscarMatri);

                                if (Alumnoencontrado != null){
                                    System.out.println("¡Alumno encontrado!: " +  Alumnoencontrado.getNombre());
                                }else {
                                    System.out.println("No existe la matricula: " + BuscarMatri);
                                }
                                break;
                            case 4:
                                for (int i = 0; i < l.alumnos.size(); i++){
                                    System.out.println("Alumnos: " + (i + 1) + " - " + l.alumnos.get(i).getNombre());
                                }
                                System.out.println("Seleccione a que alumno quiere añadir a X grupo: ");
                                int alumnoSeleccionado = Integer.parseInt(lee.nextLine());

                                int Alumno = alumnoSeleccionado -1;

                                Alumnos alumnos1 = l.getAlumnos().get(Alumno);
//---------------------------------------------------------------------------------------------------------------------//
                                //Recorremos la lista de los grupos creados para mostrarlos
                                for (int i = 0; i < l.grupos.size(); i++){
                                    System.out.println("Grupos: " + (i + 1) + " - " + l.grupos.get(i).getGrado() + l.grupos.get(i).getSeccion());
                                }
                                //Pedimos al usuario que seleccione el grupo donde quiere ser asignado
                                System.out.println("Ingrese el grupo para asignar: ");
                                int GrupoAsignado = Integer.parseInt(lee.nextLine());

                                //guardamos el grupo asignado a la variable grupos1 y a GrupoAsignado le restamos 1 porque el grupo esta en la posicion 0
                                //|0 = grupo| si no les restamos el 1 al momento de que el programa seleccione la posicion |1 = nada| el progrma colapsara
                                grupos1 = l.grupos.get(GrupoAsignado - 1);

                                //Agregamos al alumno a nuestra listaalumnos que lo asignara a un grupo
                                grupos1.getListaalumnos().add(alumnos1);
                                break;
                            case 5:
                                System.out.println("Saliendo");
                                break;
                        }
                        break;
                    case 4:
                        System.out.println("1.Añadir Materias");
                        System.out.println("2.Ver lista de Materias");;
                        System.out.println("3.Añadir materia a grupo");
                        System.out.println("4.Salir");
                        opcion1 = Integer.parseInt(lee.nextLine());
                        switch (opcion1){
                            case 1:
                                if (l.grupos.isEmpty()){
                                    System.out.println("Debes crear un grupo");
                                }else {
                                    System.out.println("Ingrese el nombre de la materia");
                                    String nombreMateria = lee.nextLine();

                                    System.out.println("Ingrese el profesor asignado");
                                    String nombreProfesor = lee.nextLine();

                                    System.out.println("Ingrese la edad del profesor");
                                    int edadProfesor = Integer.parseInt(lee.nextLine());

                                    System.out.println("Ingrese la especialidad del profesor");
                                    String especialidadProfesor = lee.nextLine();

                                    materia = new Materia(nombreMateria,new Profesor(nombreProfesor,edadProfesor,especialidadProfesor));
                                    l.materias.add(materia);
                                }
                                break;
                            case 2:
                                for(Materia materia1 : l.materias){
                                    System.out.println("Materias: " + materia1.getNombre() + "|" + materia1.getProfesor());
                                }
                                break;
                            case 3:
                                for (int i = 0; i < l.materias.size(); i++){
                                    System.out.println("Materias: " + (i + 1) + " - " + l.materias.get(i).getNombre());
                                }
                                int materiaSeleccionada;
                                materiaSeleccionada = Integer.parseInt(lee.nextLine());
                                int MateriaSeleccionada = materiaSeleccionada - 1;

                                 materia = l.getMaterias().get(MateriaSeleccionada);

                                //-----------------------------------------------------------------------------//
                                for (int i = 0; i < l.grupos.size(); i++){
                                    System.out.println("Grupos: " + (i + 1) + " - " + l.grupos.get(i).getGrado() + l.grupos.get(i).getSeccion());
                                }
                                System.out.println("Ingrese el grupo para asignar: ");
                                int GrupoAsignado = Integer.parseInt(lee.nextLine());

                                grupos1 = l.grupos.get(GrupoAsignado - 1);

                                grupos1.getListamaterias().add(materia);

                                break;
                            case 4:
                                System.out.println("Saliendo...");
                                break;
                        }
                        break;
                }
            }while (opcion != 5);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}