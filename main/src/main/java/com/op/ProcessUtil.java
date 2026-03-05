package com.op;

public class ProcessUtil {
    public static void atrasar(int tempo){
        int tempoAtraso = tempo * 1000;
        try {
            Thread.sleep(tempoAtraso);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
