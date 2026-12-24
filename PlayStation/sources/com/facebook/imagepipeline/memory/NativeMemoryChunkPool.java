package com.facebook.imagepipeline.memory;

import R5.E;
import R5.F;

/* JADX INFO: loaded from: classes2.dex */
@L4.d
public class NativeMemoryChunkPool extends f {
    @L4.d
    public NativeMemoryChunkPool(O4.d dVar, E e10, F f10) {
        super(dVar, e10, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.f, com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk h(int i10) {
        return new NativeMemoryChunk(i10);
    }
}
