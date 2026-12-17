package com.luciano.escudos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 2: mais 10 programas de seguranca rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    // ---------- Mosca Imune (cabeca, corpo, asas, ovos-armadilha) ----------
    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static boolean contem(String texto, String... sinais) {
        String t = texto == null ? "" : texto.toLowerCase(Locale.ROOT);
        for (String s : sinais) if (t.contains(s)) return true;
        return false;
    }

    // 1) Fortaleza: selo da mensagem com a chave; mexeu, o selo nao confere
    public static String seloFortaleza(String mensagem, String chave) {
        return sha256(chave + "|" + mensagem);
    }
    public static boolean fortalezaIntegra(String mensagem, String chave, String selo) {
        return chave != null && chave.length() >= 12 && seloFortaleza(mensagem, chave).equals(selo);
    }

    // 2) Cofre Fortaleza: senha mestra forte e trava apos tentativas
    public static boolean cofreAbrir(boolean senhaCerta, int tentativasErradas, boolean senhaForte) {
        return senhaCerta && senhaForte && tentativasErradas < 3;
    }

    // 3) Backup Criptografado: so guarda criptografado e com hash conferindo
    public static boolean backupSeguro(boolean criptografado, String hash, String hashGuardado) {
        return criptografado && hash != null && hash.equalsIgnoreCase(hashGuardado);
    }

    // 4) Monitor Wi-Fi: rede aberta ou nome isca = risco
    public static boolean wifiRisco(String nomeRede, boolean senhaForte, boolean criptografiaWpa) {
        if (!senhaForte || !criptografiaWpa) return true;
        return contem(nomeRede, "gratis", "free wifi", "aberto", "sem senha");
    }

    // 5) Escudo Hospital: so perfil autorizado; acompanhante com codigo; anti-golpe
    public static boolean hospitalPermitir(String perfil, boolean codigoAcompanhanteCerto) {
        String p = perfil == null ? "" : perfil.toLowerCase(Locale.ROOT);
        if (p.equals("medico") || p.equals("enfermagem") || p.equals("recepcao")) return true;
        return p.equals("acompanhante") && codigoAcompanhanteCerto;
    }
    public static boolean golpeTelefone(String mensagem) {
        return contem(mensagem, "pix urgente", "passe o codigo", "sua senha", "deposite agora");
    }

    // 6) Escudo Energia: comando perigoso e porta de controle exposta = bloquear
    public static boolean energiaBloquear(String comando, int porta) {
        if (porta == 23 || porta == 502 || porta == 20000) return true;
        return contem(comando, "desligar subestacao", "abrir disjuntor", "sem autenticacao");
    }

    // 7) Vapor Barato: carro so aceita comando critico de fonte assinada;
    //    celular plugado so midia/espelhamento
    public static boolean carroPermitir(String comando, boolean fonteAssinada, boolean veioDoCelular) {
        boolean critico = contem(comando, "freio", "direcao", "motor", "airbag", "partida");
        if (critico) return fonteAssinada && !veioDoCelular;
        return contem(comando, "musica", "espelhar", "mapa");
    }

    // 8) Morfeu: crianca fora de aposta; estranho sem responsavel = bloquear
    public static boolean morfeuBloquear(boolean crianca, String destino, boolean responsavelPresente, boolean estranho) {
        if (crianca && contem(destino, "aposta", "bet", "cassino")) return true;
        return estranho && !responsavelPresente;
    }

    // 9) Mosca Linux: processo, porta ou login suspeito no Linux
    public static boolean linuxSuspeito(String processo, int porta, int falhasLogin) {
        if (falhasLogin >= 5) return true;
        if (porta == 23 || porta == 4444 || porta == 31337) return true;
        return contem(processo, "minerador", "backdoor", "oculto");
    }

    // 10) Pais Digital Morfeu: fronteira barra ameaca conhecida pelo hash
    public static boolean fronteiraBarrar(String hashVisitante, Collection<String> hashesAmeaca) {
        if (hashVisitante == null || hashVisitante.isEmpty()) return true;
        for (String h : hashesAmeaca) if (h.equalsIgnoreCase(hashVisitante)) return true;
        return false;
    }

    public static String[] programas() {
        return new String[]{
            "1. Fortaleza","2. Cofre Fortaleza","3. Backup Criptografado",
            "4. Monitor Wi-Fi","5. Escudo Hospital","6. Escudo Energia",
            "7. Vapor Barato","8. Morfeu","9. Mosca Linux",
            "10. Pais Digital Morfeu","Mosca Imune sempre ativa"};
    }

    public static String demonstracao() {
        StringBuilder b = new StringBuilder();
        for (String p : programas()) b.append(p).append("\n");
        String selo = seloFortaleza("ola", "chave-fortaleza-2026");
        b.append("\nFortaleza integra? ").append(fortalezaIntegra("ola", "chave-fortaleza-2026", selo));
        b.append("\nWi-Fi risco? ").append(wifiRisco("wifi gratis", false, false));
        b.append("\nGolpe telefone? ").append(golpeTelefone("pix urgente, passe o codigo"));
        b.append("\nCarro freio do celular? ").append(carroPermitir("freio", false, true));
        b.append("\nMorfeu bloqueia aposta? ").append(morfeuBloquear(true, "site de aposta", true, false));
        return b.toString();
    }
}
