package com.ces2.clase1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;



@Controller
public class Controlador1 {

    final List<String> amigos =
            List.of( "Brayan" , "Natalia" , "Nestor" , "Raul" , "Sara" , "Samuel", "Zoraida" );

    @GetMapping("peticion1")
    public String peticion1(Model model){



        List<String> amigos2 = new ArrayList<>();

        /*
        for ( int i = 0; i < amigos.size(); i++) {
            amigos2.add(amigos.get(i).toUpperCase());
        }
        */


        /*
        for (String name : amigos) {
            amigos2.add(name.toUpperCase());
        }*/

        /*
        amigos2 = amigos.stream()
                .map(s->s.toUpperCase())
                .collect(Collectors.toList());

         */

        amigos2 = amigos.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        model.addAttribute("amigos", amigos2);

        return "vista1";
    }

    @GetMapping("peticion2")
    public String peticion2(Model model){

        /*
        List<Integer> numeroCaracteres = amigos.stream()
                .map(String::length)
                .toList();
         */

        List<Integer> numeroCaracteres = amigos.stream()
                .map(n->n.length())
                .toList();




        model.addAttribute("amigos", amigos);
        model.addAttribute("numeros", numeroCaracteres);

        return "vista2";
    }

    @GetMapping("peticion3")
    public String peticion3(Model model){

        List<String> empiezanConN = new ArrayList<>();

        /*
        for(String name: amigos){
            if(name.startsWith("N")){
                empiezanConN.add(name);
            }
        }*/

        empiezanConN = amigos.stream()
                    .filter(name->name.startsWith("N"))
                    .toList();


        model.addAttribute("amigos",empiezanConN);
        return "vista3";
    }

