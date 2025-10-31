package x;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import x.a;

/* compiled from: CallbackToFutureAdapter.java */
/* loaded from: classes.dex */
public final class d<T> implements ce.e<T> {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<b<T>> f35049a;

    /* renamed from: b, reason: collision with root package name */
    public final a f35050b = new a();

    /* compiled from: CallbackToFutureAdapter.java */
    /* loaded from: classes.dex */
    public class a extends x.a<T> {
        public a() {
        }

        @Override // x.a
        public final String m() {
            b<T> bVar = d.this.f35049a.get();
            if (bVar == null) {
                return "Completer object has been garbage collected, future will fail soon";
            }
            return "tag=[" + bVar.f35045a + "]";
        }
    }

    public d(b<T> bVar) {
        this.f35049a = new WeakReference<>(bVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        b<T> bVar = this.f35049a.get();
        boolean cancel = this.f35050b.cancel(z10);
        if (cancel && bVar != null) {
            bVar.f35045a = null;
            bVar.f35046b = null;
            bVar.f35047c.o(null);
        }
        return cancel;
    }

    @Override // ce.e
    public final void d(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f35050b.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final T get() {
        return this.f35050b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f35050b.f35025a instanceof a.b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f35050b.isDone();
    }

    public final String toString() {
        return this.f35050b.toString();
    }

    @Override // java.util.concurrent.Future
    public final T get(long j10, @NonNull TimeUnit timeUnit) {
        return this.f35050b.get(j10, timeUnit);
    }
}
