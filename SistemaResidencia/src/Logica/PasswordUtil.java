package Logica;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {
      private static final String ALGORITMO ="PBKDF2WithHmacSHA256";

    private static final int ITERACIONES = 210000;
    private static final int LONGITUD_HASH = 256;
    private static final int LONGITUD_SAL = 16;

    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordUtil() {
    }

    //Generar el hash de una contrasena
    public static String generarHash(char[] password) {

        if (password == null || password.length == 0) {
            throw new IllegalArgumentException("La contrasena no puede estar vacia");
        }

        byte[] sal = new byte[LONGITUD_SAL];
        RANDOM.nextBytes(sal);

        byte[] hash = derivarHash(password, sal, ITERACIONES);

        return ALGORITMO + "$"
                + ITERACIONES + "$"
                + Base64.getEncoder().encodeToString(sal) + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    // Verificar una contrasena con el hash almacenado.
    public static boolean verificar(char[] password, String hashAlmacenado) {

        if (password == null || password.length == 0
                || hashAlmacenado == null) {
            return false;
        }

        String[] partes = hashAlmacenado.split("\\$", -1);

        if (partes.length != 4
                || !ALGORITMO.equals(partes[0])) {
            return false;
        }

        try {
            int iteraciones = Integer.parseInt(partes[1]);

            if (iteraciones < 10000 || iteraciones > 1000000) {
                return false;
            }

            byte[] sal = Base64.getDecoder().decode(partes[2]);
            byte[] hashOriginal = Base64.getDecoder().decode(partes[3]);

            byte[] hashIngresado =
                    derivarHash(password, sal, iteraciones);

            return MessageDigest.isEqual(
                    hashOriginal, hashIngresado);

        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    // Derivar el hash utilizando PBKDF2.
    private static byte[] derivarHash(char[] password, byte[] sal, int iteraciones) {

        PBEKeySpec especificacion = new PBEKeySpec(
                password, sal, iteraciones, LONGITUD_HASH);

        try {
            SecretKeyFactory fabrica =
                    SecretKeyFactory.getInstance(ALGORITMO);

            return fabrica.generateSecret(especificacion).getEncoded();

        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("No se pudo generar el hash de la contrasena.", ex);

        } finally {
            especificacion.clearPassword();
        }
    }
}
