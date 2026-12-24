package com.bumptech.glide;

import com.bumptech.glide.m;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m<CHILD extends m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p254q4.e<? super TranscodeType> f23356q = p254q4.c.c();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final p254q4.e<? super TranscodeType> d() {
        return this.f23356q;
    }

    public final CHILD f(p254q4.e<? super TranscodeType> eVar) {
        this.f23356q = (p254q4.e) p284s4.j.d(eVar);
        return (CHILD) e();
    }

    private CHILD e() {
        return this;
    }
}
