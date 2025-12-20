import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Course;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentorship;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Course curso1 = new Course();
        curso1.setTitle("curso java");
        curso1.setDescription("descrição curso java");
        curso1.setDuration(8);

        Course curso2 = new Course();
        curso2.setTitle("curso js");
        curso2.setDescription("descrição curso js");
        curso2.setDuration(4);

        Mentorship mentoria = new Mentorship();
        mentoria.setTitle("mentoria de java");
        mentoria.setDescription("descrição mentoria java");
        mentoria.setDate(LocalDate.now());

        /*System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria);*/

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setName("Bootcamp Java Developer");
        bootcamp.setDescription("Descrição Bootcamp Java Developer");
        bootcamp.getContents().add(curso1);
        bootcamp.getContents().add(curso2);
        bootcamp.getContents().add(mentoria);

        Dev devCamila = new Dev();
        devCamila.setName("Camila");
        devCamila.bootcampSubscription(bootcamp);
        System.out.println("Conteúdos Inscritos Camila:" + devCamila.getSubscribedContents());
        devCamila.progress();
        devCamila.progress();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos Camila:" + devCamila.getSubscribedContents());
        System.out.println("Conteúdos Concluídos Camila:" + devCamila.getConcludedContents());
        System.out.println("XP:" + devCamila.calculateTotalXP());

        System.out.println("-------");

        Dev devJoao = new Dev();
        devJoao.setName("Joao");
        devJoao.bootcampSubscription(bootcamp);
        System.out.println("Conteúdos Inscritos João:" + devJoao.getSubscribedContents());
        devJoao.progress();
        devJoao.progress();
        devJoao.progress();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos João:" + devJoao.getSubscribedContents());
        System.out.println("Conteúdos Concluidos João:" + devJoao.getConcludedContents());
        System.out.println("XP:" + devJoao.calculateTotalXP());
    }
}