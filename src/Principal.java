import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import model.Funcionario;

/**
 * Classe principal para executar o programa de gerenciamento de funcionários.
 * Realiza operações como inserção, remoção, formatação e agrupamento de funcionários.
 * Utiliza recursos de Java 8, como Streams e Lambdas, para manipulação eficiente dos dados.
 * O programa é estruturado para ser claro e fácil de entender, com formatação consistente e comentários explicativos.
 * 
 * @author Victor Rossano
 * 
*/
public class Principal {

    public static void main(String[] args) {

        // Formatadores reutilizados em todo o código
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getInstance(Locale.of("pt", "BR"));
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);

        // 3.1 – Inserir funcionários conforme tabela
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990, 5,  12), new BigDecimal("2284.38"),  "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961, 5,   2), new BigDecimal("9836.14"),  "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995, 1,   5), new BigDecimal("2234.68"),  "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993, 3,  31), new BigDecimal("4071.84"),  "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994, 7,   8), new BigDecimal("3017.45"),  "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5,  24), new BigDecimal("1606.85"),  "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996, 9,   2), new BigDecimal("2799.93"),  "Gerente"));

        // 3.2 – Remover João
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

        // 3.3 – Imprimir todos os funcionários formatado
        System.out.println("=== FUNCIONÁRIOS ===");
        for (Funcionario f : funcionarios) {
            System.out.printf("%s | %s | %s | %s%n",
                f.getNome(),
                f.getDataNascimento().format(formatter),
                nf.format(f.getSalario()),
                f.getFuncao()
            );
        }

        // 3.4 – Aumento de 10%
        for (Funcionario f : funcionarios) {
            f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));
        }

        // 3.5 – Agrupar por função
        Map<String, List<Funcionario>> agrupado =
                funcionarios.stream().collect(Collectors.groupingBy(Funcionario::getFuncao));

        // 3.6 – Imprimir agrupados por função
        System.out.println("\n=== AGRUPADOS POR FUNÇÃO ===");
        for (Map.Entry<String, List<Funcionario>> entry : agrupado.entrySet()) {
            System.out.println("\n" + entry.getKey() + ":");
            for (Funcionario f : entry.getValue()) {
                System.out.println("  - " + f.getNome());
            }
        }

        // 3.8 – Aniversariantes nos meses 10 e 12
        System.out.println("\n=== ANIVERSARIANTES (OUT/DEZ) ===");
        funcionarios.stream()
                .filter(f -> {
                    int mes = f.getDataNascimento().getMonthValue();
                    return mes == 10 || mes == 12;
                })
                .forEach(f -> System.out.println(f.getNome()));

        // 3.9 – Funcionário mais velho
        Funcionario maisVelho = Collections.min(funcionarios,
                Comparator.comparing(Funcionario::getDataNascimento));
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println("\n=== FUNCIONÁRIO MAIS VELHO ===");
        System.out.println(maisVelho.getNome() + " | " + idade + " anos");

        // 3.10 – Ordem alfabética
        System.out.println("\n=== ORDEM ALFABÉTICA ===");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(f -> System.out.println(f.getNome()));

        // 3.11 – Total dos salários
        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\n=== TOTAL DE SALÁRIOS ===");
        System.out.println(nf.format(total));

        // 3.12 – Salários mínimos por funcionário
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n=== SALÁRIOS MÍNIMOS ===");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + ": " + nf.format(qtd) + " salários mínimos");
        }
    }
}