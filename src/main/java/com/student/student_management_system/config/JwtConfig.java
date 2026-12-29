package com.student.student_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Configuration
public class JwtConfig {

    private static final Path KEY_DIRECTORY = Path.of("keys");
    private static final Path PRIVATE_KEY = KEY_DIRECTORY.resolve("private.pem");
    private static final Path PUBLIC_KEY = KEY_DIRECTORY.resolve("public.pem");

    @Bean
    public KeyPair keyPair() throws Exception {

        Files.createDirectories(KEY_DIRECTORY);

        KeyFactory factory = KeyFactory.getInstance("RSA");

        if (Files.exists(PRIVATE_KEY) && Files.exists(PUBLIC_KEY)) {

            String privatePem = Files.readString(PRIVATE_KEY)
                    .replaceAll("-----[^-]+-----", "")
                    .replaceAll("\\s", "");

            String publicPem = Files.readString(PUBLIC_KEY)
                    .replaceAll("-----[^-]+-----", "")
                    .replaceAll("\\s", "");

            var privateKey = factory.generatePrivate(
                    new PKCS8EncodedKeySpec(Base64.getDecoder().decode(privatePem))
            );

            var publicKey = factory.generatePublic(
                    new X509EncodedKeySpec(Base64.getDecoder().decode(publicPem))
            );

            return new KeyPair(publicKey, privateKey);
        }

        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);

        KeyPair pair = generator.generateKeyPair();

        String privatePem = "-----BEGIN PRIVATE KEY-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes())
                .encodeToString(pair.getPrivate().getEncoded())
                + "\n-----END PRIVATE KEY-----";

        String publicPem = "-----BEGIN PUBLIC KEY-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes())
                .encodeToString(pair.getPublic().getEncoded())
                + "\n-----END PUBLIC KEY-----";

        Files.writeString(PRIVATE_KEY, privatePem);
        Files.writeString(PUBLIC_KEY, publicPem);

        return pair;
    }

    @Bean
    public JwtEncoder jwtEncoder(KeyPair keyPair) {

        RSAKey rsaKey = new RSAKey.Builder(
                (java.security.interfaces.RSAPublicKey) keyPair.getPublic())
                .privateKey(
                        (java.security.interfaces.RSAPrivateKey) keyPair.getPrivate())
                .build();

        JWKSource<SecurityContext> jwkSource =
                new ImmutableJWKSet<>(new JWKSet(rsaKey));

        return new NimbusJwtEncoder(jwkSource);
    }

    @Bean
    public JwtDecoder jwtDecoder(KeyPair keyPair) {

        return NimbusJwtDecoder
                .withPublicKey(
                        (java.security.interfaces.RSAPublicKey) keyPair.getPublic())
                .build();
    }
}