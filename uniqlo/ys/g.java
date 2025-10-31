package ys;

import at.f;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.JobCancellationException;
import org.jetbrains.annotations.NotNull;
import ws.t1;

/* compiled from: ChannelCoroutine.kt */
/* loaded from: classes2.dex */
public class g<E> extends ws.a<Unit> implements f<E> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final f<E> f37800d;

    public g(@NotNull CoroutineContext coroutineContext, @NotNull b bVar) {
        super(coroutineContext, true);
        this.f37800d = bVar;
    }

    @Override // ys.s
    @NotNull
    public final Object c() {
        return this.f37800d.c();
    }

    @Override // ws.t1, ws.o1
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(v(), null, this);
        }
        t(cancellationException);
    }

    @Override // ys.s
    public final Object e(@NotNull at.f fVar) {
        Object e10 = this.f37800d.e(fVar);
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        return e10;
    }

    @Override // ys.t
    public final Object g(IndexedValue indexedValue, @NotNull f.a.C0065a.C0066a c0066a) {
        return this.f37800d.g(indexedValue, c0066a);
    }

    @Override // ys.t
    public final boolean h(Throwable th2) {
        return this.f37800d.h(th2);
    }

    @Override // ys.s
    @NotNull
    public final h<E> iterator() {
        return this.f37800d.iterator();
    }

    @Override // ys.t
    public final void j(@NotNull n nVar) {
        this.f37800d.j(nVar);
    }

    @Override // ys.t
    @NotNull
    public final Object l(E e10) {
        return this.f37800d.l(e10);
    }

    @Override // ys.t
    public final boolean m() {
        return this.f37800d.m();
    }

    @Override // ws.t1
    public final void t(@NotNull CancellationException cancellationException) {
        CancellationException U = t1.U(this, cancellationException);
        this.f37800d.cancel(U);
        s(U);
    }
}
