package p235p0;

import java.util.ArrayList;
import java.util.Iterator;
import p220o0.d;
import p220o0.e;
import p220o0.f;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<m> f42185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f42186l;

    public c(e eVar, int i10) {
        super(eVar);
        this.f42185k = new ArrayList<>();
        this.f42236f = i10;
        q();
    }

    private void q() {
        e eVar;
        e eVar2 = this.f42232b;
        e eVarH = eVar2.H(this.f42236f);
        while (true) {
            e eVar3 = eVarH;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarH = eVar2.H(this.f42236f);
            }
        }
        this.f42232b = eVar;
        this.f42185k.add(eVar.J(this.f42236f));
        e eVarF = eVar.F(this.f42236f);
        while (eVarF != null) {
            this.f42185k.add(eVarF.J(this.f42236f));
            eVarF = eVarF.F(this.f42236f);
        }
        for (m mVar : this.f42185k) {
            int i10 = this.f42236f;
            if (i10 == 0) {
                mVar.f42232b.f41367c = this;
            } else if (i10 == 1) {
                mVar.f42232b.f41369d = this;
            }
        }
        if (this.f42236f == 0 && ((f) this.f42232b.G()).a1() && this.f42185k.size() > 1) {
            ArrayList<m> arrayList = this.f42185k;
            this.f42232b = arrayList.get(arrayList.size() - 1).f42232b;
        }
        this.f42186l = this.f42236f == 0 ? this.f42232b.x() : this.f42232b.L();
    }

    private e r() {
        for (int i10 = 0; i10 < this.f42185k.size(); i10++) {
            m mVar = this.f42185k.get(i10);
            if (mVar.f42232b.O() != 8) {
                return mVar.f42232b;
            }
        }
        return null;
    }

    private e s() {
        for (int size = this.f42185k.size() - 1; size >= 0; size--) {
            m mVar = this.f42185k.get(size);
            if (mVar.f42232b.O() != 8) {
                return mVar.f42232b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01d5 A[PHI: r1 r22 r23 r24
      0x01d5: PHI (r1v61 int) = (r1v59 int), (r1v67 int) binds: [B:119:0x01d3, B:110:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r22v1 float) = (r22v0 float), (r22v3 float) binds: [B:119:0x01d3, B:110:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r23v4 boolean) = (r23v3 boolean), (r23v6 boolean) binds: [B:119:0x01d3, B:110:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r24v4 int) = (r24v3 int), (r24v6 int) binds: [B:119:0x01d3, B:110:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:302:0x00f6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0155  */
    @Override // p235p0.m, p235p0.d
    public void a(d dVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        boolean z10;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        float f11;
        int iMax;
        int i20;
        int i21;
        float f12;
        if (this.f42238h.f42205j && this.f42239i.f42205j) {
            e eVarG = this.f42232b.G();
            boolean zA1 = (eVarG == null || !(eVarG instanceof f)) ? false : ((f) eVarG).a1();
            int i22 = this.f42239i.f42202g - this.f42238h.f42202g;
            int size = this.f42185k.size();
            int i23 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i23 >= size) {
                    i23 = -1;
                    break;
                } else if (this.f42185k.get(i23).f42232b.O() != 8) {
                    break;
                } else {
                    i23++;
                }
            }
            int i24 = size - 1;
            for (int i25 = i24; i25 >= 0; i25--) {
                if (this.f42185k.get(i25).f42232b.O() != 8) {
                    i10 = i25;
                    break;
                }
            }
            int i26 = 0;
            while (true) {
                if (i26 >= 2) {
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    f10 = 0.0f;
                    break;
                }
                int i27 = 0;
                i13 = 0;
                i14 = 0;
                int i28 = 0;
                f10 = 0.0f;
                while (i27 < size) {
                    m mVar = this.f42185k.get(i27);
                    if (mVar.f42232b.O() != i11) {
                        i28++;
                        if (i27 > 0 && i27 >= i23) {
                            i13 += mVar.f42238h.f42201f;
                        }
                        g gVar = mVar.f42235e;
                        int i29 = gVar.f42202g;
                        boolean z12 = mVar.f42234d != e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i30 = this.f42236f;
                            if (i30 == 0 && !mVar.f42232b.f41371e.f42235e.f42205j) {
                                return;
                            }
                            if (i30 == 1 && !mVar.f42232b.f41373f.f42235e.f42205j) {
                                return;
                            } else {
                                i20 = i29;
                            }
                        } else {
                            i20 = i29;
                            if (mVar.f42231a == 1 && i26 == 0) {
                                i21 = gVar.f42217m;
                                i14++;
                            } else {
                                if (gVar.f42205j) {
                                    i21 = i20;
                                }
                                if (z12) {
                                    i13 += i21;
                                } else {
                                    i14++;
                                    f12 = mVar.f42232b.f41396q0[this.f42236f];
                                    if (f12 >= 0.0f) {
                                        f10 += f12;
                                    }
                                }
                                if (i27 >= i24 && i27 < i10) {
                                    i13 += -mVar.f42239i.f42201f;
                                }
                            }
                            z12 = true;
                            if (z12) {
                                i14++;
                                f12 = mVar.f42232b.f41396q0[this.f42236f];
                                if (f12 >= 0.0f) {
                                    f10 += f12;
                                }
                            } else {
                                i13 += i21;
                            }
                            if (i27 >= i24) {
                            }
                        }
                        i21 = i20;
                        if (z12) {
                            i14++;
                            f12 = mVar.f42232b.f41396q0[this.f42236f];
                            if (f12 >= 0.0f) {
                                f10 += f12;
                            }
                        } else {
                            i13 += i21;
                        }
                        if (i27 >= i24) {
                        }
                    }
                    i27++;
                    i11 = 8;
                }
                if (i13 < i22 || i14 == 0) {
                    i12 = i28;
                    break;
                } else {
                    i26++;
                    i11 = 8;
                }
            }
            int i31 = this.f42238h.f42202g;
            if (zA1) {
                i31 = this.f42239i.f42202g;
            }
            if (i13 > i22) {
                i31 = zA1 ? i31 + ((int) (((i13 - i22) / 2.0f) + 0.5f)) : i31 - ((int) (((i13 - i22) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f13 = i22 - i13;
                int i32 = (int) ((f13 / i14) + 0.5f);
                int i33 = 0;
                int i34 = 0;
                while (i33 < size) {
                    m mVar2 = this.f42185k.get(i33);
                    int i35 = i32;
                    int i36 = i13;
                    if (mVar2.f42232b.O() != 8 && mVar2.f42234d == e.b.MATCH_CONSTRAINT) {
                        g gVar2 = mVar2.f42235e;
                        if (gVar2.f42205j) {
                            z11 = zA1;
                            i19 = i12;
                            i31 = i31;
                            f11 = f13;
                        } else {
                            int i37 = f10 > 0.0f ? (int) (((mVar2.f42232b.f41396q0[this.f42236f] * f13) / f10) + 0.5f) : i35;
                            if (this.f42236f == 0) {
                                e eVar = mVar2.f42232b;
                                f11 = f13;
                                int i38 = eVar.f41393p;
                                z11 = zA1;
                                i19 = i12;
                                iMax = Math.max(eVar.f41391o, mVar2.f42231a == 1 ? Math.min(i37, gVar2.f42217m) : i37);
                                if (i38 > 0) {
                                    iMax = Math.min(i38, iMax);
                                }
                                if (iMax != i37) {
                                    i34++;
                                    i37 = iMax;
                                }
                            } else {
                                z11 = zA1;
                                i19 = i12;
                                f11 = f13;
                                e eVar2 = mVar2.f42232b;
                                int i39 = eVar2.f41399s;
                                iMax = Math.max(eVar2.f41397r, mVar2.f42231a == 1 ? Math.min(i37, gVar2.f42217m) : i37);
                                if (i39 > 0) {
                                    iMax = Math.min(i39, iMax);
                                }
                                if (iMax != i37) {
                                    i34++;
                                    i37 = iMax;
                                }
                            }
                            mVar2.f42235e.d(i37);
                        }
                    } else {
                        z11 = zA1;
                        i19 = i12;
                        i31 = i31;
                        f11 = f13;
                    }
                    i33++;
                    i32 = i35;
                    i13 = i36;
                    i31 = i31;
                    f13 = f11;
                    zA1 = z11;
                    i12 = i19;
                }
                z10 = zA1;
                i15 = i12;
                i16 = i31;
                int i40 = i13;
                if (i34 > 0) {
                    i14 -= i34;
                    i13 = 0;
                    for (int i41 = 0; i41 < size; i41++) {
                        m mVar3 = this.f42185k.get(i41);
                        if (mVar3.f42232b.O() != 8) {
                            if (i41 > 0 && i41 >= i23) {
                                i13 += mVar3.f42238h.f42201f;
                            }
                            i13 += mVar3.f42235e.f42202g;
                            if (i41 < i24 && i41 < i10) {
                                i13 += -mVar3.f42239i.f42201f;
                            }
                        }
                    }
                } else {
                    i13 = i40;
                }
                i18 = 2;
                if (this.f42186l == 2 && i34 == 0) {
                    i17 = 0;
                    this.f42186l = 0;
                } else {
                    i17 = 0;
                }
            } else {
                z10 = zA1;
                i15 = i12;
                i16 = i31;
                i17 = 0;
                i18 = 2;
            }
            if (i13 > i22) {
                this.f42186l = i18;
            }
            if (i15 > 0 && i14 == 0 && i23 == i10) {
                this.f42186l = i18;
            }
            int i42 = this.f42186l;
            if (i42 == 1) {
                int i43 = i15;
                int i44 = i43 > 1 ? (i22 - i13) / (i43 - 1) : i43 == 1 ? (i22 - i13) / 2 : i17;
                if (i14 > 0) {
                    i44 = i17;
                }
                int i45 = i16;
                for (int i46 = i17; i46 < size; i46++) {
                    m mVar4 = this.f42185k.get(z10 ? size - (i46 + 1) : i46);
                    if (mVar4.f42232b.O() == 8) {
                        mVar4.f42238h.d(i45);
                        mVar4.f42239i.d(i45);
                    } else {
                        if (i46 > 0) {
                            i45 = z10 ? i45 - i44 : i45 + i44;
                        }
                        if (i46 > 0 && i46 >= i23) {
                            i45 = z10 ? i45 - mVar4.f42238h.f42201f : i45 + mVar4.f42238h.f42201f;
                        }
                        if (z10) {
                            mVar4.f42239i.d(i45);
                        } else {
                            mVar4.f42238h.d(i45);
                        }
                        g gVar3 = mVar4.f42235e;
                        int i47 = gVar3.f42202g;
                        if (mVar4.f42234d == e.b.MATCH_CONSTRAINT && mVar4.f42231a == 1) {
                            i47 = gVar3.f42217m;
                        }
                        i45 = z10 ? i45 - i47 : i45 + i47;
                        if (z10) {
                            mVar4.f42238h.d(i45);
                        } else {
                            mVar4.f42239i.d(i45);
                        }
                        mVar4.f42237g = true;
                        if (i46 < i24 && i46 < i10) {
                            i45 = z10 ? i45 - (-mVar4.f42239i.f42201f) : i45 + (-mVar4.f42239i.f42201f);
                        }
                    }
                }
                return;
            }
            int i48 = i15;
            if (i42 == 0) {
                int i49 = (i22 - i13) / (i48 + 1);
                if (i14 > 0) {
                    i49 = i17;
                }
                int i50 = i16;
                for (int i51 = i17; i51 < size; i51++) {
                    m mVar5 = this.f42185k.get(z10 ? size - (i51 + 1) : i51);
                    if (mVar5.f42232b.O() == 8) {
                        mVar5.f42238h.d(i50);
                        mVar5.f42239i.d(i50);
                    } else {
                        int i52 = z10 ? i50 - i49 : i50 + i49;
                        if (i51 > 0 && i51 >= i23) {
                            i52 = z10 ? i52 - mVar5.f42238h.f42201f : i52 + mVar5.f42238h.f42201f;
                        }
                        if (z10) {
                            mVar5.f42239i.d(i52);
                        } else {
                            mVar5.f42238h.d(i52);
                        }
                        g gVar4 = mVar5.f42235e;
                        int iMin = gVar4.f42202g;
                        if (mVar5.f42234d == e.b.MATCH_CONSTRAINT && mVar5.f42231a == 1) {
                            iMin = Math.min(iMin, gVar4.f42217m);
                        }
                        i50 = z10 ? i52 - iMin : i52 + iMin;
                        if (z10) {
                            mVar5.f42238h.d(i50);
                        } else {
                            mVar5.f42239i.d(i50);
                        }
                        if (i51 < i24 && i51 < i10) {
                            i50 = z10 ? i50 - (-mVar5.f42239i.f42201f) : i50 + (-mVar5.f42239i.f42201f);
                        }
                    }
                }
                return;
            }
            if (i42 == 2) {
                float fW = this.f42236f == 0 ? this.f42232b.w() : this.f42232b.K();
                if (z10) {
                    fW = 1.0f - fW;
                }
                int i53 = (int) (((i22 - i13) * fW) + 0.5f);
                if (i53 < 0 || i14 > 0) {
                    i53 = i17;
                }
                int i54 = z10 ? i16 - i53 : i16 + i53;
                for (int i55 = i17; i55 < size; i55++) {
                    m mVar6 = this.f42185k.get(z10 ? size - (i55 + 1) : i55);
                    if (mVar6.f42232b.O() == 8) {
                        mVar6.f42238h.d(i54);
                        mVar6.f42239i.d(i54);
                    } else {
                        if (i55 > 0 && i55 >= i23) {
                            i54 = z10 ? i54 - mVar6.f42238h.f42201f : i54 + mVar6.f42238h.f42201f;
                        }
                        if (z10) {
                            mVar6.f42239i.d(i54);
                        } else {
                            mVar6.f42238h.d(i54);
                        }
                        g gVar5 = mVar6.f42235e;
                        int i56 = gVar5.f42202g;
                        if (mVar6.f42234d == e.b.MATCH_CONSTRAINT && mVar6.f42231a == 1) {
                            i56 = gVar5.f42217m;
                        }
                        i54 = z10 ? i54 - i56 : i54 + i56;
                        if (z10) {
                            mVar6.f42238h.d(i54);
                        } else {
                            mVar6.f42239i.d(i54);
                        }
                        if (i55 < i24 && i55 < i10) {
                            i54 = z10 ? i54 - (-mVar6.f42239i.f42201f) : i54 + (-mVar6.f42239i.f42201f);
                        }
                    }
                }
            }
        }
    }

    @Override // p235p0.m
    void d() {
        Iterator<m> it = this.f42185k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f42185k.size();
        if (size < 1) {
            return;
        }
        e eVar = this.f42185k.get(0).f42232b;
        e eVar2 = this.f42185k.get(size - 1).f42232b;
        if (this.f42236f == 0) {
            d dVar = eVar.f41338B;
            d dVar2 = eVar2.f41340D;
            f fVarI = i(dVar, 0);
            int iC = dVar.c();
            e eVarR = r();
            if (eVarR != null) {
                iC = eVarR.f41338B.c();
            }
            if (fVarI != null) {
                b(this.f42238h, fVarI, iC);
            }
            f fVarI2 = i(dVar2, 0);
            int iC2 = dVar2.c();
            e eVarS = s();
            if (eVarS != null) {
                iC2 = eVarS.f41340D.c();
            }
            if (fVarI2 != null) {
                b(this.f42239i, fVarI2, -iC2);
            }
        } else {
            d dVar3 = eVar.f41339C;
            d dVar4 = eVar2.f41341E;
            f fVarI3 = i(dVar3, 1);
            int iC3 = dVar3.c();
            e eVarR2 = r();
            if (eVarR2 != null) {
                iC3 = eVarR2.f41339C.c();
            }
            if (fVarI3 != null) {
                b(this.f42238h, fVarI3, iC3);
            }
            f fVarI4 = i(dVar4, 1);
            int iC4 = dVar4.c();
            e eVarS2 = s();
            if (eVarS2 != null) {
                iC4 = eVarS2.f41341E.c();
            }
            if (fVarI4 != null) {
                b(this.f42239i, fVarI4, -iC4);
            }
        }
        this.f42238h.f42196a = this;
        this.f42239i.f42196a = this;
    }

    @Override // p235p0.m
    public void e() {
        for (int i10 = 0; i10 < this.f42185k.size(); i10++) {
            this.f42185k.get(i10).e();
        }
    }

    @Override // p235p0.m
    void f() {
        this.f42233c = null;
        Iterator<m> it = this.f42185k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // p235p0.m
    public long j() {
        int size = this.f42185k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = this.f42185k.get(i10);
            j10 = j10 + ((long) mVar.f42238h.f42201f) + mVar.j() + ((long) mVar.f42239i.f42201f);
        }
        return j10;
    }

    @Override // p235p0.m
    boolean m() {
        int size = this.f42185k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f42185k.get(i10).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ChainRun ");
        sb2.append(this.f42236f == 0 ? "horizontal : " : "vertical : ");
        String string = sb2.toString();
        Iterator<m> it = this.f42185k.iterator();
        while (it.hasNext()) {
            String str = string + "<";
            string = (str + it.next()) + "> ";
        }
        return string;
    }
}
