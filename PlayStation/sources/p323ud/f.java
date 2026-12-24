package p323ud;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: Name.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Comparable<f> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f47556q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f47557u;

    private f(String str, boolean z10) {
        if (str == null) {
            b(0);
        }
        this.f47556q = str;
        this.f47557u = z10;
    }

    private static /* synthetic */ void b(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[2] = "identifier";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "isValidIdentifier";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "identifierIfValid";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static f h(String str) {
        if (str == null) {
            b(9);
        }
        return str.startsWith("<") ? m(str) : j(str);
    }

    public static f j(String str) {
        if (str == null) {
            b(5);
        }
        return new f(str, false);
    }

    public static boolean l(String str) {
        if (str == null) {
            b(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    public static f m(String str) {
        if (str == null) {
            b(8);
        }
        if (str.startsWith("<")) {
            return new f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    public String d() {
        String str = this.f47556q;
        if (str == null) {
            b(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        return this.f47556q.compareTo(fVar.f47556q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f47557u == fVar.f47557u && this.f47556q.equals(fVar.f47556q);
    }

    public String f() {
        if (this.f47557u) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strD = d();
        if (strD == null) {
            b(2);
        }
        return strD;
    }

    public int hashCode() {
        return (this.f47556q.hashCode() * 31) + (this.f47557u ? 1 : 0);
    }

    public boolean k() {
        return this.f47557u;
    }

    public String toString() {
        return this.f47556q;
    }
}
