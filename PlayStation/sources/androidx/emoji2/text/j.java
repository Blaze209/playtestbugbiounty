package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.emoji2.text.e.i f16604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f16605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.d f16606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f16607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f16608e;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static final class a {
        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class b implements c<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f16609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.emoji2.text.e.i f16610b;

        b(p pVar, androidx.emoji2.text.e.i iVar) {
            this.f16609a = pVar;
            this.f16610b = iVar;
        }

        @Override // androidx.emoji2.text.j.c
        public boolean a(CharSequence charSequence, int i10, int i11, o oVar) {
            if (oVar.k()) {
                return true;
            }
            if (this.f16609a == null) {
                this.f16609a = new p(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f16609a.setSpan(this.f16610b.a(oVar), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.j.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p getResult() {
            return this.f16609a;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private interface c<T> {
        boolean a(CharSequence charSequence, int i10, int i11, o oVar);

        T getResult();
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16612a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n.a f16613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n.a f16614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n.a f16615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16616e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16617f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f16618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f16619h;

        e(n.a aVar, boolean z10, int[] iArr) {
            this.f16613b = aVar;
            this.f16614c = aVar;
            this.f16618g = z10;
            this.f16619h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f16612a = 1;
            this.f16614c = this.f16613b;
            this.f16617f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f16614c.b().j() || d(this.f16616e)) {
                return true;
            }
            if (this.f16618g) {
                if (this.f16619h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f16619h, this.f16614c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i10) {
            n.a aVarA = this.f16614c.a(i10);
            int iG = 2;
            if (this.f16612a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f16612a = 2;
                    this.f16614c = aVarA;
                    this.f16617f = 1;
                }
            } else if (aVarA != null) {
                this.f16614c = aVarA;
                this.f16617f++;
            } else if (f(i10)) {
                iG = g();
            } else if (!d(i10)) {
                if (this.f16614c.b() != null) {
                    iG = 3;
                    if (this.f16617f != 1 || h()) {
                        this.f16615d = this.f16614c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f16616e = i10;
            return iG;
        }

        o b() {
            return this.f16614c.b();
        }

        o c() {
            return this.f16615d.b();
        }

        boolean e() {
            return this.f16612a == 2 && this.f16614c.b() != null && (this.f16617f > 1 || h());
        }
    }

    j(n nVar, androidx.emoji2.text.e.i iVar, androidx.emoji2.text.e.d dVar, boolean z10, int[] iArr, Set<int[]> set) {
        this.f16604a = iVar;
        this.f16605b = nVar;
        this.f16606c = dVar;
        this.f16607d = z10;
        this.f16608e = iArr;
        g(set);
    }

    private static boolean a(Editable editable, KeyEvent keyEvent, boolean z10) {
        M0.c[] cVarArr;
        if (f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!e(selectionStart, selectionEnd) && (cVarArr = (M0.c[]) editable.getSpans(selectionStart, selectionEnd, M0.c.class)) != null && cVarArr.length > 0) {
            for (M0.c cVar : cVarArr) {
                int spanStart = editable.getSpanStart(cVar);
                int spanEnd = editable.getSpanEnd(cVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean b(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            M0.c[] cVarArr = (M0.c[]) editable.getSpans(iMax, iMin, M0.c.class);
            if (cVarArr != null && cVarArr.length > 0) {
                for (M0.c cVar : cVarArr) {
                    int spanStart = editable.getSpanStart(cVar);
                    int spanEnd = editable.getSpanEnd(cVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean c(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zA;
        if (i10 != 67) {
            zA = i10 != 112 ? false : a(editable, keyEvent, true);
        } else {
            zA = a(editable, keyEvent, false);
        }
        if (!zA) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean d(CharSequence charSequence, int i10, int i11, o oVar) {
        if (oVar.d() == 0) {
            oVar.m(this.f16606c.a(charSequence, i10, i11, oVar.h()));
        }
        return oVar.d() == 2;
    }

    private static boolean e(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void g(Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    private <T> T i(CharSequence charSequence, int i10, int i11, int i12, boolean z10, c<T> cVar) {
        int iCharCount;
        e eVar = new e(this.f16605b.f(), this.f16607d, this.f16608e);
        int i13 = 0;
        boolean zA = true;
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        loop0: while (true) {
            iCharCount = i10;
            while (true) {
                if (i10 >= i11 || i13 >= i12 || !zA) {
                    break loop0;
                }
                int iA = eVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iA == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iA != 3) {
                }
            }
            if (z10 || !d(charSequence, iCharCount, i10, eVar.c())) {
                zA = cVar.a(charSequence, iCharCount, i10, eVar.c());
                i13++;
            }
        }
        if (eVar.e() && i13 < i12 && zA && (z10 || !d(charSequence, iCharCount, i10, eVar.b()))) {
            cVar.a(charSequence, iCharCount, i10, eVar.b());
        }
        return cVar.getResult();
    }

    CharSequence h(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
        p pVar;
        M0.c[] cVarArr;
        boolean z11 = charSequence instanceof M0.d;
        if (z11) {
            ((M0.d) charSequence).a();
        }
        if (!z11) {
            try {
                pVar = charSequence instanceof Spannable ? new p((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, M0.c.class) > i11) ? null : new p(charSequence);
            } finally {
                if (z11) {
                    ((M0.d) charSequence).d();
                }
            }
        }
        if (pVar != null && (cVarArr = (M0.c[]) pVar.getSpans(i10, i11, M0.c.class)) != null && cVarArr.length > 0) {
            for (M0.c cVar : cVarArr) {
                int spanStart = pVar.getSpanStart(cVar);
                int spanEnd = pVar.getSpanEnd(cVar);
                if (spanStart != i11) {
                    pVar.removeSpan(cVar);
                }
                i10 = Math.min(spanStart, i10);
                i11 = Math.max(spanEnd, i11);
            }
        }
        int i13 = i11;
        if (i10 != i13 && i10 < charSequence.length()) {
            if (i12 != Integer.MAX_VALUE && pVar != null) {
                i12 -= ((M0.c[]) pVar.getSpans(0, pVar.length(), M0.c.class)).length;
            }
            p pVar2 = (p) i(charSequence, i10, i13, i12, z10, new b(pVar, this.f16604a));
            return pVar2 != null ? pVar2.b() : charSequence;
        }
        return charSequence;
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class d implements c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16611a;

        d(String str) {
            this.f16611a = str;
        }

        @Override // androidx.emoji2.text.j.c
        public boolean a(CharSequence charSequence, int i10, int i11, o oVar) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f16611a)) {
                return true;
            }
            oVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.j.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }
}
