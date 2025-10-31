package ys;

import at.f;
import bt.w;
import bt.x;
import bt.y;
import et.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import ws.q2;
import yr.h;
import ys.j;

/* compiled from: BufferedChannel.kt */
/* loaded from: classes2.dex */
public class b<E> implements f<E> {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f37754c = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f37755d = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f37756e = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f37757f = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f37758i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f37759p = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f37760q = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f37761r = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f37762s = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;

    /* renamed from: a, reason: collision with root package name */
    public final int f37763a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1<E, Unit> f37764b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* compiled from: BufferedChannel.kt */
    /* loaded from: classes2.dex */
    public final class a implements h<E>, q2 {

        /* renamed from: a, reason: collision with root package name */
        public Object f37765a = ys.e.f37793p;

        /* renamed from: b, reason: collision with root package name */
        public ws.m<? super Boolean> f37766b;

        public a() {
        }

        @Override // ys.h
        public final Object a(@NotNull zs.h frame) {
            k<E> kVar;
            Boolean bool;
            k<E> kVar2;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f37759p;
            b<E> bVar = b.this;
            k<E> kVar3 = (k) atomicReferenceFieldUpdater.get(bVar);
            while (!bVar.y()) {
                long andIncrement = b.f37755d.getAndIncrement(bVar);
                long j10 = ys.e.f37780b;
                long j11 = andIncrement / j10;
                int i10 = (int) (andIncrement % j10);
                if (kVar3.f7008c != j11) {
                    k<E> p10 = bVar.p(j11, kVar3);
                    if (p10 == null) {
                        continue;
                    } else {
                        kVar = p10;
                    }
                } else {
                    kVar = kVar3;
                }
                Object J = bVar.J(kVar, i10, andIncrement, null);
                y yVar = ys.e.f37790m;
                if (J != yVar) {
                    y yVar2 = ys.e.f37792o;
                    if (J == yVar2) {
                        if (andIncrement < bVar.v()) {
                            kVar.a();
                        }
                        kVar3 = kVar;
                    } else {
                        if (J == ys.e.f37791n) {
                            b<E> bVar2 = b.this;
                            ws.m<? super Boolean> b9 = ws.h.b(ds.b.c(frame));
                            try {
                                this.f37766b = b9;
                                Object J2 = bVar2.J(kVar, i10, andIncrement, this);
                                if (J2 == yVar) {
                                    e(kVar, i10);
                                } else {
                                    bt.r rVar = null;
                                    CoroutineContext coroutineContext = b9.f34954e;
                                    Function1<E, Unit> function1 = bVar2.f37764b;
                                    if (J2 == yVar2) {
                                        if (andIncrement < bVar2.v()) {
                                            kVar.a();
                                        }
                                        k<E> kVar4 = (k) b.f37759p.get(bVar2);
                                        while (true) {
                                            if (bVar2.y()) {
                                                ws.m<? super Boolean> mVar = this.f37766b;
                                                Intrinsics.c(mVar);
                                                this.f37766b = null;
                                                this.f37765a = ys.e.f37789l;
                                                Throwable r10 = bVar.r();
                                                if (r10 == null) {
                                                    h.a aVar = yr.h.f37737b;
                                                    mVar.resumeWith(Boolean.FALSE);
                                                } else {
                                                    h.a aVar2 = yr.h.f37737b;
                                                    mVar.resumeWith(yr.i.a(r10));
                                                }
                                            } else {
                                                long andIncrement2 = b.f37755d.getAndIncrement(bVar2);
                                                long j12 = ys.e.f37780b;
                                                long j13 = andIncrement2 / j12;
                                                int i11 = (int) (andIncrement2 % j12);
                                                if (kVar4.f7008c != j13) {
                                                    k<E> p11 = bVar2.p(j13, kVar4);
                                                    if (p11 != null) {
                                                        kVar2 = p11;
                                                    }
                                                } else {
                                                    kVar2 = kVar4;
                                                }
                                                Function1<E, Unit> function12 = function1;
                                                Object J3 = bVar2.J(kVar2, i11, andIncrement2, this);
                                                if (J3 == ys.e.f37790m) {
                                                    e(kVar2, i11);
                                                    break;
                                                }
                                                if (J3 == ys.e.f37792o) {
                                                    if (andIncrement2 < bVar2.v()) {
                                                        kVar2.a();
                                                    }
                                                    kVar4 = kVar2;
                                                    function1 = function12;
                                                } else if (J3 != ys.e.f37791n) {
                                                    kVar2.a();
                                                    this.f37765a = J3;
                                                    this.f37766b = null;
                                                    bool = Boolean.TRUE;
                                                    if (function12 != null) {
                                                        rVar = new bt.r(function12, J3, coroutineContext);
                                                    }
                                                } else {
                                                    throw new IllegalStateException("unexpected".toString());
                                                }
                                            }
                                        }
                                    } else {
                                        kVar.a();
                                        this.f37765a = J2;
                                        this.f37766b = null;
                                        bool = Boolean.TRUE;
                                        if (function1 != null) {
                                            rVar = new bt.r(function1, J2, coroutineContext);
                                        }
                                    }
                                    b9.k(bool, rVar);
                                }
                                Object s10 = b9.s();
                                if (s10 == ds.a.COROUTINE_SUSPENDED) {
                                    Intrinsics.checkNotNullParameter(frame, "frame");
                                }
                                return s10;
                            } catch (Throwable th2) {
                                b9.A();
                                throw th2;
                            }
                        }
                        kVar.a();
                        this.f37765a = J;
                        return Boolean.TRUE;
                    }
                } else {
                    throw new IllegalStateException("unreachable".toString());
                }
            }
            this.f37765a = ys.e.f37789l;
            Throwable r11 = bVar.r();
            if (r11 == null) {
                return Boolean.FALSE;
            }
            int i12 = x.f7009a;
            throw r11;
        }

        @Override // ws.q2
        public final void e(@NotNull w<?> wVar, int i10) {
            ws.m<? super Boolean> mVar = this.f37766b;
            if (mVar != null) {
                mVar.e(wVar, i10);
            }
        }

        @Override // ys.h
        public final E next() {
            boolean z10;
            E e10 = (E) this.f37765a;
            y yVar = ys.e.f37793p;
            if (e10 != yVar) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f37765a = yVar;
                if (e10 != ys.e.f37789l) {
                    return e10;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = b.f37754c;
                Throwable s10 = b.this.s();
                int i10 = x.f7009a;
                throw s10;
            }
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
    }

    /* compiled from: BufferedChannel.kt */
    /* renamed from: ys.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0539b implements q2 {
        @Override // ws.q2
        public final void e(@NotNull w<?> wVar, int i10) {
            throw null;
        }
    }

    /* compiled from: BufferedChannel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements ls.n<et.f<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<E> f37768a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b<E> bVar) {
            super(3);
            this.f37768a = bVar;
        }

        @Override // ls.n
        public final Function1<? super Throwable, ? extends Unit> a(et.f<?> fVar, Object obj, Object obj2) {
            return new ys.c(obj2, this.f37768a, fVar);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @es.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {739}, m = "receiveCatching-JP2dKIU$suspendImpl")
    /* loaded from: classes2.dex */
    public static final class d<E> extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37769a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b<E> f37770b;

        /* renamed from: c, reason: collision with root package name */
        public int f37771c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b<E> bVar, cs.a<? super d> aVar) {
            super(aVar);
            this.f37770b = bVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37769a = obj;
            this.f37771c |= Integer.MIN_VALUE;
            Object E = b.E(this.f37770b, this);
            if (E == ds.a.COROUTINE_SUSPENDED) {
                return E;
            }
            return new j(E);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @es.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3056}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    /* loaded from: classes2.dex */
    public static final class e extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37772a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b<E> f37773b;

