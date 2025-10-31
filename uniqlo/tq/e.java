package tq;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ExceptionHelper.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final a f31913a = new a();

    public static <T> boolean a(AtomicReference<Throwable> atomicReference, Throwable th2) {
        boolean z10;
        Throwable compositeException;
        do {
            Throwable th3 = atomicReference.get();
            z10 = false;
            if (th3 == f31913a) {
                return false;
            }
            if (th3 == null) {
                compositeException = th2;
            } else {
                compositeException = new CompositeException(th3, th2);
            }
            while (true) {
                if (atomicReference.compareAndSet(th3, compositeException)) {
                    z10 = true;
                    break;
                }
                if (atomicReference.get() != th3) {
                    break;
                }
            }
        } while (!z10);
        return true;
    }

    public static <T> Throwable b(AtomicReference<Throwable> atomicReference) {
        Throwable th2 = atomicReference.get();
        a aVar = f31913a;
        if (th2 != aVar) {
            return atomicReference.getAndSet(aVar);
        }
        return th2;
    }

    public static RuntimeException c(Throwable th2) {
        if (!(th2 instanceof Error)) {
            if (th2 instanceof RuntimeException) {
                return (RuntimeException) th2;
            }
            return new RuntimeException(th2);
        }
        throw ((Error) th2);
    }

    /* compiled from: ExceptionHelper.java */
    /* loaded from: classes2.dex */
    public static final class a extends Throwable {
        public a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }
}
