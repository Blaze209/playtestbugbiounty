package se;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import ze.C3376h;

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lse/c;", "", "Lze/h;", "name", "value", "<init>", "(Lze/h;Lze/h;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lze/h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "()Lze/h;", "b", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lze/h;", "c", "I", "hpackSize", "d", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final /* data */ class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3376h f46393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3376h f46394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3376h f46395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C3376h f46396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C3376h f46397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C3376h f46398j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final C3376h name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final C3376h value;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int hpackSize;

    static {
        C3376h.Companion companion = C3376h.INSTANCE;
        f46393e = companion.d(":");
        f46394f = companion.d(":status");
        f46395g = companion.d(":method");
        f46396h = companion.d(":path");
        f46397i = companion.d(":scheme");
        f46398j = companion.d(":authority");
    }

    public c(C3376h name, C3376h value) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        this.name = name;
        this.value = value;
        this.hpackSize = name.I() + 32 + value.I();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C3376h getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C3376h getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return kotlin.jvm.internal.l.c(this.name, cVar.name) && kotlin.jvm.internal.l.c(this.value, cVar.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return this.name.O() + ": " + this.value.O();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String name, String value) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        C3376h.Companion companion = C3376h.INSTANCE;
        this(companion.d(name), companion.d(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(C3376h name, String value) {
        this(name, C3376h.INSTANCE.d(value));
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
    }
}