        /* renamed from: c, reason: collision with root package name */
        public int f37774c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b<E> bVar, cs.a<? super e> aVar) {
            super(aVar);
            this.f37773b = bVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37772a = obj;
            this.f37774c |= Integer.MIN_VALUE;
            b<E> bVar = this.f37773b;
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f37754c;
            Object F = bVar.F(null, 0, 0L, this);
            if (F == ds.a.COROUTINE_SUSPENDED) {
                return F;
            }
            return new j(F);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(int i10, Function1<? super E, Unit> function1) {
        boolean z10;
        long j10;
        this.f37763a = i10;
        this.f37764b = function1;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            k<Object> kVar = ys.e.f37779a;
            if (i10 != 0) {
                if (i10 != Integer.MAX_VALUE) {
                    j10 = i10;
                } else {
                    j10 = Long.MAX_VALUE;
                }
            } else {
                j10 = 0;
            }
            this.bufferEnd = j10;
            this.completedExpandBuffersAndPauseFlag = q();
            k<Object> kVar2 = new k<>(0L, null, this, 3);
            this.sendSegment = kVar2;
            this.receiveSegment = kVar2;
            if (A()) {
                kVar2 = ys.e.f37779a;
                Intrinsics.d(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = kVar2;
            if (function1 != 0) {
                new c(this);
            }
            this._closeCause = ys.e.f37796s;
            return;
        }
        throw new IllegalArgumentException(androidx.activity.b.c("Invalid channel capacity: ", i10, ", should be >=0").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <E> Object E(b<E> bVar, cs.a<? super j<? extends E>> aVar) {
        d dVar;
        int i10;
        k<E> kVar;
        Object F;
        if (aVar instanceof d) {
            dVar = (d) aVar;
            int i11 = dVar.f37771c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f37771c = i11 - Integer.MIN_VALUE;
                d dVar2 = dVar;
                Object obj = dVar2.f37769a;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = dVar2.f37771c;
                if (i10 == 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                        F = ((j) obj).f37802a;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    k<E> kVar2 = (k) f37759p.get(bVar);
                    while (!bVar.y()) {
                        long andIncrement = f37755d.getAndIncrement(bVar);
                        int i12 = ys.e.f37780b;
                        long j10 = andIncrement / i12;
                        int i13 = (int) (andIncrement % i12);
                        if (kVar2.f7008c != j10) {
                            k<E> p10 = bVar.p(j10, kVar2);
                            if (p10 == null) {
                                continue;
                            } else {
                                kVar = p10;
                            }
                        } else {
                            kVar = kVar2;
                        }
                        Object J = bVar.J(kVar, i13, andIncrement, null);
                        if (J != ys.e.f37790m) {
                            if (J == ys.e.f37792o) {
                                if (andIncrement < bVar.v()) {
                                    kVar.a();
                                }
                                kVar2 = kVar;
                            } else if (J == ys.e.f37791n) {
                                dVar2.f37771c = 1;
                                F = bVar.F(kVar, i13, andIncrement, dVar2);
                                if (F == aVar2) {
                                    return aVar2;
                                }
                            } else {
                                kVar.a();
                                return J;
                            }
                        } else {
                            throw new IllegalStateException("unexpected".toString());
                        }
                    }
                    return new j.a(bVar.r());
                }
                return F;
            }
        }
        dVar = new d(bVar, aVar);
        d dVar22 = dVar;
        Object obj2 = dVar22.f37769a;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = dVar22.f37771c;
        if (i10 == 0) {
        }
        return F;
    }

    public static final k a(b bVar, long j10, k kVar) {
        Object b9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        boolean z10;
        bVar.getClass();
        k<Object> kVar2 = ys.e.f37779a;
        ys.d dVar = ys.d.f37778q;
        do {
            b9 = bt.d.b(kVar, j10, dVar);
            if (bt.a.b(b9)) {
                break;
            }
            w a10 = bt.a.a(b9);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37758i;
                w wVar = (w) atomicReferenceFieldUpdater.get(bVar);
                z10 = true;
                if (wVar.f7008c >= a10.f7008c) {
                    break;
                }
                boolean z11 = false;
                if (!a10.i()) {
                    z10 = false;
                    break;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(bVar, wVar, a10)) {
                        z11 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(bVar) != wVar) {
                        break;
                    }
                }
                if (z11) {
                    if (wVar.e()) {
                        wVar.d();
                    }
                } else if (a10.e()) {
                    a10.d();
                }
            }
        } while (!z10);
        if (bt.a.b(b9)) {
            bVar.m();
            if (kVar.f7008c * ys.e.f37780b < bVar.t()) {
                kVar.a();
            }
        } else {
            k kVar3 = (k) bt.a.a(b9);
            long j13 = kVar3.f7008c;
            if (j13 > j10) {
                long j14 = j13 * ys.e.f37780b;
                do {
                    atomicLongFieldUpdater = f37754c;
                    j11 = atomicLongFieldUpdater.get(bVar);
                    j12 = 1152921504606846975L & j11;
                    if (j12 >= j14) {
                        break;
                    }
                    k<Object> kVar4 = ys.e.f37779a;
                } while (!atomicLongFieldUpdater.compareAndSet(bVar, j11, (((int) (j11 >> 60)) << 60) + j12));
                if (kVar3.f7008c * ys.e.f37780b < bVar.t()) {
                    kVar3.a();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public static final int b(b bVar, k kVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        bVar.getClass();
        kVar.m(i10, obj);
        if (z10) {
            return bVar.K(kVar, i10, obj, j10, obj2, z10);
        }
        Object k10 = kVar.k(i10);
        if (k10 == null) {
            if (bVar.f(j10)) {
                if (kVar.j(i10, null, ys.e.f37782d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (k10 instanceof q2) {
            kVar.m(i10, null);
            if (bVar.H(k10, obj)) {
                kVar.n(i10, ys.e.f37786i);
                return 0;
            }
            y yVar = ys.e.f37788k;
            if (kVar.f37805f.getAndSet((i10 * 2) + 1, yVar) != yVar) {
                kVar.l(i10, true);
            }
            return 5;
        }
        return bVar.K(kVar, i10, obj, j10, obj2, z10);
    }

    public final boolean A() {
        long q10 = q();
        if (q10 != 0 && q10 != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(long j10, k<E> kVar) {
        boolean z10;
        k<E> kVar2;
        k<E> kVar3;
        while (kVar.f7008c < j10 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (kVar.c() && (kVar2 = (k) kVar.b()) != null) {
                kVar = kVar2;
            } else {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37760q;
                    w wVar = (w) atomicReferenceFieldUpdater.get(this);
                    z10 = true;
                    if (wVar.f7008c >= kVar.f7008c) {
                        break;
                    }
                    boolean z11 = false;
                    if (!kVar.i()) {
                        z10 = false;
                        break;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, kVar)) {
                            z11 = true;
                            break;
                        } else if (atomicReferenceFieldUpdater.get(this) != wVar) {
                            break;
                        }
                    }
                    if (z11) {
                        if (wVar.e()) {
                            wVar.d();
                        }
                    } else if (kVar.e()) {
                        kVar.d();
                    }
                }
                if (z10) {
                    return;
                }
            }
        }
    }

    public final Object C(IndexedValue indexedValue, f.a.C0065a.C0066a frame) {
        UndeliveredElementException b9;
        ws.m mVar = new ws.m(1, ds.b.c(frame));
        mVar.t();
        Function1<E, Unit> function1 = this.f37764b;
        if (function1 != null && (b9 = bt.j.b(function1, indexedValue, null)) != null) {
            yr.a.a(b9, u());
            h.a aVar = yr.h.f37737b;
            mVar.resumeWith(yr.i.a(b9));
        } else {
            Throwable u = u();
            h.a aVar2 = yr.h.f37737b;
            mVar.resumeWith(yr.i.a(u));
        }
        Object s10 = mVar.s();
        ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
        if (s10 == aVar3) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (s10 == aVar3) {
            return s10;
        }
        return Unit.f21786a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [bt.y] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [ws.m] */
    public final Object D(@NotNull cs.a<? super E> frame) {
        k<E> kVar;
        ws.m mVar;
        bt.r rVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37759p;
        k<E> kVar2 = (k) atomicReferenceFieldUpdater.get(this);
        while (!y()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37755d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = ys.e.f37780b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (kVar2.f7008c != j11) {
                k<E> p10 = p(j11, kVar2);
                if (p10 == null) {
                    continue;
                } else {
                    kVar = p10;
                }
            } else {
                kVar = kVar2;
            }
            Object J = J(kVar, i10, andIncrement, null);
            ?? r14 = ys.e.f37790m;
            if (J != r14) {
                y yVar = ys.e.f37792o;
                if (J == yVar) {
                    if (andIncrement < v()) {
                        kVar.a();
                    }
                    kVar2 = kVar;
                } else {
                    if (J == ys.e.f37791n) {
                        ws.m b9 = ws.h.b(ds.b.c(frame));
                        try {
                            Object J2 = J(kVar, i10, andIncrement, b9);
                            try {
                                if (J2 == r14) {
                                    mVar = b9;
                                    mVar.e(kVar, i10);
                                } else {
                                    mVar = b9;
                                    Function1<E, Unit> function1 = this.f37764b;
                                    CoroutineContext coroutineContext = mVar.f34954e;
                                    if (J2 == yVar) {
                                        if (andIncrement < v()) {
                                            kVar.a();
                                        }
                                        k<E> kVar3 = (k) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            if (y()) {
                                                h.a aVar = yr.h.f37737b;
                                                mVar.resumeWith(yr.i.a(s()));
                                                break;
                                            }
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j12 = ys.e.f37780b;
                                            long j13 = andIncrement2 / j12;
                                            int i11 = (int) (andIncrement2 % j12);
                                            if (kVar3.f7008c != j13) {
                                                k<E> p11 = p(j13, kVar3);
                                                if (p11 != null) {
                                                    kVar3 = p11;
                                                }
                                            }
                                            CoroutineContext coroutineContext2 = coroutineContext;
                                            J2 = J(kVar3, i11, andIncrement2, mVar);
                                            if (J2 == ys.e.f37790m) {
                                                mVar.e(kVar3, i11);
                                                break;
                                            }
                                            if (J2 == ys.e.f37792o) {
                                                if (andIncrement2 < v()) {
                                                    kVar3.a();
                                                }
                                                coroutineContext = coroutineContext2;
                                            } else if (J2 != ys.e.f37791n) {
                                                kVar3.a();
                                                if (function1 != null) {
                                                    rVar = new bt.r(function1, J2, coroutineContext2);
                                                }
                                            } else {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                        }
                                    } else {
                                        kVar.a();
                                        if (function1 != null) {
                                            rVar = new bt.r(function1, J2, coroutineContext);
                                            mVar.k(J2, rVar);
                                        }
                                        rVar = null;
                                        mVar.k(J2, rVar);
                                    }
                                }
                                J = mVar.s();
                                if (J == ds.a.COROUTINE_SUSPENDED) {
                                    Intrinsics.checkNotNullParameter(frame, "frame");
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r14.A();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r14 = b9;
                        }
                    } else {
                        kVar.a();
                    }
                    return J;
                }
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        Throwable s10 = s();
        int i12 = x.f7009a;
        throw s10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(k<E> kVar, int i10, long j10, cs.a<? super j<? extends E>> aVar) {
        e eVar;
        int i11;
        j jVar;
        bt.r rVar;
        k<E> kVar2;
        b<E> bVar = this;
        if (aVar instanceof e) {
            eVar = (e) aVar;
            int i12 = eVar.f37774c;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                eVar.f37774c = i12 - Integer.MIN_VALUE;
                e frame = eVar;
                Object obj = frame.f37772a;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i11 = frame.f37774c;
                if (i11 == 0) {
                    if (i11 == 1) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    frame.getClass();
                    frame.getClass();
                    frame.f37774c = 1;
                    ws.m b9 = ws.h.b(ds.b.c(frame));
                    try {
                        r rVar2 = new r(b9);
                        Object J = J(kVar, i10, j10, rVar2);
                        if (J == ys.e.f37790m) {
                            rVar2.e(kVar, i10);
                        } else {
                            y yVar = ys.e.f37792o;
                            Function1<E, Unit> function1 = bVar.f37764b;
                            CoroutineContext coroutineContext = b9.f34954e;
                            if (J == yVar) {
                                if (j10 < v()) {
                                    kVar.a();
                                }
                                k<E> kVar3 = (k) f37759p.get(bVar);
                                while (true) {
                                    if (y()) {
                                        h.a aVar3 = yr.h.f37737b;
                                        b9.resumeWith(new j(new j.a(r())));
                                        break;
                                    }
                                    long andIncrement = f37755d.getAndIncrement(bVar);
                                    long j11 = ys.e.f37780b;
                                    long j12 = andIncrement / j11;
                                    int i13 = (int) (andIncrement % j11);
                                    if (kVar3.f7008c != j12) {
                                        k<E> p10 = bVar.p(j12, kVar3);
                                        if (p10 != null) {
                                            kVar2 = p10;
                                        }
                                    } else {
                                        kVar2 = kVar3;
                                    }
                                    k<E> kVar4 = kVar2;
                                    Object J2 = J(kVar2, i13, andIncrement, rVar2);
                                    if (J2 == ys.e.f37790m) {
                                        rVar2.e(kVar4, i13);
                                        break;
                                    }
                                    if (J2 == ys.e.f37792o) {
                                        if (andIncrement < v()) {
                                            kVar4.a();
                                        }
                                        kVar3 = kVar4;
                                        bVar = this;
                                    } else if (J2 != ys.e.f37791n) {
                                        kVar4.a();
                                        jVar = new j(J2);
                                        if (function1 != null) {
                                            rVar = new bt.r(function1, J2, coroutineContext);
                                        }
                                    } else {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                }
                                rVar = null;
                                b9.k(jVar, rVar);
                            } else {
                                kVar.a();
                                jVar = new j(J);
                                if (function1 != null) {
                                    rVar = new bt.r(function1, J, coroutineContext);
                                    b9.k(jVar, rVar);
                                }
                                rVar = null;
                                b9.k(jVar, rVar);
                            }
                        }
                        obj = b9.s();
                        if (obj == ds.a.COROUTINE_SUSPENDED) {
                            Intrinsics.checkNotNullParameter(frame, "frame");
                        }
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    } catch (Throwable th2) {
                        b9.A();
                        throw th2;
                    }
                }
                return ((j) obj).f37802a;
            }
        }
        eVar = new e(bVar, aVar);
        e frame2 = eVar;
        Object obj2 = frame2.f37772a;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i11 = frame2.f37774c;
        if (i11 == 0) {
        }
        return ((j) obj2).f37802a;
    }

    public final void G(q2 q2Var, boolean z10) {
        Throwable u;
        if (!(q2Var instanceof C0539b)) {
            if (q2Var instanceof ws.l) {
                cs.a aVar = (cs.a) q2Var;
                h.a aVar2 = yr.h.f37737b;
                if (z10) {
                    u = s();
                } else {
                    u = u();
                }
                aVar.resumeWith(yr.i.a(u));
                return;
            }
            if (q2Var instanceof r) {
                ws.m<j<? extends E>> mVar = ((r) q2Var).f37812a;
                h.a aVar3 = yr.h.f37737b;
                mVar.resumeWith(new j(new j.a(r())));
                return;
            }
            if (q2Var instanceof a) {
                a aVar4 = (a) q2Var;
                ws.m<? super Boolean> mVar2 = aVar4.f37766b;
                Intrinsics.c(mVar2);
                aVar4.f37766b = null;
                aVar4.f37765a = ys.e.f37789l;
                Throwable r10 = b.this.r();
                if (r10 == null) {
                    h.a aVar5 = yr.h.f37737b;
                    mVar2.resumeWith(Boolean.FALSE);
                    return;
                } else {
                    h.a aVar6 = yr.h.f37737b;
                    mVar2.resumeWith(yr.i.a(r10));
                    return;
                }
            }
            if (q2Var instanceof et.f) {
                ((et.f) q2Var).d(this, ys.e.f37789l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + q2Var).toString());
            }
        }
        ((C0539b) q2Var).getClass();
        h.a aVar7 = yr.h.f37737b;
        throw null;
    }

    public final boolean H(Object obj, E e10) {
        if (obj instanceof et.f) {
            return ((et.f) obj).d(this, e10);
        }
        boolean z10 = obj instanceof r;
        Function1<E, Unit> function1 = this.f37764b;
        bt.r rVar = null;
        if (z10) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            j jVar = new j(e10);
            ws.m<j<? extends E>> mVar = ((r) obj).f37812a;
            if (function1 != null) {
                rVar = new bt.r(function1, e10, mVar.f34954e);
            }
            return ys.e.a(mVar, jVar, rVar);
        }
        if (obj instanceof a) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            a aVar = (a) obj;
            ws.m<? super Boolean> mVar2 = aVar.f37766b;
            Intrinsics.c(mVar2);
            aVar.f37766b = null;
            aVar.f37765a = e10;
            Boolean bool = Boolean.TRUE;
            Function1<E, Unit> function12 = b.this.f37764b;
            if (function12 != null) {
                rVar = new bt.r(function12, e10, mVar2.f34954e);
            }
            return ys.e.a(mVar2, bool, rVar);
        }
        if (obj instanceof ws.l) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            ws.l lVar = (ws.l) obj;
            if (function1 != null) {
                rVar = new bt.r(function1, e10, lVar.getContext());
            }
            return ys.e.a(lVar, e10, rVar);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    public final boolean I(Object obj, k<E> kVar, int i10) {
        et.h hVar;
        if (obj instanceof ws.l) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return ys.e.a((ws.l) obj, Unit.f21786a, null);
        }
        if (obj instanceof et.f) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            Unit unit = Unit.f21786a;
            int h = ((et.e) obj).h(this);
            g.a aVar = et.g.f13420a;
            if (h != 0) {
                if (h != 1) {
                    if (h != 2) {
                        if (h == 3) {
                            hVar = et.h.ALREADY_SELECTED;
                        } else {
                            throw new IllegalStateException(("Unexpected internal result: " + h).toString());
                        }
                    } else {
                        hVar = et.h.CANCELLED;
                    }
                } else {
                    hVar = et.h.REREGISTER;
                }
            } else {
                hVar = et.h.SUCCESSFUL;
            }
            if (hVar == et.h.REREGISTER) {
                kVar.m(i10, null);
            }
            if (hVar == et.h.SUCCESSFUL) {
                return true;
            }
            return false;
        }
        if (obj instanceof C0539b) {
            ((C0539b) obj).getClass();
            ys.e.a(null, Boolean.TRUE, null);
            throw null;
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final Object J(k<E> kVar, int i10, long j10, Object obj) {
        Object k10 = kVar.k(i10);
        AtomicReferenceArray atomicReferenceArray = kVar.f37805f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37754c;
        if (k10 == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ys.e.f37791n;
                }
                if (kVar.j(i10, k10, obj)) {
                    o();
                    return ys.e.f37790m;
                }
            }
        } else if (k10 == ys.e.f37782d && kVar.j(i10, k10, ys.e.f37786i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            kVar.m(i10, null);
            return obj2;
        }
        while (true) {
            Object k11 = kVar.k(i10);
            if (k11 != null && k11 != ys.e.f37783e) {
                if (k11 == ys.e.f37782d) {
                    if (kVar.j(i10, k11, ys.e.f37786i)) {
                        o();
                        Object obj3 = atomicReferenceArray.get(i10 * 2);
                        kVar.m(i10, null);
                        return obj3;
                    }
                } else {
                    y yVar = ys.e.f37787j;
                    if (k11 == yVar) {
                        return ys.e.f37792o;
                    }
                    if (k11 == ys.e.h) {
                        return ys.e.f37792o;
                    }
                    if (k11 == ys.e.f37789l) {
                        o();
                        return ys.e.f37792o;
                    }
                    if (k11 != ys.e.f37785g && kVar.j(i10, k11, ys.e.f37784f)) {
                        boolean z10 = k11 instanceof u;
                        if (z10) {
                            k11 = ((u) k11).f37813a;
                        }
                        if (I(k11, kVar, i10)) {
                            kVar.n(i10, ys.e.f37786i);
                            o();
                            Object obj4 = atomicReferenceArray.get(i10 * 2);
                            kVar.m(i10, null);
                            return obj4;
                        }
                        kVar.n(i10, yVar);
                        kVar.l(i10, false);
                        if (z10) {
                            o();
                        }
                        return ys.e.f37792o;
                    }
                }
            } else if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (kVar.j(i10, k11, ys.e.h)) {
                    o();
                    return ys.e.f37792o;
                }
            } else {
                if (obj == null) {
                    return ys.e.f37791n;
                }
                if (kVar.j(i10, k11, obj)) {
                    o();
                    return ys.e.f37790m;
                }
            }
        }
    }

    public final int K(k<E> kVar, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object k10 = kVar.k(i10);
            if (k10 == null) {
                if (f(j10) && !z10) {
                    if (kVar.j(i10, null, ys.e.f37782d)) {
                        return 1;
                    }
                } else if (z10) {
                    if (kVar.j(i10, null, ys.e.f37787j)) {
                        kVar.l(i10, false);
                        return 4;
                    }
                } else {
                    if (obj == null) {
                        return 3;
                    }
                    if (kVar.j(i10, null, obj)) {
                        return 2;
                    }
                }
            } else if (k10 == ys.e.f37783e) {
                if (kVar.j(i10, k10, ys.e.f37782d)) {
                    return 1;
                }
            } else {
                y yVar = ys.e.f37788k;
                if (k10 == yVar) {
                    kVar.m(i10, null);
                    return 5;
                }
                if (k10 == ys.e.h) {
                    kVar.m(i10, null);
                    return 5;
                }
                if (k10 == ys.e.f37789l) {
                    kVar.m(i10, null);
                    m();
                    return 4;
                }
                kVar.m(i10, null);
                if (k10 instanceof u) {
                    k10 = ((u) k10).f37813a;
                }
                if (H(k10, e10)) {
                    kVar.n(i10, ys.e.f37786i);
                    return 0;
                }
                if (kVar.f37805f.getAndSet((i10 * 2) + 1, yVar) != yVar) {
                    kVar.l(i10, true);
                }
                return 5;
            }
        }
    }

    public final void L(long j10) {
        long j11;
        boolean z10;
        long j12;
        if (A()) {
            return;
        }
        do {
        } while (q() <= j10);
        int i10 = ys.e.f37781c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37757f;
            if (i11 < i10) {
                long q10 = q();
                if (q10 == (atomicLongFieldUpdater.get(this) & 4611686018427387903L) && q10 == q()) {
                    return;
                } else {
                    i11++;
                }
            } else {
                do {
                    j11 = atomicLongFieldUpdater.get(this);
                } while (!atomicLongFieldUpdater.compareAndSet(this, j11, 4611686018427387904L + (j11 & 4611686018427387903L)));
                while (true) {
                    long q11 = q();
                    long j13 = atomicLongFieldUpdater.get(this);
                    long j14 = j13 & 4611686018427387903L;
                    if ((j13 & 4611686018427387904L) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (q11 == j14 && q11 == q()) {
                        break;
                    } else if (!z10) {
                        atomicLongFieldUpdater.compareAndSet(this, j13, j14 + 4611686018427387904L);
                    }
                }
                do {
                    j12 = atomicLongFieldUpdater.get(this);
                } while (!atomicLongFieldUpdater.compareAndSet(this, j12, 0 + (j12 & 4611686018427387903L)));
                return;
            }
        }
    }

    @Override // ys.s
    @NotNull
    public final Object c() {
        k<E> kVar;
        q2 q2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37755d;
        long j10 = atomicLongFieldUpdater.get(this);
        long j11 = f37754c.get(this);
        if (x(j11, true)) {
            return new j.a(r());
        }
        long j12 = j11 & 1152921504606846975L;
        Object obj = j.f37801b;
        if (j10 >= j12) {
            return obj;
        }
        Object obj2 = ys.e.f37788k;
        k<E> kVar2 = (k) f37759p.get(this);
        while (!y()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = ys.e.f37780b;
            long j14 = andIncrement / j13;
            int i10 = (int) (andIncrement % j13);
            if (kVar2.f7008c != j14) {
                k<E> p10 = p(j14, kVar2);
                if (p10 == null) {
                    continue;
                } else {
                    kVar = p10;
                }
            } else {
                kVar = kVar2;
            }
            Object J = J(kVar, i10, andIncrement, obj2);
            if (J == ys.e.f37790m) {
                if (obj2 instanceof q2) {
                    q2Var = (q2) obj2;
                } else {
                    q2Var = null;
                }
                if (q2Var != null) {
                    q2Var.e(kVar, i10);
                }
                L(andIncrement);
                kVar.h();
            } else if (J == ys.e.f37792o) {
                if (andIncrement < v()) {
                    kVar.a();
                }
                kVar2 = kVar;
            } else if (J != ys.e.f37791n) {
                kVar.a();
                obj = J;
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
            return obj;
        }
        return new j.a(r());
    }

    @Override // ys.s
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    @Override // ys.s
    public final Object e(@NotNull at.f fVar) {
        return E(this, fVar);
    }

    public final boolean f(long j10) {
        if (j10 >= q() && j10 >= t() + this.f37763a) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01cb, code lost:
    
        return kotlin.Unit.f21786a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012a, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // ys.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(IndexedValue indexedValue, @NotNull f.a.C0065a.C0066a frame) {
        k kVar;
        ws.m mVar;
        int b9;
        ws.m mVar2;
        Object s10;
        ds.a aVar;
        k kVar2;
        Object obj = null;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37758i;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37754c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean x10 = x(andIncrement, false);
            int i10 = ys.e.f37780b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (kVar3.f7008c != j12) {
                k a10 = a(this, j12, kVar3);
                if (a10 == null) {
                    if (x10) {
                        Object C = C(indexedValue, frame);
                        if (C == ds.a.COROUTINE_SUSPENDED) {
                            return C;
                        }
                    }
                } else {
                    kVar = a10;
                }
            } else {
                kVar = kVar3;
            }
            k kVar4 = kVar;
            int b10 = b(this, kVar, i11, indexedValue, j10, obj, x10);
            if (b10 != 0) {
                if (b10 == 1) {
                    break;
                }
                if (b10 != 2) {
                    if (b10 != 3) {
                        if (b10 != 4) {
                            if (b10 == 5) {
                                kVar4.a();
                            }
                            kVar3 = kVar4;
                            obj = null;
                        } else {
                            if (j10 < t()) {
                                kVar4.a();
                            }
                            Object C2 = C(indexedValue, frame);
                            if (C2 == ds.a.COROUTINE_SUSPENDED) {
                                return C2;
                            }
                        }
                    } else {
                        ws.m b11 = ws.h.b(ds.b.c(frame));
                        try {
                            b9 = b(this, kVar4, i11, indexedValue, j10, b11, false);
                        } catch (Throwable th2) {
                            th = th2;
                            mVar = b11;
                        }
                        try {
                            if (b9 != 0) {
                                if (b9 != 1) {
                                    if (b9 != 2) {
                                        if (b9 != 4) {
                                            if (b9 == 5) {
                                                kVar4.a();
                                                k kVar5 = (k) atomicReferenceFieldUpdater.get(this);
                                                while (true) {
                                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                                    long j13 = andIncrement2 & 1152921504606846975L;
                                                    boolean x11 = x(andIncrement2, false);
                                                    int i12 = ys.e.f37780b;
                                                    long j14 = i12;
                                                    long j15 = j13 / j14;
                                                    int i13 = (int) (j13 % j14);
                                                    if (kVar5.f7008c != j15) {
                                                        k a11 = a(this, j15, kVar5);
                                                        if (a11 == null) {
                                                            if (x11) {
                                                                break;
                                                            }
                                                        } else {
                                                            kVar2 = a11;
                                                        }
                                                    } else {
                                                        kVar2 = kVar5;
                                                    }
                                                    k kVar6 = kVar2;
                                                    int b12 = b(this, kVar2, i13, indexedValue, j13, b11, x11);
                                                    if (b12 != 0) {
                                                        if (b12 == 1) {
                                                            break;
                                                        }
                                                        if (b12 != 2) {
                                                            if (b12 != 3) {
                                                                if (b12 != 4) {
                                                                    if (b12 == 5) {
                                                                        kVar6.a();
                                                                    }
                                                                    kVar5 = kVar6;
                                                                } else if (j13 < t()) {
                                                                    kVar6.a();
                                                                }
                                                            } else {
                                                                throw new IllegalStateException("unexpected".toString());
                                                            }
                                                        } else if (x11) {
                                                            kVar6.h();
                                                        } else {
                                                            mVar2 = b11;
                                                            mVar2.e(kVar6, i13 + i12);
                                                        }
                                                    } else {
                                                        mVar2 = b11;
                                                        kVar6.a();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                        } else {
                                            mVar2 = b11;
                                            if (j10 < t()) {
                                                kVar4.a();
                                            }
                                        }
                                        Function1<E, Unit> function1 = this.f37764b;
                                        if (function1 != null) {
                                            bt.j.a(function1, indexedValue, mVar2.f34954e);
                                        }
                                        Throwable u = u();
                                        h.a aVar2 = yr.h.f37737b;
                                        mVar2.resumeWith(yr.i.a(u));
                                    } else {
                                        mVar2 = b11;
                                        mVar2.e(kVar4, i11 + i10);
                                    }
                                    s10 = mVar2.s();
                                    aVar = ds.a.COROUTINE_SUSPENDED;
                                    if (s10 == aVar) {
                                        Intrinsics.checkNotNullParameter(frame, "frame");
                                    }
                                    if (s10 != aVar) {
                                        s10 = Unit.f21786a;
                                    }
                                    if (s10 == aVar) {
                                        return s10;
                                    }
                                }
                                mVar2 = b11;
                            } else {
                                mVar2 = b11;
                                kVar4.a();
                            }
                            h.a aVar3 = yr.h.f37737b;
                            mVar2.resumeWith(Unit.f21786a);
                            s10 = mVar2.s();
                            aVar = ds.a.COROUTINE_SUSPENDED;
                            if (s10 == aVar) {
                            }
                            if (s10 != aVar) {
                            }
                            if (s10 == aVar) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mVar = b9;
                            mVar.A();
                            throw th;
                        }
                    }
                } else if (x10) {
                    kVar4.h();
                    Object C3 = C(indexedValue, frame);
                    if (C3 == ds.a.COROUTINE_SUSPENDED) {
                        return C3;
                    }
                }
            } else {
                kVar4.a();
                break;
            }
        }
    }

    @Override // ys.t
    public final boolean h(Throwable th2) {
        return i(th2, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r0 = ys.e.f37796s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r1 = ys.b.f37761r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r1.compareAndSet(r15, r0, r16) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1.get(r15) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r17 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        r2 = r10.get(r15);
        r4 = ys.e.f37779a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r10.compareAndSet(r15, r2, (3 << 60) + (r2 & 1152921504606846975L)) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r13 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        r0 = ys.b.f37762s;
        r1 = r0.get(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        if (r1 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        r2 = ys.e.f37794q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (r0.compareAndSet(r15, r1, r2) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000b, code lost:
    
        if (r17 != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (r0.get(r15) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r0 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if (r1 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        ms.c0.b(1, r1);
        ((kotlin.jvm.functions.Function1) r1).invoke(r());
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000d, code lost:
    
        r2 = r10.get(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0084, code lost:
    
        r2 = ys.e.f37795r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0052, code lost:
    
        r2 = r10.get(r15);
        r0 = (int) (r2 >> 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0059, code lost:
    
        if (r0 == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (((int) (r2 >> 60)) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x005b, code lost:
    
        if (r0 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x005e, code lost:
    
        r0 = r2 & 1152921504606846975L;
        r4 = ys.e.f37779a;
        r4 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0072, code lost:
    
        if (r10.compareAndSet(r15, r2, (r4 << 60) + r0) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0064, code lost:
    
        r0 = r2 & 1152921504606846975L;
        r4 = ys.e.f37779a;
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        r4 = ys.e.f37779a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0032, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r10.compareAndSet(r15, r2, (1 << 60) + (r2 & 1152921504606846975L)) == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Throwable th2, boolean z10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37754c;
    }

    @Override // ys.s
    @NotNull
    public final h<E> iterator() {
        return new a();
    }

    @Override // ys.t
    public final void j(@NotNull n nVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z10;
        boolean z11;
        while (true) {
            atomicReferenceFieldUpdater = f37762s;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, nVar)) {
                z10 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(this) != null) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            y yVar = ys.e.f37794q;
            if (obj == yVar) {
                y yVar2 = ys.e.f37795r;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVar2)) {
                        z11 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != yVar) {
                        z11 = false;
                        break;
                    }
                }
            } else {
                if (obj == ys.e.f37795r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!z11);
        nVar.invoke(r());
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0097, code lost:
    
        r1 = (ys.k) ((bt.e) bt.e.f6969b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k<E> k(long j10) {
        Object obj;
        long j11;
        boolean z10;
        Object obj2 = f37760q.get(this);
        k kVar = (k) f37758i.get(this);
        if (kVar.f7008c > ((k) obj2).f7008c) {
            obj2 = kVar;
        }
        k kVar2 = (k) f37759p.get(this);
        if (kVar2.f7008c > ((k) obj2).f7008c) {
            obj2 = kVar2;
        }
        bt.e eVar = (bt.e) obj2;
        while (true) {
            eVar.getClass();
            Object obj3 = bt.e.f6968a.get(eVar);
            y yVar = bt.d.f6962a;
            obj = null;
            if (obj3 == yVar) {
                break;
            }
            bt.e eVar2 = (bt.e) obj3;
            if (eVar2 == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bt.e.f6968a;
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, null, yVar)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(eVar) != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    break;
                }
            } else {
                eVar = eVar2;
            }
        }
        k<E> kVar3 = (k) eVar;
        if (z()) {
            k<E> kVar4 = kVar3;
            loop2: do {
                int i10 = ys.e.f37780b - 1;
                while (true) {
                    if (-1 >= i10) {
                        break;
                    }
                    j11 = (kVar4.f7008c * ys.e.f37780b) + i10;
                    if (j11 < t()) {
                        break loop2;
                    }
                    while (true) {
                        Object k10 = kVar4.k(i10);
                        if (k10 != null && k10 != ys.e.f37783e) {
                            if (k10 == ys.e.f37782d) {
                                break loop2;
                            }
                        } else if (kVar4.j(i10, k10, ys.e.f37789l)) {
                            kVar4.h();
                            break;
                        }
                    }
                    i10--;
                }
            } while (kVar4 != null);
            j11 = -1;
            if (j11 != -1) {
                n(j11);
            }
        }
        loop5: for (k<E> kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((bt.e) bt.e.f6969b.get(kVar5))) {
            for (int i11 = ys.e.f37780b - 1; -1 < i11; i11--) {
                if ((kVar5.f7008c * ys.e.f37780b) + i11 < j10) {
                    break loop5;
                }
                while (true) {
                    Object k11 = kVar5.k(i11);
                    if (k11 != null && k11 != ys.e.f37783e) {
                        if (k11 instanceof u) {
                            if (kVar5.j(i11, k11, ys.e.f37789l)) {
                                obj = bt.a.c(obj, ((u) k11).f37813a);
                                kVar5.l(i11, true);
                                break;
                            }
                        } else {
                            if (!(k11 instanceof q2)) {
                                break;
                            }
                            if (kVar5.j(i11, k11, ys.e.f37789l)) {
                                obj = bt.a.c(obj, k11);
                                kVar5.l(i11, true);
                                break;
                            }
                        }
                    } else if (kVar5.j(i11, k11, ys.e.f37789l)) {
                        kVar5.h();
                        break;
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                G((q2) obj, true);
            } else {
                ArrayList arrayList = (ArrayList) obj;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    G((q2) arrayList.get(size), true);
                }
            }
        }
        return kVar3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
    
        return kotlin.Unit.f21786a;
     */
    @Override // ys.t
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(E e10) {
        boolean z10;
        k kVar;
        q2 q2Var;
        k kVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37754c;
        long j10 = atomicLongFieldUpdater.get(this);
        if (x(j10, false)) {
            z10 = false;
        } else {
            z10 = !f(j10 & 1152921504606846975L);
        }
        j.b bVar = j.f37801b;
        if (z10) {
            return bVar;
        }
        Object obj = ys.e.f37787j;
        k kVar3 = (k) f37758i.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean x10 = x(andIncrement, false);
            int i10 = ys.e.f37780b;
            long j12 = i10;
            long j13 = j11 / j12;
            int i11 = (int) (j11 % j12);
            if (kVar3.f7008c != j13) {
                k a10 = a(this, j13, kVar3);
                if (a10 == null) {
                    if (x10) {
                        return new j.a(u());
                    }
                } else {
                    kVar = a10;
                }
            } else {
                kVar = kVar3;
            }
            k kVar4 = kVar;
            int b9 = b(this, kVar, i11, e10, j11, obj, x10);
            if (b9 != 0) {
                if (b9 == 1) {
                    break;
                }
                if (b9 != 2) {
                    if (b9 != 3) {
                        if (b9 != 4) {
                            if (b9 == 5) {
                                kVar4.a();
                            }
                            kVar3 = kVar4;
                        } else {
                            if (j11 < t()) {
                                kVar4.a();
                            }
                            return new j.a(u());
                        }
                    } else {
                        throw new IllegalStateException("unexpected".toString());
                    }
                } else {
                    if (x10) {
                        kVar4.h();
                        return new j.a(u());
                    }
                    if (obj instanceof q2) {
                        q2Var = (q2) obj;
                    } else {
                        q2Var = null;
                    }
                    if (q2Var != null) {
                        kVar2 = kVar4;
                        q2Var.e(kVar2, i11 + i10);
                    } else {
                        kVar2 = kVar4;
                    }
                    kVar2.h();
                    return bVar;
                }
            } else {
                kVar4.a();
                break;
            }
        }
    }

    @Override // ys.t
    public final boolean m() {
        return x(f37754c.get(this), false);
    }

    public final void n(long j10) {
        UndeliveredElementException b9;
        k<E> kVar = (k) f37759p.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37755d;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(this.f37763a + j11, q())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, j11 + 1)) {
                long j12 = ys.e.f37780b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (kVar.f7008c != j13) {
                    k<E> p10 = p(j13, kVar);
                    if (p10 == null) {
                        continue;
                    } else {
                        kVar = p10;
                    }
                }
                Object J = J(kVar, i10, j11, null);
                if (J == ys.e.f37792o) {
                    if (j11 < v()) {
                        kVar.a();
                    }
                } else {
                    kVar.a();
                    Function1<E, Unit> function1 = this.f37764b;
                    if (function1 != null && (b9 = bt.j.b(function1, J, null)) != null) {
                        throw b9;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0158, code lost:
    
        r13 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        boolean z10;
        boolean z11;
        Object b9;
        k<E> kVar;
        boolean z12;
        boolean z13;
        if (A()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37760q;
        k<E> kVar2 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f37756e.getAndIncrement(this);
            long j10 = andIncrement / ys.e.f37780b;
            if (v() <= andIncrement) {
                if (kVar2.f7008c < j10 && kVar2.b() != 0) {
                    B(j10, kVar2);
                }
                w(1L);
                return;
            }
            if (kVar2.f7008c != j10) {
                ys.d dVar = ys.d.f37778q;
                do {
                    b9 = bt.d.b(kVar2, j10, dVar);
                    if (bt.a.b(b9)) {
                        break;
                    }
                    w a10 = bt.a.a(b9);
                    while (true) {
                        w wVar = (w) atomicReferenceFieldUpdater.get(this);
                        if (wVar.f7008c >= a10.f7008c) {
                            break;
                        }
                        if (!a10.i()) {
                            z12 = false;
                            break;
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, a10)) {
                                z13 = true;
                                break;
                            } else if (atomicReferenceFieldUpdater.get(this) != wVar) {
                                z13 = false;
                                break;
                            }
                        }
                        if (z13) {
                            if (wVar.e()) {
                                wVar.d();
                            }
                        } else if (a10.e()) {
                            a10.d();
                        }
                    }
                    z12 = true;
                } while (!z12);
                if (bt.a.b(b9)) {
                    m();
                    B(j10, kVar2);
                    w(1L);
                } else {
                    kVar = (k) bt.a.a(b9);
                    long j11 = kVar.f7008c;
                    if (j11 > j10) {
                        long j12 = ys.e.f37780b;
                        if (f37756e.compareAndSet(this, andIncrement + 1, j12 * j11)) {
                            w((kVar.f7008c * j12) - andIncrement);
                        } else {
                            w(1L);
                        }
                    }
                    if (kVar != null) {
                        continue;
                    } else {
                        kVar2 = kVar;
                    }
                }
                kVar = null;
                if (kVar != null) {
                }
            }
            int i10 = (int) (andIncrement % ys.e.f37780b);
            Object k10 = kVar2.k(i10);
            boolean z14 = k10 instanceof q2;
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37755d;
            if (!z14 || andIncrement < atomicLongFieldUpdater.get(this) || !kVar2.j(i10, k10, ys.e.f37785g)) {
                while (true) {
                    Object k11 = kVar2.k(i10);
                    if (k11 instanceof q2) {
                        if (andIncrement < atomicLongFieldUpdater.get(this)) {
                            if (kVar2.j(i10, k11, new u((q2) k11))) {
                                break;
                            }
                        } else if (kVar2.j(i10, k11, ys.e.f37785g)) {
                            if (I(k11, kVar2, i10)) {
                                kVar2.n(i10, ys.e.f37782d);
                            } else {
                                kVar2.n(i10, ys.e.f37787j);
                                z10 = false;
                                kVar2.l(i10, false);
                            }
                        }
                    } else {
                        z10 = false;
                        if (k11 != ys.e.f37787j) {
                            if (k11 == null) {
                                if (kVar2.j(i10, k11, ys.e.f37783e)) {
                                    break;
                                }
                            } else {
                                if (k11 == ys.e.f37782d || k11 == ys.e.h || k11 == ys.e.f37786i || k11 == ys.e.f37788k || k11 == ys.e.f37789l) {
                                    break;
                                }
                                if (k11 != ys.e.f37784f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + k11).toString());
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    if (z11) {
                        w(1L);
                        return;
                    }
                    w(1L);
                }
            } else if (I(k10, kVar2, i10)) {
                kVar2.n(i10, ys.e.f37782d);
                z11 = true;
                if (z11) {
                }
            } else {
                kVar2.n(i10, ys.e.f37787j);
                kVar2.l(i10, false);
                z11 = false;
                if (z11) {
                }
            }
        }
    }

    public final k<E> p(long j10, k<E> kVar) {
        Object b9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        k<Object> kVar2 = ys.e.f37779a;
        ys.d dVar = ys.d.f37778q;
        do {
            b9 = bt.d.b(kVar, j10, dVar);
            if (bt.a.b(b9)) {
                break;
            }
            w a10 = bt.a.a(b9);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37759p;
                w wVar = (w) atomicReferenceFieldUpdater.get(this);
                if (wVar.f7008c >= a10.f7008c) {
                    break;
                }
                if (!a10.i()) {
                    z11 = false;
                    break;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, a10)) {
                        z12 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != wVar) {
                        z12 = false;
                        break;
                    }
                }
                if (z12) {
                    if (wVar.e()) {
                        wVar.d();
                    }
                } else if (a10.e()) {
                    a10.d();
                }
            }
            z11 = true;
        } while (!z11);
        if (bt.a.b(b9)) {
            m();
            if (kVar.f7008c * ys.e.f37780b < v()) {
                kVar.a();
            }
        } else {
            k<E> kVar3 = (k) bt.a.a(b9);
            boolean A = A();
            long j12 = kVar3.f7008c;
            if (!A && j10 <= q() / ys.e.f37780b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f37760q;
                    w wVar2 = (w) atomicReferenceFieldUpdater2.get(this);
                    if (wVar2.f7008c >= j12) {
                        break;
                    }
                    if (!kVar3.i()) {
                        break;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, wVar2, kVar3)) {
                            z10 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater2.get(this) != wVar2) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        if (wVar2.e()) {
                            wVar2.d();
                        }
                    } else if (kVar3.e()) {
                        kVar3.d();
                    }
                }
            }
            if (j12 > j10) {
                long j13 = j12 * ys.e.f37780b;
                do {
                    atomicLongFieldUpdater = f37755d;
                    j11 = atomicLongFieldUpdater.get(this);
                    if (j11 >= j13) {
                        break;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j13));
                if (kVar3.f7008c * ys.e.f37780b < v()) {
                    kVar3.a();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public final long q() {
        return f37756e.get(this);
    }

    public final Throwable r() {
        return (Throwable) f37761r.get(this);
    }

    public final Throwable s() {
        Throwable r10 = r();
        if (r10 == null) {
            return new ClosedReceiveChannelException();
        }
        return r10;
    }

    public final long t() {
        return f37755d.get(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c9, code lost:
    
        r3 = (ys.k) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d0, code lost:
    
        if (r3 != null) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        boolean z10;
        boolean a10;
        boolean a11;
        boolean a12;
        boolean a13;
        boolean a14;
        boolean a15;
        boolean a16;
        String obj;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f37754c.get(this) >> 60);
        if (i10 != 2) {
            if (i10 == 3) {
                sb2.append("cancelled,");
            }
        } else {
            sb2.append("closed,");
        }
        sb2.append("capacity=" + this.f37763a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List e10 = zr.p.e(f37759p.get(this), f37758i.get(this), f37760q.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : e10) {
            if (((k) obj2) != ys.e.f37779a) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j10 = ((k) next).f7008c;
                do {
                    Object next2 = it.next();
                    long j11 = ((k) next2).f7008c;
                    if (j10 > j11) {
                        next = next2;
                        j10 = j11;
                    }
                } while (it.hasNext());
            }
            k kVar = (k) next;
            long t7 = t();
            long v4 = v();
            loop2: while (true) {
                int i12 = ys.e.f37780b;
                int i13 = i11;
                while (true) {
                    if (i13 >= i12) {
                        break;
                    }
                    long j12 = (kVar.f7008c * ys.e.f37780b) + i13;
                    if (j12 >= v4 && j12 >= t7) {
                        break loop2;
                    }
                    Object k10 = kVar.k(i13);
                    Object obj3 = kVar.f37805f.get(i13 * 2);
                    if (k10 instanceof ws.l) {
                        if (j12 < t7 && j12 >= v4) {
                            obj = "receive";
                        } else if (j12 < v4 && j12 >= t7) {
                            obj = "send";
                        } else {
                            obj = "cont";
                        }
                    } else if (k10 instanceof et.f) {
                        if (j12 < t7 && j12 >= v4) {
                            obj = "onReceive";
                        } else if (j12 < v4 && j12 >= t7) {
                            obj = "onSend";
                        } else {
                            obj = "select";
                        }
                    } else if (k10 instanceof r) {
                        obj = "receiveCatching";
                    } else if (k10 instanceof C0539b) {
                        obj = "sendBroadcast";
                    } else if (k10 instanceof u) {
                        obj = "EB(" + k10 + ')';
                    } else {
                        if (Intrinsics.a(k10, ys.e.f37784f)) {
                            a10 = true;
                        } else {
                            a10 = Intrinsics.a(k10, ys.e.f37785g);
                        }
                        if (a10) {
                            obj = "resuming_sender";
                        } else {
                            if (k10 == null) {
                                a11 = true;
                            } else {
                                a11 = Intrinsics.a(k10, ys.e.f37783e);
                            }
                            if (a11) {
                                a12 = true;
                            } else {
                                a12 = Intrinsics.a(k10, ys.e.f37786i);
                            }
                            if (a12) {
                                a13 = true;
                            } else {
                                a13 = Intrinsics.a(k10, ys.e.h);
                            }
                            if (a13) {
                                a14 = true;
                            } else {
                                a14 = Intrinsics.a(k10, ys.e.f37788k);
                            }
                            if (a14) {
                                a15 = true;
                            } else {
                                a15 = Intrinsics.a(k10, ys.e.f37787j);
                            }
                            if (a15) {
                                a16 = true;
                            } else {
                                a16 = Intrinsics.a(k10, ys.e.f37789l);
                            }
                            if (!a16) {
                                obj = k10.toString();
                            } else {
                                i13++;
                            }
                        }
                    }
                    if (obj3 != null) {
                        sb2.append("(" + obj + ',' + obj3 + "),");
                    } else {
                        sb2.append(obj + ',');
                    }
                    i13++;
                }
                i11 = 0;
            }
            Intrinsics.checkNotNullParameter(sb2, "<this>");
            if (sb2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (sb2.charAt(kotlin.text.r.t(sb2)) == ',') {
                    Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(sb2.length() - 1), "this.deleteCharAt(index)");
                }
                sb2.append("]");
                return sb2.toString();
            }
            throw new NoSuchElementException("Char sequence is empty.");
        }
        throw new NoSuchElementException();
    }

    @NotNull
    public final Throwable u() {
        Throwable r10 = r();
        if (r10 == null) {
            return new ClosedSendChannelException("Channel was closed");
        }
        return r10;
    }

    public final long v() {
        return f37754c.get(this) & 1152921504606846975L;
    }

    public final void w(long j10) {
        boolean z10;
        boolean z11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37757f;
        if ((atomicLongFieldUpdater.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        do {
            if ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        } while (z11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0187, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c1, code lost:
    
        r0 = (ys.k) ((bt.e) bt.e.f6969b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x(long j10, boolean z10) {
        boolean z11;
        boolean z12;
        q2 q2Var;
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                k<E> k10 = k(j10 & 1152921504606846975L);
                Object obj = null;
                UndeliveredElementException undeliveredElementException = null;
                loop0: do {
                    int i11 = ys.e.f37780b - 1;
                    while (true) {
                        if (-1 >= i11) {
                            break;
                        }
                        long j11 = (k10.f7008c * ys.e.f37780b) + i11;
                        while (true) {
                            Object k11 = k10.k(i11);
                            if (k11 == ys.e.f37786i) {
                                break loop0;
                            }
                            y yVar = ys.e.f37782d;
                            AtomicReferenceArray atomicReferenceArray = k10.f37805f;
                            Function1<E, Unit> function1 = this.f37764b;
                            if (k11 == yVar) {
                                if (j11 < t()) {
                                    break loop0;
                                }
                                if (k10.j(i11, k11, ys.e.f37789l)) {
                                    if (function1 != null) {
                                        undeliveredElementException = bt.j.b(function1, atomicReferenceArray.get(i11 * 2), undeliveredElementException);
                                    }
                                    k10.m(i11, null);
                                    k10.h();
                                }
                            } else if (k11 != ys.e.f37783e && k11 != null) {
                                if (!(k11 instanceof q2) && !(k11 instanceof u)) {
                                    y yVar2 = ys.e.f37785g;
                                    if (k11 == yVar2 || k11 == ys.e.f37784f) {
                                        break loop0;
                                    }
                                    if (k11 != yVar2) {
                                        break;
                                    }
                                } else {
                                    if (j11 < t()) {
                                        break loop0;
                                    }
                                    if (k11 instanceof u) {
                                        q2Var = ((u) k11).f37813a;
                                    } else {
                                        q2Var = (q2) k11;
                                    }
                                    if (k10.j(i11, k11, ys.e.f37789l)) {
                                        if (function1 != null) {
                                            undeliveredElementException = bt.j.b(function1, atomicReferenceArray.get(i11 * 2), undeliveredElementException);
                                        }
                                        obj = bt.a.c(obj, q2Var);
                                        k10.m(i11, null);
                                        k10.h();
                                    }
                                }
                            } else if (k10.j(i11, k11, ys.e.f37789l)) {
                                k10.h();
                                break;
                            }
                        }
                        i11--;
                    }
                } while (k10 != null);
                if (obj != null) {
                    if (!(obj instanceof ArrayList)) {
                        G((q2) obj, false);
                    } else {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            G((q2) arrayList.get(size), false);
                        }
                    }
                }
                if (undeliveredElementException != null) {
                    throw undeliveredElementException;
                }
            } else {
                throw new IllegalStateException(ag.x.f("unexpected close status: ", i10).toString());
            }
        } else {
            k(j10 & 1152921504606846975L);
            if (z10) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37759p;
                    k<E> kVar = (k) atomicReferenceFieldUpdater.get(this);
                    long t7 = t();
                    if (v() <= t7) {
                        break;
                    }
                    long j12 = ys.e.f37780b;
                    long j13 = t7 / j12;
                    if (kVar.f7008c != j13 && (kVar = p(j13, kVar)) == null) {
                        if (((k) atomicReferenceFieldUpdater.get(this)).f7008c < j13) {
                            break;
                        }
                    } else {
                        kVar.a();
                        int i12 = (int) (t7 % j12);
                        while (true) {
                            Object k12 = kVar.k(i12);
                            if (k12 != null && k12 != ys.e.f37783e) {
                                if (k12 == ys.e.f37782d || (k12 != ys.e.f37787j && k12 != ys.e.f37789l && k12 != ys.e.f37786i && k12 != ys.e.h && (k12 == ys.e.f37785g || (k12 != ys.e.f37784f && t7 == t())))) {
                                    z12 = true;
                                }
                            } else if (kVar.j(i12, k12, ys.e.h)) {
                                o();
                                break;
                            }
                        }
                        if (z12) {
                            z11 = true;
                            break;
                        }
                        f37755d.compareAndSet(this, t7, 1 + t7);
                    }
                }
                z11 = false;
                if (z11) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean y() {
        return x(f37754c.get(this), true);
    }

    public boolean z() {
        return false;
    }
}
