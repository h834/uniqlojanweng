package lh;

/* compiled from: UnsafeAllocator.java */
/* loaded from: classes2.dex */
public final class r extends s {
    @Override // lh.s
    public final <T> T b(Class<T> cls) {
        throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
    }
}
