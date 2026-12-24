package L2;

import android.net.Uri;
import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: WorkTypeConverters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"LL2/B;", "", "<init>", "()V", "LG2/s$a;", "state", "", "j", "(LG2/s$a;)I", "value", "f", "(I)LG2/s$a;", "LG2/a;", "backoffPolicy", "a", "(LG2/a;)I", "c", "(I)LG2/a;", "LG2/j;", "networkType", "g", "(LG2/j;)I", "d", "(I)LG2/j;", "LG2/m;", "policy", "h", "(LG2/m;)I", "e", "(I)LG2/m;", "", "LG2/b$b;", "triggers", "", "i", "(Ljava/util/Set;)[B", "bytes", "b", "([B)Ljava/util/Set;", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f5459a = new B();

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f5462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f5463d;

        static {
            int[] iArr = new int[G2.s.a.values().length];
            try {
                iArr[G2.s.a.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G2.s.a.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G2.s.a.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[G2.s.a.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[G2.s.a.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[G2.s.a.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5460a = iArr;
            int[] iArr2 = new int[G2.a.values().length];
            try {
                iArr2[G2.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[G2.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f5461b = iArr2;
            int[] iArr3 = new int[G2.j.values().length];
            try {
                iArr3[G2.j.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[G2.j.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[G2.j.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[G2.j.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[G2.j.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f5462c = iArr3;
            int[] iArr4 = new int[G2.m.values().length];
            try {
                iArr4[G2.m.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[G2.m.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f5463d = iArr4;
        }
    }

    private B() {
    }

    public static final int a(G2.a backoffPolicy) {
        kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
        int i10 = a.f5461b[backoffPolicy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new p262qc.l();
    }

    public static final Set<G2.b.C0043b> b(byte[] bytes) throws IOException {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    for (int i11 = 0; i11 < i10; i11++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z10 = objectInputStream.readBoolean();
                        kotlin.jvm.internal.l.f(uri, "uri");
                        linkedHashSet.add(new G2.b.C0043b(uri, z10));
                    }
                    E e10 = E.f45250a;
                    Cc.a.a(objectInputStream, null);
                    E e11 = E.f45250a;
                    Cc.a.a(byteArrayInputStream, null);
                    return linkedHashSet;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Cc.a.a(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Cc.a.a(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final G2.a c(int value) {
        if (value == 0) {
            return G2.a.EXPONENTIAL;
        }
        if (value == 1) {
            return G2.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to BackoffPolicy");
    }

    public static final G2.j d(int value) {
        if (value == 0) {
            return G2.j.NOT_REQUIRED;
        }
        if (value == 1) {
            return G2.j.CONNECTED;
        }
        if (value == 2) {
            return G2.j.UNMETERED;
        }
        if (value == 3) {
            return G2.j.NOT_ROAMING;
        }
        if (value == 4) {
            return G2.j.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && value == 5) {
            return G2.j.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to NetworkType");
    }

    public static final G2.m e(int value) {
        if (value == 0) {
            return G2.m.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (value == 1) {
            return G2.m.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to OutOfQuotaPolicy");
    }

    public static final G2.s.a f(int value) {
        if (value == 0) {
            return G2.s.a.ENQUEUED;
        }
        if (value == 1) {
            return G2.s.a.RUNNING;
        }
        if (value == 2) {
            return G2.s.a.SUCCEEDED;
        }
        if (value == 3) {
            return G2.s.a.FAILED;
        }
        if (value == 4) {
            return G2.s.a.BLOCKED;
        }
        if (value == 5) {
            return G2.s.a.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to State");
    }

    public static final int g(G2.j networkType) {
        kotlin.jvm.internal.l.g(networkType, "networkType");
        int i10 = a.f5462c[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 == 2) {
            return 1;
        }
        if (i10 != 3) {
            i11 = 4;
            if (i10 == 4) {
                return 3;
            }
            if (i10 != 5) {
                if (Build.VERSION.SDK_INT >= 30 && networkType == G2.j.TEMPORARILY_UNMETERED) {
                    return 5;
                }
                throw new IllegalArgumentException("Could not convert " + networkType + " to int");
            }
        }
        return i11;
    }

    public static final int h(G2.m policy) {
        kotlin.jvm.internal.l.g(policy, "policy");
        int i10 = a.f5463d[policy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new p262qc.l();
    }

    public static final byte[] i(Set<G2.b.C0043b> triggers) throws IOException {
        kotlin.jvm.internal.l.g(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (G2.b.C0043b c0043b : triggers) {
                    objectOutputStream.writeUTF(c0043b.getUri().toString());
                    objectOutputStream.writeBoolean(c0043b.getIsTriggeredForDescendants());
                }
                E e10 = E.f45250a;
                Cc.a.a(objectOutputStream, null);
                Cc.a.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.l.f(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Cc.a.a(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static final int j(G2.s.a state) {
        kotlin.jvm.internal.l.g(state, "state");
        switch (a.f5460a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 4;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 5;
            default:
                throw new p262qc.l();
        }
    }
}
