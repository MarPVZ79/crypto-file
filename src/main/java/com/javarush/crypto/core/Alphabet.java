package com.javarush.crypto.core;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class Alphabet {

    private static final String ABSRU = "ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЮБЬТИМСЧЯ";
    private static final String ABSLAT = "QWERTYUIOPLKJHGFDSAZXCVBNM";
    private static final String ABSNUM = "1234567890";
    private static final String ABSCH  = ",./;:][{}*()! '";
    private static final char[] ALPHABET = (ABSRU.toUpperCase() + ABSRU.toLowerCase() + ABSLAT.toUpperCase() + ABSLAT.toLowerCase() + ABSNUM + ABSCH).toCharArray();
    public static final Map<Character, Integer> ALPHABET_MAP = new HashMap<>();
    public static final Map<Integer, Character> ALPHABET_IDX_MAP = new HashMap<>();
    public static final int ALPHABETCOUNT;

    static {
        HashSet<Character> alpha_tmp = new HashSet<>();
        for (int i = 0; i < ALPHABET.length; i++){
            alpha_tmp.add(Alphabet.ALPHABET[i]);
        }
        int j = 0;
        Iterator<Character> it = alpha_tmp.iterator();
        while (it.hasNext()){
            Character ch = it.next();
            ALPHABET_MAP.put(ch, j);
            ALPHABET_IDX_MAP.put(j, ch);
            j++;
        }
        ALPHABETCOUNT = ALPHABET_MAP.size();
    }
}
