package np;

import np.k2;

/* compiled from: AbstractReadableBuffer.java */
/* loaded from: classes2.dex */
public abstract class b implements j2 {
    public final void a(int i10) {
        if (c() >= i10) {
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // np.j2
    public boolean markSupported() {
        return this instanceof k2.b;
    }

    @Override // np.j2
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // np.j2
    public void b0() {
    }

    @Override // np.j2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
