package com.shopify.reactnative.flash_list;

import android.content.Context;
import com.facebook.react.views.view.g;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CellContainerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/shopify/reactnative/flash_list/e;", "Lcom/facebook/react/views/view/g;", "Lcom/shopify/reactnative/flash_list/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "value", "Lqc/E;", "setIndex", "(I)V", "getIndex", "()I", "q", "I", "index", "shopify_flash-list_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends g implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        l.g(context, "context");
        this.index = -1;
    }

    @Override // com.shopify.reactnative.flash_list.d
    public int getIndex() {
        return this.index;
    }

    public void setIndex(int value) {
        this.index = value;
    }
}
