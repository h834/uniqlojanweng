package ft;

import bt.w;
import bt.y;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ls.n;
import org.jetbrains.annotations.NotNull;
import ws.d0;
import ws.k0;
import ws.m;
import ws.q2;

/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public final class d extends j implements ft.a {

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    public final class a implements ws.l<Unit>, q2 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final m<Unit> f14483a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f14484b = null;

        public a(@NotNull m mVar) {
            this.f14483a = mVar;
        }

        @Override // ws.l
        public final y b(Object obj, Function1 function1) {
            d dVar = d.this;
            c cVar = new c(dVar, this);
            y D = this.f14483a.D((Unit) obj, cVar);
            if (D != null) {
                d.h.set(dVar, this.f14484b);
            }
            return D;
        }

        @Override // ws.l
        public final boolean cancel(Throwable th2) {
            return this.f14483a.cancel(th2);
        }

        @Override // ws.q2
        public final void e(@NotNull w<?> wVar, int i10) {
            this.f14483a.e(wVar, i10);
        }

        @Override // ws.l
        public final y f(@NotNull Throwable th2) {
            return this.f14483a.f(th2);
        }

        @Override // cs.a
        @NotNull
        public final CoroutineContext getContext() {
            return this.f14483a.f34954e;
        }

        @Override // ws.l
        public final void k(Unit unit, Function1 function1) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.h;
            Object obj = this.f14484b;
            d dVar = d.this;
            atomicReferenceFieldUpdater.set(dVar, obj);
            ft.b bVar = new ft.b(dVar, this);
            this.f14483a.k(unit, bVar);
        }

        @Override // ws.l
        public final void n(d0 d0Var, Unit unit) {
            this.f14483a.n(d0Var, unit);
        }

        @Override // ws.l
        public final void o(@NotNull Object obj) {
            this.f14483a.o(obj);
        }

        @Override // cs.a
        public final void resumeWith(@NotNull Object obj) {
            this.f14483a.resumeWith(obj);
        }
    }

    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements n<et.f<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {
        public b() {
            super(3);
        }

        @Override // ls.n
        public final Function1<? super Throwable, ? extends Unit> a(et.f<?> fVar, Object obj, Object obj2) {
            return new e(d.this, obj);
        }
    }

    public d(boolean z10) {
        super(z10 ? 1 : 0);
        y yVar;
        if (z10) {
            yVar = null;
        } else {
            yVar = f.f14489a;
        }
        this.owner = yVar;
        new b();
    }

    @Override // ft.a
    public final Object a(@NotNull es.c frame) {
        int i10;
        boolean z10;
        boolean z11;
        char c10;
        Object obj;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j.f14497g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f14498a;
            if (i11 > i12) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 > i12) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i12));
            } else {
                z10 = false;
                if (i11 <= 0) {
                    z11 = false;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            h.set(this, null);
            c10 = 0;
        } else {
            c10 = 1;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    throw new IllegalStateException("unexpected".toString());
                }
                throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
            }
        } else {
            z10 = true;
        }
        if (z10) {
            return Unit.f21786a;
        }
        m b9 = ws.h.b(ds.b.c(frame));
        try {
            c(new a(b9));
            Object s10 = b9.s();
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            if (s10 == aVar) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            if (s10 == aVar) {
                obj = s10;
            } else {
                obj = Unit.f21786a;
            }
            if (obj != aVar) {
                return Unit.f21786a;
            }
            return obj;
        } catch (Throwable th2) {
            b9.A();
            throw th2;
        }
    }

    @Override // ft.a
    public final void b(Object obj) {
        boolean z10;
        while (e()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            y yVar = f.f14489a;
            if (obj2 != yVar) {
                boolean z11 = false;
                if (obj2 != obj && obj != null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, yVar)) {
                        z11 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (z11) {
                    d();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final boolean e() {
        if (Math.max(j.f14497g.get(this), 0) != 0) {
            return false;
        }
        return true;
    }

    @NotNull
    public final String toString() {
        return "Mutex@" + k0.a(this) + "[isLocked=" + e() + ",owner=" + h.get(this) + ']';
    }
}
