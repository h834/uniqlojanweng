package wq;

import java.util.Objects;

/* compiled from: Flowable.java */
/* loaded from: classes2.dex */
public abstract class e<T> implements qt.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final int f34873a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    @Override // qt.a
    public final void a(qt.b<? super T> bVar) {
        if (bVar instanceof f) {
            b((f) bVar);
        } else {
            Objects.requireNonNull(bVar, "subscriber is null");
            b(new lr.a(bVar));
        }
    }

    public final void b(f<? super T> fVar) {
        Objects.requireNonNull(fVar, "subscriber is null");
        try {
            c(fVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void c(qt.b<? super T> bVar);
}
