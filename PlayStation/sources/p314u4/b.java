package p314u4;

import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CSSParser.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f46926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f46927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46928c;

    /* JADX INFO: compiled from: CSSParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f46929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f46930b;

        static {
            int[] iArr = new int[j.values().length];
            f46930b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46930b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46930b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46930b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46930b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46930b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46930b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46930b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46930b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46930b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46930b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46930b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46930b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f46930b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f46930b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f46930b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f46930b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f46930b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f46930b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f46930b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f46930b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f46930b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f46930b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f46930b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f46929a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f46929a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f46929a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: u4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CSSParser.java */
    private static class C0543b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f46931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f46932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f46933c;

        C0543b(String str, c cVar, String str2) {
            this.f46931a = str;
            this.f46932b = cVar;
            this.f46933c = str2;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class d extends u4.k.i {

        /* JADX INFO: compiled from: CSSParser.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f46939a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f46940b;

            a(int i10, int i11) {
                this.f46939a = i10;
                this.f46940b = i11;
            }
        }

        d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        private int C(int i10) {
            if (i10 >= 48 && i10 <= 57) {
                return i10 - 48;
            }
            if (i10 >= 65 && i10 <= 70) {
                return i10 - 55;
            }
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
            return i10 - 87;
        }

        private a D() {
            p314u4.c cVarC;
            a aVar;
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            if (!f('(')) {
                return null;
            }
            A();
            int i11 = 1;
            if (g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i12 = (!f('+') && f('-')) ? -1 : 1;
                    p314u4.c cVarC2 = p314u4.c.c(this.f47467a, this.f47468b, this.f47469c, false);
                    if (cVarC2 != null) {
                        this.f47468b = cVarC2.a();
                    }
                    if (f('n') || f('N')) {
                        if (cVarC2 == null) {
                            cVarC2 = new p314u4.c(1L, this.f47468b);
                        }
                        A();
                        boolean zF = f('+');
                        if (!zF && (zF = f('-'))) {
                            i11 = -1;
                        }
                        if (zF) {
                            A();
                            cVarC = p314u4.c.c(this.f47467a, this.f47468b, this.f47469c, false);
                            if (cVarC == null) {
                                this.f47468b = i10;
                                return null;
                            }
                            this.f47468b = cVarC.a();
                        } else {
                            cVarC = null;
                        }
                        int i13 = i11;
                        i11 = i12;
                        i12 = i13;
                    } else {
                        cVarC = cVarC2;
                        cVarC2 = null;
                    }
                    aVar = new a(cVarC2 == null ? 0 : i11 * cVarC2.d(), cVarC != null ? i12 * cVarC.d() : 0);
                }
            }
            A();
            if (f(')')) {
                return aVar;
            }
            this.f47468b = i10;
            return null;
        }

        private String E() {
            if (h()) {
                return null;
            }
            String strQ = q();
            return strQ != null ? strQ : H();
        }

        private List<String> G() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            if (!f('(')) {
                return null;
            }
            A();
            ArrayList arrayList = null;
            do {
                String strH = H();
                if (strH == null) {
                    this.f47468b = i10;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strH);
                A();
            } while (z());
            if (f(')')) {
                return arrayList;
            }
            this.f47468b = i10;
            return null;
        }

        private List<s> K() {
            List<t> list;
            List<g> list2;
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            if (!f('(')) {
                return null;
            }
            A();
            List<s> listL = L();
            if (listL == null) {
                this.f47468b = i10;
                return null;
            }
            if (!f(')')) {
                this.f47468b = i10;
                return null;
            }
            Iterator<s> it = listL.iterator();
            while (it.hasNext() && (list = it.next().f46998a) != null) {
                Iterator<t> it2 = list.iterator();
                while (it2.hasNext() && (list2 = it2.next().f47003d) != null) {
                    Iterator<g> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (it3.next() instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return listL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<s> L() {
            a aVar = null;
            if (h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!h() && M(sVar)) {
                if (z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        private void O(s sVar, t tVar) throws p314u4.a {
            g gVar;
            g gVar2;
            String strH = H();
            if (strH == null) {
                throw new p314u4.a("Invalid pseudo class");
            }
            j jVarB = j.b(strH);
            a aVar = null;
            switch (a.f46930b[jVarB.ordinal()]) {
                case 1:
                    g hVar = new h(0, 1, true, false, null);
                    sVar.b();
                    gVar2 = hVar;
                    tVar.b(gVar2);
                    return;
                case 2:
                    g hVar2 = new h(0, 1, false, false, null);
                    sVar.b();
                    gVar2 = hVar2;
                    tVar.b(gVar2);
                    return;
                case 3:
                    g mVar = new m(false, null);
                    sVar.b();
                    gVar2 = mVar;
                    tVar.b(gVar2);
                    return;
                case 4:
                    g hVar3 = new h(0, 1, true, true, tVar.f47001b);
                    sVar.b();
                    gVar2 = hVar3;
                    tVar.b(gVar2);
                    return;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    g hVar4 = new h(0, 1, false, true, tVar.f47001b);
                    sVar.b();
                    gVar2 = hVar4;
                    tVar.b(gVar2);
                    return;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    g mVar2 = new m(true, tVar.f47001b);
                    sVar.b();
                    gVar2 = mVar2;
                    tVar.b(gVar2);
                    return;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    g nVar = new n(aVar);
                    sVar.b();
                    gVar2 = nVar;
                    tVar.b(gVar2);
                    return;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    g iVar = new i(aVar);
                    sVar.b();
                    gVar2 = iVar;
                    tVar.b(gVar2);
                    return;
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    boolean z10 = jVarB == j.nth_child || jVarB == j.nth_of_type;
                    boolean z11 = jVarB == j.nth_of_type || jVarB == j.nth_last_of_type;
                    a aVarD = D();
                    if (aVarD == null) {
                        throw new p314u4.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    g hVar5 = new h(aVarD.f46939a, aVarD.f46940b, z10, z11, tVar.f47001b);
                    sVar.b();
                    gVar = hVar5;
                    gVar2 = gVar;
                    tVar.b(gVar2);
                    return;
                case 13:
                    List<s> listK = K();
                    if (listK == null) {
                        throw new p314u4.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    k kVar = new k(listK);
                    sVar.f46999b = kVar.b();
                    gVar = kVar;
                    gVar2 = gVar;
                    tVar.b(gVar2);
                    return;
                case 14:
                    g oVar = new o(aVar);
                    sVar.b();
                    gVar2 = oVar;
                    tVar.b(gVar2);
                    return;
                case 15:
                    G();
                    g lVar = new l(strH);
                    sVar.b();
                    gVar2 = lVar;
                    tVar.b(gVar2);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    g lVar2 = new l(strH);
                    sVar.b();
                    gVar2 = lVar2;
                    tVar.b(gVar2);
                    return;
                default:
                    throw new p314u4.a("Unsupported pseudo class: " + strH);
            }
        }

        private int P() {
            int i10;
            if (h()) {
                return this.f47468b;
            }
            int i11 = this.f47468b;
            int iCharAt = this.f47467a.charAt(i11);
            if (iCharAt == 45) {
                iCharAt = a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i10 = i11;
            } else {
                int iA = a();
                while (true) {
                    if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                        break;
                    }
                    iA = a();
                }
                i10 = this.f47468b;
            }
            this.f47468b = i11;
            return i10;
        }

        String F() {
            int iC;
            if (h()) {
                return null;
            }
            char cCharAt = this.f47467a.charAt(this.f47468b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f47468b++;
            int iIntValue = l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = l().intValue();
                        } else {
                            int iC2 = C(iIntValue);
                            if (iC2 != -1) {
                                for (int i10 = 1; i10 <= 5 && (iC = C((iIntValue = l().intValue()))) != -1; i10++) {
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = l().intValue();
            }
            return sb2.toString();
        }

        String H() {
            int iP = P();
            int i10 = this.f47468b;
            if (iP == i10) {
                return null;
            }
            String strSubstring = this.f47467a.substring(i10, iP);
            this.f47468b = iP;
            return strSubstring;
        }

        String I() {
            char cCharAt;
            int iC;
            StringBuilder sb2 = new StringBuilder();
            while (!h() && (cCharAt = this.f47467a.charAt(this.f47468b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f47468b++;
                if (cCharAt == '\\') {
                    if (!h()) {
                        String str = this.f47467a;
                        int i10 = this.f47468b;
                        this.f47468b = i10 + 1;
                        cCharAt = str.charAt(i10);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iC2 = C(cCharAt);
                            if (iC2 != -1) {
                                for (int i11 = 1; i11 <= 5 && !h() && (iC = C(this.f47467a.charAt(this.f47468b))) != -1; i11++) {
                                    this.f47468b++;
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        String J() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            int iCharAt = this.f47467a.charAt(i10);
            int i11 = i10;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !j(iCharAt)) {
                if (!k(iCharAt)) {
                    i11 = this.f47468b + 1;
                }
                iCharAt = a();
            }
            if (this.f47468b > i10) {
                return this.f47467a.substring(i10, i11);
            }
            this.f47468b = i10;
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        boolean M(s sVar) throws p314u4.a {
            e eVar;
            t tVar;
            c cVar;
            String strE;
            if (h()) {
                return false;
            }
            int i10 = this.f47468b;
            if (sVar.f()) {
                eVar = null;
            } else if (f('>')) {
                eVar = e.CHILD;
                A();
            } else if (f('+')) {
                eVar = e.FOLLOWS;
                A();
            } else {
                eVar = null;
            }
            if (f('*')) {
                tVar = new t(eVar, null);
            } else {
                String strH = H();
                if (strH != null) {
                    t tVar2 = new t(eVar, strH);
                    sVar.c();
                    tVar = tVar2;
                } else {
                    tVar = null;
                }
            }
            while (!h()) {
                if (!f('.')) {
                    if (!f('#')) {
                        if (!f('[')) {
                            if (!f(':')) {
                                break;
                            }
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            O(sVar, tVar);
                        } else {
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            A();
                            String strH2 = H();
                            if (strH2 == null) {
                                throw new p314u4.a("Invalid attribute simpleSelectors");
                            }
                            A();
                            if (f('=')) {
                                cVar = c.EQUALS;
                            } else if (g("~=")) {
                                cVar = c.INCLUDES;
                            } else {
                                cVar = g("|=") ? c.DASHMATCH : null;
                            }
                            if (cVar != null) {
                                A();
                                strE = E();
                                if (strE == null) {
                                    throw new p314u4.a("Invalid attribute simpleSelectors");
                                }
                                A();
                            } else {
                                strE = null;
                            }
                            if (!f(']')) {
                                throw new p314u4.a("Invalid attribute simpleSelectors");
                            }
                            if (cVar == null) {
                                cVar = c.EXISTS;
                            }
                            tVar.a(strH2, cVar, strE);
                            sVar.b();
                        }
                    } else {
                        if (tVar == null) {
                            tVar = new t(eVar, null);
                        }
                        String strH3 = H();
                        if (strH3 == null) {
                            throw new p314u4.a("Invalid \"#id\" simpleSelectors");
                        }
                        tVar.a("id", c.EQUALS, strH3);
                        sVar.d();
                    }
                } else {
                    if (tVar == null) {
                        tVar = new t(eVar, null);
                    }
                    String strH4 = H();
                    if (strH4 == null) {
                        throw new p314u4.a("Invalid \".class\" simpleSelectors");
                    }
                    tVar.a("class", c.EQUALS, strH4);
                    sVar.b();
                }
            }
            if (tVar != null) {
                sVar.a(tVar);
                return true;
            }
            this.f47468b = i10;
            return false;
        }

        String N() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            if (!g("url(")) {
                return null;
            }
            A();
            String strF = F();
            if (strF == null) {
                strF = I();
            }
            if (strF == null) {
                this.f47468b = i10;
                return null;
            }
            A();
            if (h() || g(")")) {
                return strF;
            }
            this.f47468b = i10;
            return null;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* JADX INFO: compiled from: CSSParser.java */
    enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private interface g {
        boolean a(q qVar, u4.g.L l10);
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f46957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f46960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f46961e;

        h(int i10, int i11, boolean z10, boolean z11, String str) {
            this.f46957a = i10;
            this.f46958b = i11;
            this.f46959c = z10;
            this.f46960d = z11;
            this.f46961e = str;
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            int i10;
            int i11;
            String strO = (this.f46960d && this.f46961e == null) ? l10.o() : this.f46961e;
            u4.g.J j10 = l10.f47158b;
            if (j10 != null) {
                Iterator<u4.g.N> it = j10.a().iterator();
                i10 = 0;
                i11 = 0;
                while (it.hasNext()) {
                    u4.g.L l11 = (u4.g.L) it.next();
                    if (l11 == l10) {
                        i10 = i11;
                    }
                    if (strO == null || l11.o().equals(strO)) {
                        i11++;
                    }
                }
            } else {
                i10 = 0;
                i11 = 1;
            }
            int i12 = this.f46959c ? i10 + 1 : i11 - i10;
            int i13 = this.f46957a;
            if (i13 == 0) {
                return i12 == this.f46958b;
            }
            int i14 = this.f46958b;
            if ((i12 - i14) % i13 == 0) {
                return Integer.signum(i12 - i14) == 0 || Integer.signum(i12 - this.f46958b) == Integer.signum(this.f46957a);
            }
            return false;
        }

        public String toString() {
            String str = this.f46959c ? "" : "last-";
            return this.f46960d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f46957a), Integer.valueOf(this.f46958b), this.f46961e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f46957a), Integer.valueOf(this.f46958b));
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class i implements g {
        private i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            return !(l10 instanceof u4.g.J) || ((u4.g.J) l10).a().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private static final Map<String, j> f46980S = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    f46980S.put(jVar.name().replace('_', '-'), jVar);
                }
            }
        }

        public static j b(String str) {
            j jVar = f46980S.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class k implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<s> f46989a;

        k(List<s> list) {
            this.f46989a = list;
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            Iterator<s> it = this.f46989a.iterator();
            while (it.hasNext()) {
                if (b.l(qVar, it.next(), l10)) {
                    return false;
                }
            }
            return true;
        }

        int b() {
            Iterator<s> it = this.f46989a.iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i11 = it.next().f46999b;
                if (i11 > i10) {
                    i10 = i11;
                }
            }
            return i10;
        }

        public String toString() {
            return "not(" + this.f46989a + ")";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class l implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f46990a;

        l(String str) {
            this.f46990a = str;
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            return false;
        }

        public String toString() {
            return this.f46990a;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class m implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f46991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f46992b;

        public m(boolean z10, String str) {
            this.f46991a = z10;
            this.f46992b = str;
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            int i10;
            String strO = (this.f46991a && this.f46992b == null) ? l10.o() : this.f46992b;
            u4.g.J j10 = l10.f47158b;
            if (j10 != null) {
                Iterator<u4.g.N> it = j10.a().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    u4.g.L l11 = (u4.g.L) it.next();
                    if (strO == null || l11.o().equals(strO)) {
                        i10++;
                    }
                }
            } else {
                i10 = 1;
            }
            return i10 == 1;
        }

        public String toString() {
            return this.f46991a ? String.format("only-of-type <%s>", this.f46992b) : String.format("only-child", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class n implements g {
        private n() {
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            return l10.f47158b == null;
        }

        public String toString() {
            return "root";
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class o implements g {
        private o() {
        }

        @Override // u4.b.g
        public boolean a(q qVar, u4.g.L l10) {
            return qVar != null && l10 == qVar.f46996a;
        }

        public String toString() {
            return "target";
        }

        /* synthetic */ o(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s f46993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        u4.g.E f46994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        u f46995c;

        p(s sVar, u4.g.E e10, u uVar) {
            this.f46993a = sVar;
            this.f46994b = e10;
            this.f46995c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f46993a) + " {...} (src=" + this.f46995c + ")";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        u4.g.L f46996a;

        q() {
        }

        public String toString() {
            u4.g.L l10 = this.f46996a;
            return l10 != null ? String.format("<%s id=\"%s\">", l10.o(), this.f46996a.f47148c) : "";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<p> f46997a = null;

        r() {
        }

        void a(p pVar) {
            if (this.f46997a == null) {
                this.f46997a = new ArrayList();
            }
            for (int i10 = 0; i10 < this.f46997a.size(); i10++) {
                if (this.f46997a.get(i10).f46993a.f46999b > pVar.f46993a.f46999b) {
                    this.f46997a.add(i10, pVar);
                    return;
                }
            }
            this.f46997a.add(pVar);
        }

        void b(r rVar) {
            if (rVar.f46997a == null) {
                return;
            }
            if (this.f46997a == null) {
                this.f46997a = new ArrayList(rVar.f46997a.size());
            }
            Iterator<p> it = rVar.f46997a.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        List<p> c() {
            return this.f46997a;
        }

        boolean d() {
            List<p> list = this.f46997a;
            return list == null || list.isEmpty();
        }

        void e(u uVar) {
            List<p> list = this.f46997a;
            if (list == null) {
                return;
            }
            Iterator<p> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f46995c == uVar) {
                    it.remove();
                }
            }
        }

        int f() {
            List<p> list = this.f46997a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f46997a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<p> it = this.f46997a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f47000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f47001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<C0543b> f47002c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<g> f47003d = null;

        t(e eVar, String str) {
            this.f47000a = null;
            this.f47001b = null;
            this.f47000a = eVar == null ? e.DESCENDANT : eVar;
            this.f47001b = str;
        }

        void a(String str, c cVar, String str2) {
            if (this.f47002c == null) {
                this.f47002c = new ArrayList();
            }
            this.f47002c.add(new C0543b(str, cVar, str2));
        }

        void b(g gVar) {
            if (this.f47003d == null) {
                this.f47003d = new ArrayList();
            }
            this.f47003d.add(gVar);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            e eVar = this.f47000a;
            if (eVar == e.CHILD) {
                sb2.append("> ");
            } else if (eVar == e.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f47001b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<C0543b> list = this.f47002c;
            if (list != null) {
                for (C0543b c0543b : list) {
                    sb2.append('[');
                    sb2.append(c0543b.f46931a);
                    int i10 = a.f46929a[c0543b.f46932b.ordinal()];
                    if (i10 == 1) {
                        sb2.append('=');
                        sb2.append(c0543b.f46933c);
                    } else if (i10 == 2) {
                        sb2.append("~=");
                        sb2.append(c0543b.f46933c);
                    } else if (i10 == 3) {
                        sb2.append("|=");
                        sb2.append(c0543b.f46933c);
                    }
                    sb2.append(']');
                }
            }
            List<g> list2 = this.f47003d;
            if (list2 != null) {
                for (g gVar : list2) {
                    sb2.append(':');
                    sb2.append(gVar);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    enum u {
        Document,
        RenderOptions
    }

    b(u uVar) {
        this(f.screen, uVar);
    }

    private static int a(List<u4.g.J> list, int i10, u4.g.L l10) {
        int i11 = 0;
        if (i10 < 0) {
            return 0;
        }
        u4.g.J j10 = list.get(i10);
        u4.g.J j11 = l10.f47158b;
        if (j10 != j11) {
            return -1;
        }
        Iterator<u4.g.N> it = j11.a().iterator();
        while (it.hasNext()) {
            if (it.next() == l10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    static boolean b(String str, f fVar) {
        d dVar = new d(str);
        dVar.A();
        return c(h(dVar), fVar);
    }

    private static boolean c(List<f> list, f fVar) {
        for (f fVar2 : list) {
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    private void e(r rVar, d dVar) throws p314u4.a {
        String strH = dVar.H();
        dVar.A();
        if (strH == null) {
            throw new p314u4.a("Invalid '@' rule");
        }
        if (!this.f46928c && strH.equals("media")) {
            List<f> listH = h(dVar);
            if (!dVar.f('{')) {
                throw new p314u4.a("Invalid @media rule: missing rule set");
            }
            dVar.A();
            if (c(listH, this.f46926a)) {
                this.f46928c = true;
                rVar.b(j(dVar));
                this.f46928c = false;
            } else {
                j(dVar);
            }
            if (!dVar.h() && !dVar.f('}')) {
                throw new p314u4.a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f46928c || !strH.equals("import")) {
            p("Ignoring @%s rule", strH);
            o(dVar);
        } else {
            String strN = dVar.N();
            if (strN == null) {
                strN = dVar.F();
            }
            if (strN == null) {
                throw new p314u4.a("Invalid @import rule: expected string or url()");
            }
            dVar.A();
            h(dVar);
            if (!dVar.h() && !dVar.f(';')) {
                throw new p314u4.a("Invalid @media rule: expected '}' at end of rule set");
            }
            p314u4.g.k();
        }
        dVar.A();
    }

    public static List<String> f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.h()) {
            String strR = dVar.r();
            if (strR != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strR);
                dVar.A();
            }
        }
        return arrayList;
    }

    private u4.g.E g(d dVar) throws p314u4.a {
        u4.g.E e10 = new u4.g.E();
        do {
            String strH = dVar.H();
            dVar.A();
            if (!dVar.f(':')) {
                throw new p314u4.a("Expected ':'");
            }
            dVar.A();
            String strJ = dVar.J();
            if (strJ == null) {
                throw new p314u4.a("Expected property value");
            }
            dVar.A();
            if (dVar.f('!')) {
                dVar.A();
                if (!dVar.g("important")) {
                    throw new p314u4.a("Malformed rule set: found unexpected '!'");
                }
                dVar.A();
            }
            dVar.f(';');
            p314u4.k.S0(e10, strH, strJ);
            dVar.A();
            if (dVar.h()) {
                break;
            }
        } while (!dVar.f('}'));
        return e10;
    }

    private static List<f> h(d dVar) {
        String strW;
        ArrayList arrayList = new ArrayList();
        while (!dVar.h() && (strW = dVar.w()) != null) {
            try {
                arrayList.add(f.valueOf(strW));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.z()) {
                break;
            }
        }
        return arrayList;
    }

    private boolean i(r rVar, d dVar) throws p314u4.a {
        List listL = dVar.L();
        if (listL == null || listL.isEmpty()) {
            return false;
        }
        if (!dVar.f('{')) {
            throw new p314u4.a("Malformed rule block: expected '{'");
        }
        dVar.A();
        u4.g.E eG = g(dVar);
        dVar.A();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            rVar.a(new p((s) it.next(), eG, this.f46927b));
        }
        return true;
    }

    private r j(d dVar) {
        r rVar = new r();
        while (!dVar.h()) {
            try {
                if (!dVar.g("<!--") && !dVar.g("-->")) {
                    if (!dVar.f('@')) {
                        if (!i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        e(rVar, dVar);
                    }
                }
            } catch (p314u4.a e10) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e10.getMessage());
            }
        }
        return rVar;
    }

    private static boolean k(q qVar, s sVar, int i10, List<u4.g.J> list, int i11, u4.g.L l10) {
        t tVarE = sVar.e(i10);
        if (!n(qVar, tVarE, list, i11, l10)) {
            return false;
        }
        e eVar = tVarE.f47000a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 >= 0) {
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
                i11--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11);
        }
        int iA = a(list, i11, l10);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (u4.g.L) l10.f47158b.a().get(iA - 1));
    }

    static boolean l(q qVar, s sVar, u4.g.L l10) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l10.f47158b; obj != null; obj = ((u4.g.N) obj).f47158b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.g() == 1 ? n(qVar, sVar.e(0), arrayList, size, l10) : k(qVar, sVar, sVar.g() - 1, arrayList, size, l10);
    }

    private static boolean m(q qVar, s sVar, int i10, List<u4.g.J> list, int i11) {
        t tVarE = sVar.e(i10);
        u4.g.L l10 = (u4.g.L) list.get(i11);
        if (!n(qVar, tVarE, list, i11, l10)) {
            return false;
        }
        e eVar = tVarE.f47000a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 > 0) {
                i11--;
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11 - 1);
        }
        int iA = a(list, i11, l10);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (u4.g.L) l10.f47158b.a().get(iA - 1));
    }

    private static boolean n(q qVar, t tVar, List<u4.g.J> list, int i10, u4.g.L l10) {
        List<String> list2;
        String str = tVar.f47001b;
        if (str != null && !str.equals(l10.o().toLowerCase(Locale.US))) {
            return false;
        }
        List<C0543b> list3 = tVar.f47002c;
        if (list3 != null) {
            for (C0543b c0543b : list3) {
                String str2 = c0543b.f46931a;
                str2.hashCode();
                if (str2.equals("id")) {
                    if (!c0543b.f46933c.equals(l10.f47148c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l10.f47152g) == null || !list2.contains(c0543b.f46933c)) {
                    return false;
                }
            }
        }
        List<g> list4 = tVar.f47003d;
        if (list4 == null) {
            return true;
        }
        Iterator<g> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().a(qVar, l10)) {
                return false;
            }
        }
        return true;
    }

    private void o(d dVar) {
        int i10 = 0;
        while (!dVar.h()) {
            int iIntValue = dVar.l().intValue();
            if (iIntValue == 59 && i10 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i10++;
            } else if (iIntValue == 125 && i10 > 0 && (i10 = i10 - 1) == 0) {
                return;
            }
        }
    }

    private static void p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    r d(String str) {
        d dVar = new d(str);
        dVar.A();
        return j(dVar);
    }

    b(f fVar, u uVar) {
        this.f46928c = false;
        this.f46926a = fVar;
        this.f46927b = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CSSParser.java */
    static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<t> f46998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f46999b;

        private s() {
            this.f46998a = null;
            this.f46999b = 0;
        }

        void a(t tVar) {
            if (this.f46998a == null) {
                this.f46998a = new ArrayList();
            }
            this.f46998a.add(tVar);
        }

        void b() {
            this.f46999b += 1000;
        }

        void c() {
            this.f46999b++;
        }

        void d() {
            this.f46999b += 1000000;
        }

        t e(int i10) {
            return this.f46998a.get(i10);
        }

        boolean f() {
            List<t> list = this.f46998a;
            return list == null || list.isEmpty();
        }

        int g() {
            List<t> list = this.f46998a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<t> it = this.f46998a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.f46999b);
            sb2.append(']');
            return sb2.toString();
        }

        /* synthetic */ s(a aVar) {
            this();
        }
    }
}
