package com.url.shortener.service;

import org.springframework.stereotype.Component;

@Component
public class Base62Encoder {

    private static final char[] CHAR_MAP =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    private static final int BASE = CHAR_MAP.length;

    public String encode(long num) {
        if (num == 0) return String.valueOf(CHAR_MAP[0]);

        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(CHAR_MAP[(int) (num % BASE)]);
            num /= BASE;
        }
        return sb.reverse().toString();
    }
}

