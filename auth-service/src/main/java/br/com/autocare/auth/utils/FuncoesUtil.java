package br.com.autocare.auth.utils;

import java.time.LocalDateTime;
import java.util.Random;

public class FuncoesUtil {


    public static LocalDateTime umaHoraDepois(){
        return LocalDateTime.now().plusHours(1);
    }

    public static LocalDateTime meiaHoraDepois(){
        return LocalDateTime.now().plusMinutes(30);
    }
}
