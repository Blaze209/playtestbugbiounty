package com.playstation.party.core;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PartyCoreException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/playstation/party/core/d;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/playstation/party/core/c;", "error", "<init>", "(Lcom/playstation/party/core/c;)V", "", "message", "(Lcom/playstation/party/core/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "q", "Lcom/playstation/party/core/c;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final c error;

    public d(c error) {
        l.g(error, "error");
        this.error = error;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ", " + this.error;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c error, String str) {
        super(str);
        l.g(error, "error");
        this.error = error;
    }
}
