package p386z1;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MediaChunkIterator.java */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f50456a = new a();

    /* JADX INFO: compiled from: MediaChunkIterator.java */
    class a implements n {
        a() {
        }

        @Override // p386z1.n
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // p386z1.n
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // p386z1.n
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
