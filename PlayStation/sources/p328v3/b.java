package p328v3;

import android.view.View;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: LinkingQueue.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigableSet<Integer> f47792a = new TreeSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NavigableMap<Integer, View> f47793b = new TreeMap();

    private void b(int i10, View view) {
        this.f47793b.put(Integer.valueOf(i10), view);
        Map.Entry<Integer, View> entryHigherEntry = this.f47793b.higherEntry(Integer.valueOf(i10));
        Map.Entry<Integer, View> entryLowerEntry = this.f47793b.lowerEntry(Integer.valueOf(i10));
        if (entryLowerEntry != null) {
            c(entryLowerEntry.getValue(), view);
        }
        if (entryHigherEntry != null) {
            c(view, entryHigherEntry.getValue());
        }
    }

    private void c(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        view.setNextFocusForwardId(view2.getId());
        view.setAccessibilityTraversalBefore(view2.getId());
    }

    private void d(int i10) {
        Map.Entry<Integer, View> entryHigherEntry = this.f47793b.higherEntry(Integer.valueOf(i10));
        Map.Entry<Integer, View> entryLowerEntry = this.f47793b.lowerEntry(Integer.valueOf(i10));
        if (entryLowerEntry != null && entryHigherEntry != null) {
            c(entryLowerEntry.getValue(), entryHigherEntry.getValue());
        }
        boolean z10 = entryHigherEntry == null;
        this.f47793b.remove(Integer.valueOf(i10));
        if (z10) {
            g();
        }
    }

    private void g() {
        Map.Entry<Integer, View> entryLastEntry = this.f47793b.lastEntry();
        if (entryLastEntry != null) {
            entryLastEntry.getValue().setNextFocusForwardId(-1);
            entryLastEntry.getValue().setAccessibilityTraversalBefore(-1);
        }
    }

    public void a(View view, int i10) {
        if (this.f47793b.get(Integer.valueOf(i10)) == view) {
            return;
        }
        b(i10, view);
    }

    public void e(View view, int i10) {
        this.f47793b.put(Integer.valueOf(i10), view);
        for (Map.Entry<Integer, View> entry : this.f47793b.entrySet()) {
            if (entry != null) {
                View value = entry.getValue();
                Map.Entry<Integer, View> entryHigherEntry = this.f47793b.higherEntry(entry.getKey());
                if (entryHigherEntry != null) {
                    c(value, entryHigherEntry.getValue());
                }
            }
        }
        g();
    }

    public void f(int i10) {
        if (this.f47792a.contains(Integer.valueOf(i10))) {
            d(i10);
        }
    }
}
