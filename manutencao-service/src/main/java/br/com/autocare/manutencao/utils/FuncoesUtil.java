package br.com.autocare.manutencao.utils;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class FuncoesUtil {


    public static LocalDateTime umaHoraDepois(){
        return LocalDateTime.now().plusHours(1);
    }
    public static int retornaProxAno(){
        return LocalDateTime.now(ZoneId.of("America/Sao_Paulo")).getYear()+1;
    }
    public static LocalDateTime meiaHoraDepois(){
        return LocalDateTime.now().plusMinutes(30);
    }
}
