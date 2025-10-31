package u2;

import java.util.NoSuchElementException;

/* compiled from: MediaChunkIterator.java */
/* loaded from: classes.dex */
public interface n {

    /* renamed from: a, reason: collision with root package name */
    public static final a f32036a = new a();

    /* compiled from: MediaChunkIterator.java */
    /* loaded from: classes.dex */
    public class a implements n {
        @Override // u2.n
        public final long a() {
            throw new NoSuchElementException();
        }

        @Override // u2.n
        public final long b() {
            throw new NoSuchElementException();
        }

        @Override // u2.n
        public final boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
