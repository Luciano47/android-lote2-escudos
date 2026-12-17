import com.luciano.escudos.Escudos;
import java.util.List;
public class Testar100 {
    static int ok=0,total=0;
    static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
    public static void main(String[] a){
        // Fortaleza 10
        String selo=Escudos.seloFortaleza("ola","chave-fortaleza-2026");
        c(selo.length()==64);
        c(Escudos.fortalezaIntegra("ola","chave-fortaleza-2026",selo));
        c(!Escudos.fortalezaIntegra("ola!","chave-fortaleza-2026",selo));
        c(!Escudos.fortalezaIntegra("ola","outra-chave-2026!!",selo));
        c(!Escudos.fortalezaIntegra("ola","curta",Escudos.seloFortaleza("ola","curta")));
        c(!Escudos.fortalezaIntegra("ola",null,selo));
        c(Escudos.seloFortaleza("a","chave-fortaleza-2026").equals(Escudos.seloFortaleza("a","chave-fortaleza-2026")));
        c(!Escudos.seloFortaleza("a","chave-fortaleza-2026").equals(Escudos.seloFortaleza("b","chave-fortaleza-2026")));
        c(!Escudos.fortalezaIntegra("ola","chave-fortaleza-2026","00"));
        c(Escudos.sha256("abc").length()==64);
        // Cofre 10
        c(Escudos.cofreAbrir(true,0,true));
        c(Escudos.cofreAbrir(true,2,true));
        c(!Escudos.cofreAbrir(true,3,true));
        c(!Escudos.cofreAbrir(false,0,true));
        c(!Escudos.cofreAbrir(true,0,false));
        c(!Escudos.cofreAbrir(false,5,false));
        c(Escudos.cofreAbrir(true,1,true));
        c(!Escudos.cofreAbrir(true,10,true));
        c(!Escudos.cofreAbrir(false,1,true));
        c(Escudos.cofreAbrir(true,2,true)==true);
        // Backup 10
        c(Escudos.backupSeguro(true,"abc","abc"));
        c(Escudos.backupSeguro(true,"ABC","abc"));
        c(!Escudos.backupSeguro(false,"abc","abc"));
        c(!Escudos.backupSeguro(true,"abc","xyz"));
        c(!Escudos.backupSeguro(true,null,"abc"));
        c(!Escudos.backupSeguro(false,"abc","xyz"));
        c(Escudos.backupSeguro(true,"00ff","00FF"));
        c(!Escudos.backupSeguro(true,"","abc"));
        c(Escudos.backupSeguro(true,Escudos.sha256("x"),Escudos.sha256("x")));
        c(!Escudos.backupSeguro(true,Escudos.sha256("x"),Escudos.sha256("y")));
        // WiFi 10
        c(!Escudos.wifiRisco("CasaSegura",true,true));
        c(Escudos.wifiRisco("CasaSegura",false,true));
        c(Escudos.wifiRisco("CasaSegura",true,false));
        c(Escudos.wifiRisco("wifi gratis",true,true));
        c(Escudos.wifiRisco("free wifi aqui",true,true));
        c(!Escudos.wifiRisco("Empresa",true,true));
        c(Escudos.wifiRisco("rede aberto",true,true));
        c(Escudos.wifiRisco("",false,false));
        c(!Escudos.wifiRisco("Luciano5G",true,true));
        c(Escudos.wifiRisco("sem senha",true,true));
        // Hospital 10
        c(Escudos.hospitalPermitir("medico",false));
        c(Escudos.hospitalPermitir("enfermagem",false));
        c(Escudos.hospitalPermitir("recepcao",false));
        c(Escudos.hospitalPermitir("acompanhante",true));
        c(!Escudos.hospitalPermitir("acompanhante",false));
        c(!Escudos.hospitalPermitir("visitante",true));
        c(!Escudos.hospitalPermitir(null,true));
        c(Escudos.golpeTelefone("pix urgente agora"));
        c(Escudos.golpeTelefone("passe o codigo pra mim"));
        c(!Escudos.golpeTelefone("consulta amanha as 9h"));
        // Energia 10
        c(Escudos.energiaBloquear("desligar subestacao",443));
        c(Escudos.energiaBloquear("abrir disjuntor",443));
        c(Escudos.energiaBloquear("comando",502));
        c(Escudos.energiaBloquear("comando",23));
        c(Escudos.energiaBloquear("comando",20000));
        c(!Escudos.energiaBloquear("consultar medicao",443));
        c(!Escudos.energiaBloquear("relatorio",8443));
        c(Escudos.energiaBloquear("acesso sem autenticacao",443));
        c(!Escudos.energiaBloquear("",443));
        c(Escudos.energiaBloquear("DESLIGAR SUBESTACAO",443));
        // Vapor Barato 10
        c(Escudos.carroPermitir("freio",true,false));
        c(!Escudos.carroPermitir("freio",false,false));
        c(!Escudos.carroPermitir("freio",true,true));
        c(!Escudos.carroPermitir("motor",false,true));
        c(Escudos.carroPermitir("musica",false,true));
        c(Escudos.carroPermitir("espelhar",false,true));
        c(Escudos.carroPermitir("mapa",false,true));
        c(!Escudos.carroPermitir("airbag",false,true));
        c(Escudos.carroPermitir("direcao",true,false));
        c(!Escudos.carroPermitir("desconhecido",true,false));
        // Morfeu 10
        c(Escudos.morfeuBloquear(true,"site de aposta",true,false));
        c(Escudos.morfeuBloquear(true,"cassino online",true,false));
        c(!Escudos.morfeuBloquear(true,"escola",true,false));
        c(!Escudos.morfeuBloquear(false,"aposta",true,false));
        c(Escudos.morfeuBloquear(false,"chat",false,true));
        c(!Escudos.morfeuBloquear(false,"chat",true,true));
        c(!Escudos.morfeuBloquear(true,"desenho",true,false));
        c(Escudos.morfeuBloquear(true,"bet esportiva",false,false));
        c(!Escudos.morfeuBloquear(false,"trabalho",false,false));
        c(Escudos.morfeuBloquear(true,"aposta",false,true));
        // Mosca Linux 10
        c(Escudos.linuxSuspeito("minerador-x",443,0));
        c(Escudos.linuxSuspeito("backdoor",443,0));
        c(Escudos.linuxSuspeito("normal",4444,0));
        c(Escudos.linuxSuspeito("normal",23,0));
        c(Escudos.linuxSuspeito("normal",443,5));
        c(Escudos.linuxSuspeito("normal",443,9));
        c(!Escudos.linuxSuspeito("firefox",443,0));
        c(!Escudos.linuxSuspeito("sshd",22,2));
        c(Escudos.linuxSuspeito("processo oculto",443,0));
        c(!Escudos.linuxSuspeito("",8443,0));
        // Pais Digital + Mosca 10
        c(Escudos.fronteiraBarrar("abc",List.of("abc","xyz")));
        c(Escudos.fronteiraBarrar("ABC",List.of("abc")));
        c(!Escudos.fronteiraBarrar("bom",List.of("abc","xyz")));
        c(Escudos.fronteiraBarrar("",List.of("abc")));
        c(Escudos.fronteiraBarrar(null,List.of("abc")));
        c(!Escudos.fronteiraBarrar("cidadao",List.of()));
        Escudos.Mosca m=new Escudos.Mosca("programa-original");
        c(m.integro("programa-original"));
        c(!m.ovoArmadilha("programa-original"));
        c(m.ovoArmadilha("parasita"));
        c(m.anomalias()==1 && Escudos.programas().length==11);
        System.out.println(ok+"/"+total);
        if(ok!=100||total!=100) System.exit(1);
    }
}