    @GetMapping("peticion4")
    public String peticion4(Model model){
        List<String> amigos2 = new ArrayList<>();
        amigos2 = amigos.stream()
                .skip(4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        model.addAttribute("amigos", amigos2);

        return "vista1";
    }

    @GetMapping("peticion5")
    public String peticion5(Model model){
        List<String> amigos2 = new ArrayList<>();
        amigos2 = amigos.stream()
                .dropWhile(name -> name.length() != 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        model.addAttribute("amigos", amigos2);

        return "vista1";
    }

    @GetMapping("peticion6")
    public String peticion6(Model model){
        List<String> amigos2 = new ArrayList<>();
        amigos2 = amigos.stream()
                .limit(3)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        model.addAttribute("amigos", amigos2);

        return "vista1";
    }

    @GetMapping("peticion7")
    public String peticion7(Model model){
        List<String> amigos2 = new ArrayList<>();
        amigos2 = amigos.stream()
                .takeWhile(name -> name.length() != 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        model.addAttribute("amigos", amigos2);

        return "vista1";
    }


    @GetMapping("peticion8")
    public String peticion8(Model model){

        final List<String> nacional =
                List.of("Brayan","Natalia","Nidia","Ramiro","Sara","Samuel");

        final List<String> medellin =
                List.of("Brayan","Jaqueline","John","Miguel");

        final List<String> envigado =
                List.of("Catalina","Kevin","Nick","Paula","Sack");

        /*
        final List<String> nacionalStartN =
                nacional.stream()
                        .filter(name -> name.startsWith("N"))
                        .toList();

        final List<String> medellinStartN =
                medellin.stream()
                        .filter(name -> name.startsWith("N"))
                        .toList();

        final List<String> envigadoStartN =
                envigado.stream()
                        .filter(name -> name.startsWith("N"))
                        .toList();
         */

        final Predicate<String> empiezaConN = name -> name.startsWith("N");

        final List<String> nacionalStartN =
                nacional.stream()
                        .filter(empiezaConN)
                        .toList();

        final List<String> medellinStartN =
                medellin.stream()
                        .filter(empiezaConN)
                        .toList();

        final List<String> envigadoStartN =
                envigado.stream()
                        .filter(empiezaConN)
                        .toList();


        model.addAttribute("nacional", nacionalStartN);
        model.addAttribute("medellin", medellinStartN);
        model.addAttribute("envigado", envigadoStartN);

        return "vista4";
    }

    public static Predicate<String> revisarSiEmpiezaCon(String letra) {
        return name -> name.startsWith(letra);
    }

    @GetMapping("peticion9")
    public String peticion9(Model model){

        final List<String> nacional =
                List.of("Brayan","Natalia","Nidia","Ramiro","Sara","Samuel");

        final List<String> medellin =
                List.of("Brayan","Jaqueline","John","Miguel");

        final List<String> envigado =
                List.of("Catalina","Kevin","Nick","Paula","Sack");

        final List<String> nacionalStartN =
                nacional.stream()
                        .filter(revisarSiEmpiezaCon("N"))
                        .toList();

        final List<String> nacionalStartB =
                nacional.stream()
                        .filter(revisarSiEmpiezaCon("B"))
                        .toList();


        model.addAttribute("nacional1", nacionalStartN);
        model.addAttribute("nacional2", nacionalStartB);

        return "vista5";
    }

    @GetMapping("peticion10")
    public String peticion10(Model model){

        final List<String> nacional =
                List.of("Brayan","Natalia","Nidia","Ramiro","Sara","Samuel");

        final List<String> medellin =
                List.of("Brayan","Jaqueline","John","Miguel");

        final List<String> envigado =
                List.of("Catalina","Kevin","Nick","Paula","Sack");

        final Function<String, Predicate<String>> empiezaConLetra =
                letra -> name -> name.startsWith(letra);


        final List<String> nacionalStartN =
                nacional.stream()
                        .filter(empiezaConLetra.apply("N"))
                        .toList();

        final List<String> nacionalStartB =
                nacional.stream()
                        .filter(empiezaConLetra.apply("B"))
                        .toList();


        model.addAttribute("nacional1", nacionalStartN);
        model.addAttribute("nacional2", nacionalStartB);

        return "vista5";
    }

    @GetMapping("peticion11")
    public String peticion11(Model model){

        final String letra = "X";

        final Optional<String> nombreHallado = amigos.stream()
                        .filter(name -> name.startsWith(letra))
                        .findFirst();

        String salida = String.format("Primer nombre que comienza con %s: %s",
                letra,nombreHallado.orElse("No se encontro nombre.")
                );

        model.addAttribute("letra", letra);
        model.addAttribute("salida", salida);

        return "vista6";
    }

    @GetMapping("peticion12")
    public String peticion12(Model model){

        final Integer total = amigos.stream()
                        .mapToInt(String::length)
                        .sum();

        String salida = String.format("Total number of characters in all names: %s", total);


        model.addAttribute("salida", salida);

        return "vista7";
    }

    @GetMapping("peticion13")
    public String peticion13(Model model){

        final Optional<String> nombreLargo =
                amigos.stream()
                        .reduce((name1, name2) ->
                                name1.length() >= name2.length() ? name1 : name2);


        String salida = String.format("The longest name: %s",
                nombreLargo.orElse("No se encontro nombre más largo.")
        );

        model.addAttribute("salida", salida);

        /*
        final Optional<String> nombreLargo2 =
                amigos.stream()
                        .max(java.util.Comparator.comparing(String::length));

        String salida2 = String.format("The longest name: %s",
                nombreLargo2.orElse("No se encontro nombre más largo.")
        );

        model.addAttribute("salida", salida2);
        */

        return "vista8";
    }

    @GetMapping("peticion15")
    public String peticion15(Model model){

        StringBuilder salida = new StringBuilder();

        /*
        for(String name: amigos){
            salida.append(name).append(", ");
        }
        model.addAttribute("salida", salida);
        */

        /*
        for ( int i = 0; i < amigos.size() - 1; i++) {
            salida.append(amigos.get(i)).append(", ");
        }
        salida.append(amigos.getLast());
        model.addAttribute("salida", salida);
        */

        //model.addAttribute("salida", String.join(", ",amigos));

        /*
        String salida2 = amigos.stream()
                .collect(Collectors.joining(", "));

        model.addAttribute("salida", salida2);
        */

        String salida2 = amigos.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));

        model.addAttribute("salida", salida2);

        return "vista9";
    }

}
