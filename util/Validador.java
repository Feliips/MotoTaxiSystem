package util;

import java.util.regex.Pattern;

public class Validador {

    private static final Pattern TELEFONE_PATTERN = Pattern.compile("\\d{10,11}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w\\.-]+@[\\w\\.-]+\\.[a-zA-Z]{2,}$");

    public static boolean validarTexto(String texto) {
        if (texto == null || texto.trim().length() < 2) {
            System.out.println("Erro: Texto inválido. Deve conter ao menos 2 caracteres.");
            return false;
        }
        return true;
    }

    public static boolean validarCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}") || cpf.chars().distinct().count() == 1) {
            System.out.println("Erro: CPF inválido. Deve conter 11 dígitos numéricos diferentes.");
            return false;
        }
    
        try {
            int soma1 = 0, soma2 = 0;
            for (int i = 0; i < 9; i++) {
                int digito = Character.getNumericValue(cpf.charAt(i));
                soma1 += digito * (10 - i);
                soma2 += digito * (11 - i);
            }
    
            int dv1 = (soma1 * 10) % 11;
            if (dv1 == 10) dv1 = 0;
    
            soma2 += dv1 * 2;
            int dv2 = (soma2 * 10) % 11;
            if (dv2 == 10) dv2 = 0;
    
            return dv1 == Character.getNumericValue(cpf.charAt(9)) &&
                   dv2 == Character.getNumericValue(cpf.charAt(10));
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public static boolean validarTelefone(String telefone) {
        if (telefone == null || !TELEFONE_PATTERN.matcher(telefone).matches() || telefone.chars().distinct().count() == 1) {
            System.out.println("Erro: Telefone inválido. Deve conter 10 ou 11 dígitos diferentes.");
            return false;
        }
        return true;
    }
    

    public static boolean validarEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            System.out.println("Erro: Email inválido. Deve estar no formato nome@dominio.com");
            return false;
        }
        return true;
    }
}
