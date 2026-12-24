package p220o0;

import java.util.ArrayList;
import p205n0.d;
import p205n0.i;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: classes.dex */
class b {
    static void a(f fVar, d dVar, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        if (i10 == 0) {
            i11 = fVar.f41423G0;
            cVarArr = fVar.f41426J0;
            i12 = 0;
        } else {
            i11 = fVar.f41424H0;
            cVarArr = fVar.f41425I0;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            c cVar = cVarArr[i13];
            cVar.a();
            b(fVar, dVar, i10, i12, cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[PHI: r8 r15
      0x002f: PHI (r8v43 boolean) = (r8v1 boolean), (r8v45 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r15v31 boolean) = (r15v1 boolean), (r15v33 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r8 r15
      0x0031: PHI (r8v3 boolean) = (r8v1 boolean), (r8v45 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r15v3 boolean) = (r15v1 boolean), (r15v33 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x015f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [n0.d] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [n0.i] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [o0.e] */
    static void b(f fVar, d dVar, int i10, int i11, c cVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        Object obj;
        int i12;
        d dVar2;
        i iVar;
        i iVar2;
        d dVar3;
        i iVar3;
        i iVar4;
        ?? r10;
        i iVar5;
        int size;
        d dVar4;
        int i13;
        e eVar = cVar.f41296a;
        e eVar2 = cVar.f41298c;
        e eVar3 = cVar.f41297b;
        e eVar4 = cVar.f41299d;
        e eVar5 = cVar.f41300e;
        float f10 = cVar.f41306k;
        boolean z13 = fVar.f41349M[i10] == e.b.WRAP_CONTENT;
        if (i10 == 0) {
            int i14 = eVar5.f41388m0;
            z10 = i14 == 0;
            z11 = i14 == 1;
            if (i14 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i15 = eVar5.f41390n0;
            z10 = i15 == 0;
            z11 = i15 == 1;
            if (i15 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        boolean z14 = z11;
        boolean z15 = false;
        boolean z16 = z10;
        ?? r11 = eVar;
        while (true) {
            obj = null;
            if (z15) {
                break;
            }
            d dVar5 = r11.f41346J[i11];
            int i16 = z12 ? 1 : 4;
            int iC = dVar5.c();
            e.b bVar = r11.f41349M[i10];
            float f11 = f10;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z17 = bVar == bVar2 && r11.f41389n[i10] == 0;
            d dVar6 = dVar5.f41321d;
            if (dVar6 != null && r11 != eVar) {
                iC += dVar6.c();
            }
            int i17 = iC;
            if (z12 && r11 != eVar && r11 != eVar3) {
                i16 = 5;
            }
            d dVar7 = dVar5.f41321d;
            if (dVar7 != null) {
                if (r11 == eVar3) {
                    dVar.h(dVar5.f41324g, dVar7.f41324g, i17, 6);
                } else {
                    dVar.h(dVar5.f41324g, dVar7.f41324g, i17, 8);
                }
                dVar.e(dVar5.f41324g, dVar5.f41321d.f41324g, i17, (!z17 || z12) ? i16 : 5);
            } else {
                eVar5 = eVar5;
                eVar = eVar;
            }
            if (z13) {
                if (r11.O() == 8 || r11.f41349M[i10] != bVar2) {
                    i13 = 0;
                } else {
                    d[] dVarArr = r11.f41346J;
                    i13 = 0;
                    dVar.h(dVarArr[i11 + 1].f41324g, dVarArr[i11].f41324g, 0, 5);
                }
                dVar.h(r11.f41346J[i11].f41324g, fVar.f41346J[i11].f41324g, i13, 8);
            }
            d dVar8 = r11.f41346J[i11 + 1].f41321d;
            if (dVar8 != null) {
                e eVar6 = dVar8.f41319b;
                d dVar9 = eVar6.f41346J[i11].f41321d;
                if (dVar9 != null && dVar9.f41319b == r11) {
                    obj = eVar6;
                }
            }
            if (obj != null) {
                r11 = obj;
                z15 = z15;
            } else {
                z15 = true;
            }
            z16 = z16;
            f10 = f11;
            eVar5 = eVar5;
            eVar = eVar;
            r11 = r11;
        }
        e eVar7 = eVar5;
        float f12 = f10;
        e eVar8 = eVar;
        boolean z18 = z16;
        if (eVar4 != null) {
            int i18 = i11 + 1;
            if (eVar2.f41346J[i18].f41321d != null) {
                d dVar10 = eVar4.f41346J[i18];
                if (eVar4.f41349M[i10] == e.b.MATCH_CONSTRAINT && eVar4.f41389n[i10] == 0 && !z12) {
                    d dVar11 = dVar10.f41321d;
                    if (dVar11.f41319b == fVar) {
                        dVar.e(dVar10.f41324g, dVar11.f41324g, -dVar10.c(), 5);
                    } else if (z12) {
                        dVar4 = dVar10.f41321d;
                        if (dVar4.f41319b == fVar) {
                            dVar.e(dVar10.f41324g, dVar4.f41324g, -dVar10.c(), 4);
                        }
                    }
                } else if (z12) {
                    dVar4 = dVar10.f41321d;
                    if (dVar4.f41319b == fVar) {
                        dVar.e(dVar10.f41324g, dVar4.f41324g, -dVar10.c(), 4);
                    }
                }
                dVar.j(dVar10.f41324g, eVar2.f41346J[i18].f41321d.f41324g, -dVar10.c(), 6);
            }
        }
        if (z13) {
            int i19 = i11 + 1;
            i iVar6 = fVar.f41346J[i19].f41324g;
            d dVar12 = eVar2.f41346J[i19];
            dVar.h(iVar6, dVar12.f41324g, dVar12.c(), 8);
        }
        ArrayList<e> arrayList = cVar.f41303h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f13 = (!cVar.f41313r || cVar.f41315t) ? f12 : cVar.f41305j;
            float f14 = 0.0f;
            float f15 = 0.0f;
            e eVar9 = null;
            int i20 = 0;
            while (i20 < size) {
                e eVar10 = arrayList.get(i20);
                float f16 = eVar10.f41396q0[i10];
                if (f16 < f14) {
                    if (cVar.f41315t) {
                        d[] dVarArr2 = eVar10.f41346J;
                        dVar.e(dVarArr2[i11 + 1].f41324g, dVarArr2[i11].f41324g, 0, 4);
                    } else {
                        f16 = 1.0f;
                    }
                    arrayList = arrayList;
                    i20++;
                    arrayList = arrayList;
                    f14 = 0.0f;
                }
                if (f16 == f14) {
                    d[] dVarArr3 = eVar10.f41346J;
                    dVar.e(dVarArr3[i11 + 1].f41324g, dVarArr3[i11].f41324g, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (eVar9 != null) {
                        d[] dVarArr4 = eVar9.f41346J;
                        i iVar7 = dVarArr4[i11].f41324g;
                        int i21 = i11 + 1;
                        i iVar8 = dVarArr4[i21].f41324g;
                        d[] dVarArr5 = eVar10.f41346J;
                        i iVar9 = dVarArr5[i11].f41324g;
                        i iVar10 = dVarArr5[i21].f41324g;
                        p205n0.b bVarR = dVar.r();
                        bVarR.l(f15, f13, f16, iVar7, iVar8, iVar9, iVar10);
                        dVar.d(bVarR);
                    }
                    eVar9 = eVar10;
                    f15 = f16;
                }
                i20++;
                arrayList = arrayList;
                f14 = 0.0f;
            }
        }
        if (eVar3 != null && (eVar3 == eVar4 || z12)) {
            d dVar13 = eVar8.f41346J[i11];
            int i22 = i11 + 1;
            d dVar14 = eVar2.f41346J[i22];
            d dVar15 = dVar13.f41321d;
            i iVar11 = dVar15 != null ? dVar15.f41324g : null;
            d dVar16 = dVar14.f41321d;
            i iVar12 = dVar16 != null ? dVar16.f41324g : null;
            d dVar17 = eVar3.f41346J[i11];
            d dVar18 = eVar4.f41346J[i22];
            if (iVar11 != null && iVar12 != null) {
                dVar.c(dVar17.f41324g, iVar11, dVar17.c(), i10 == 0 ? eVar7.f41366b0 : eVar7.f41368c0, iVar12, dVar18.f41324g, dVar18.c(), 7);
            }
        } else if (!z18 || eVar3 == null) {
            int i23 = 8;
            if (z14 && eVar3 != null) {
                int i24 = cVar.f41305j;
                boolean z19 = i24 > 0 && cVar.f41304i == i24;
                e eVar11 = eVar3;
                e eVar12 = eVar11;
                while (eVar11 != null) {
                    e eVar13 = eVar11.f41400s0[i10];
                    while (eVar13 != null && eVar13.O() == i23) {
                        eVar13 = eVar13.f41400s0[i10];
                    }
                    if (eVar11 == eVar3 || eVar11 == eVar4 || eVar13 == null) {
                        eVar12 = eVar12;
                        i12 = i23;
                    } else {
                        e eVar14 = eVar13 == eVar4 ? null : eVar13;
                        d dVar19 = eVar11.f41346J[i11];
                        i iVar13 = dVar19.f41324g;
                        d dVar20 = dVar19.f41321d;
                        if (dVar20 != null) {
                            i iVar14 = dVar20.f41324g;
                        }
                        int i25 = i11 + 1;
                        i iVar15 = eVar12.f41346J[i25].f41324g;
                        int iC2 = dVar19.c();
                        int iC3 = eVar11.f41346J[i25].c();
                        if (eVar14 != null) {
                            dVar2 = eVar14.f41346J[i11];
                            iVar = dVar2.f41324g;
                            d dVar21 = dVar2.f41321d;
                            iVar2 = dVar21 != null ? dVar21.f41324g : null;
                        } else {
                            dVar2 = eVar4.f41346J[i11];
                            iVar = dVar2 != null ? dVar2.f41324g : null;
                            iVar2 = eVar11.f41346J[i25].f41324g;
                        }
                        if (dVar2 != null) {
                            iC3 += dVar2.c();
                        }
                        int i26 = iC3;
                        int iC4 = eVar12.f41346J[i25].c() + iC2;
                        int i27 = z19 ? 8 : 4;
                        if (iVar13 == null || iVar15 == null || iVar == null || iVar2 == null) {
                            i12 = 8;
                        } else {
                            i12 = 8;
                            dVar.c(iVar13, iVar15, iC4, 0.5f, iVar, iVar2, i26, i27);
                        }
                        eVar13 = eVar14;
                    }
                    if (eVar11.O() == i12) {
                        eVar11 = eVar12;
                    }
                    i23 = i12;
                    eVar12 = eVar11;
                    eVar11 = eVar13;
                }
                d dVar22 = eVar3.f41346J[i11];
                d dVar23 = eVar8.f41346J[i11].f41321d;
                int i28 = i11 + 1;
                d dVar24 = eVar4.f41346J[i28];
                d dVar25 = eVar2.f41346J[i28].f41321d;
                if (dVar23 != null) {
                    if (eVar3 != eVar4) {
                        dVar.e(dVar22.f41324g, dVar23.f41324g, dVar22.c(), 5);
                    } else if (dVar25 != null) {
                        dVar.c(dVar22.f41324g, dVar23.f41324g, dVar22.c(), 0.5f, dVar24.f41324g, dVar25.f41324g, dVar24.c(), 5);
                    }
                }
                if (dVar25 != null && eVar3 != eVar4) {
                    dVar.e(dVar24.f41324g, dVar25.f41324g, -dVar24.c(), 5);
                }
            }
        } else {
            int i29 = cVar.f41305j;
            boolean z20 = i29 > 0 && cVar.f41304i == i29;
            e eVar15 = eVar3;
            e eVar16 = eVar15;
            while (eVar15 != null) {
                e eVar17 = eVar15.f41400s0[i10];
                while (eVar17 != null && eVar17.O() == 8) {
                    eVar17 = eVar17.f41400s0[i10];
                }
                if (eVar17 != null || eVar15 == eVar4) {
                    d dVar26 = eVar15.f41346J[i11];
                    i iVar16 = dVar26.f41324g;
                    d dVar27 = dVar26.f41321d;
                    i iVar17 = dVar27 != null ? dVar27.f41324g : null;
                    if (eVar16 != eVar15) {
                        iVar17 = eVar16.f41346J[i11 + 1].f41324g;
                    } else if (eVar15 == eVar3 && eVar16 == eVar15) {
                        d dVar28 = eVar8.f41346J[i11].f41321d;
                        iVar17 = dVar28 != null ? dVar28.f41324g : null;
                    }
                    int iC5 = dVar26.c();
                    int i30 = i11 + 1;
                    int iC6 = eVar15.f41346J[i30].c();
                    if (eVar17 != null) {
                        dVar3 = eVar17.f41346J[i11];
                        i iVar18 = dVar3.f41324g;
                        iVar4 = eVar15.f41346J[i30].f41324g;
                        iVar3 = iVar18;
                    } else {
                        dVar3 = eVar2.f41346J[i30].f41321d;
                        iVar3 = dVar3 != null ? dVar3.f41324g : null;
                        iVar4 = eVar15.f41346J[i30].f41324g;
                    }
                    if (dVar3 != null) {
                        iC6 += dVar3.c();
                    }
                    if (eVar16 != null) {
                        iC5 += eVar16.f41346J[i30].c();
                    }
                    if (iVar16 != null && iVar17 != null && iVar3 != null && iVar4 != null) {
                        if (eVar15 == eVar3) {
                            iC5 = eVar3.f41346J[i11].c();
                        }
                        dVar.c(iVar16, iVar17, iC5, 0.5f, iVar3, iVar4, eVar15 == eVar4 ? eVar4.f41346J[i30].c() : iC6, z20 ? 8 : 5);
                    }
                }
                if (eVar15.O() != 8) {
                    eVar16 = eVar15;
                }
                eVar15 = eVar17;
            }
        }
        if ((!z18 && !z14) || eVar3 == null || eVar3 == eVar4) {
            return;
        }
        d[] dVarArr6 = eVar3.f41346J;
        d dVar29 = dVarArr6[i11];
        int i31 = i11 + 1;
        d dVar30 = eVar4.f41346J[i31];
        d dVar31 = dVar29.f41321d;
        i iVar19 = dVar31 != null ? dVar31.f41324g : null;
        d dVar32 = dVar30.f41321d;
        if (dVar32 != null) {
            iVar5 = dVar32.f41324g;
        } else {
            r10 = 0;
        }
        if (eVar2 != eVar4) {
            d dVar33 = eVar2.f41346J[i31].f41321d;
            if (dVar33 != null) {
                r10 = iVar5;
                obj = dVar33.f41324g;
            }
            r10 = iVar5;
            r10 = obj;
        }
        if (eVar3 == eVar4) {
            dVar30 = dVarArr6[i31];
        }
        if (iVar19 == null || r10 == 0) {
            return;
        }
        dVar.c(dVar29.f41324g, iVar19, dVar29.c(), 0.5f, r10, dVar30.f41324g, eVar4.f41346J[i31].c(), 5);
    }
}
