import java.time.LocalDate;

import br.dio.desafio.dominio.Bootcamp;
import br.dio.desafio.dominio.Curso;
import br.dio.desafio.dominio.Dev;
import br.dio.desafio.dominio.Mentoria;

public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso Js");
        curso2.setDescricao("Descrição curso js");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de java");
        mentoria.setDescricao("Descrição mentoria de java");
        mentoria.setData(LocalDate.now());

        /*
         * /
         * System.out.println(curso1);
         * System.out.println(curso2);
         * System.out.println(mentoria);
         */

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devGustavo = new Dev();
        devGustavo.setNome("Gustavo");
        devGustavo.inscreverBootcamp(bootcamp);

        System.out.println("Conteudos inscritos Gustavo:" + devGustavo.getConteudosInscritos());
        devGustavo.progredir();
        devGustavo.progredir();
        System.out.println("=================================");
        System.out.println("Conteudos inscritos Gustavo:" + devGustavo.getConteudosInscritos());
        System.out.println("Conteudos concluidos Gustavo:" + devGustavo.getConteudosConcluidos());
        System.out.println("XP:" + devGustavo.calcularTotalXp());

        System.out.println("=================================");

        Dev devJaine = new Dev();
        devJaine.setNome("Jaine");
        devJaine.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos Jaine:" + devJaine.getConteudosInscritos());
        devJaine.progredir();
        devJaine.progredir();
        devJaine.progredir();
        System.out.println("=================================");
        System.out.println("Conteudos inscritos Jaine:" + devJaine.getConteudosInscritos());
        System.out.println("Conteudos concluidos Jaine:" + devJaine.getConteudosConcluidos());
        System.out.println("XP:" + devJaine.calcularTotalXp());

    }
}
