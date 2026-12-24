package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: compiled from: SendException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f28739q;

    Y(String str) {
        super(str);
        this.f28739q = a(str);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "service_not_available":
                return 3;
            case "toomanymessages":
                return 4;
            case "invalid_parameters":
            case "missing_to":
                return 1;
            case "messagetoobig":
                return 2;
            default:
                return 0;
        }
    }
}
