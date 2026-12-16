package dev.raphaellima.qa.data;

import java.util.Locale;
import net.datafaker.Faker;

/** Gera massa de dados única a cada chamada: testes independentes e repetíveis. */
public final class Massa {
    private static final Faker FAKER = new Faker(new Locale("pt", "BR"));

    private Massa() {}

    public static Usuario admin() {
        return usuario(true);
    }

    public static Usuario cliente() {
        return usuario(false);
    }

    private static Usuario usuario(boolean admin) {
        String sufixo = System.nanoTime() + FAKER.regexify("[a-z0-9]{5}");
        return new Usuario(
                FAKER.name().fullName(),
                "qa.selenium." + sufixo + "@portfolio.dev",
                FAKER.regexify("[A-Za-z0-9]{10}"),
                String.valueOf(admin));
    }

    public static Produto produto() {
        return new Produto(
                FAKER.commerce().productName() + " " + FAKER.regexify("[A-Z0-9]{8}"),
                FAKER.number().numberBetween(10, 5000),
                "Produto gerado pela automação",
                FAKER.number().numberBetween(1, 100));
    }
}
