package ft;

import bt.w;
import bt.y;
import ft.d;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f14493c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head");

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f14494d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f14495e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail");

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f14496f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx");

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f14497g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits");
    private volatile int _availablePermits;

    /* renamed from: a, reason: collision with root package name */
    public final int f14498a = 1;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f14499b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public j(int i10) {
        boolean z10;
        if (i10 >= 0 && i10 <= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            l lVar = new l(0L, null, 2);
            this.head = lVar;
            this.tail = lVar;
            this._availablePermits = 1 - i10;
            this.f14499b = new h(this);
            return;
        }
        throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@NotNull d.a aVar) {
        Object b9;
        boolean z10;
        boolean z11;
        boolean z12;
        g gVar;
        long j10;
        boolean z13;
        boolean z14;
        while (true) {
            int andDecrement = f14497g.getAndDecrement(this);
            if (andDecrement <= this.f14498a) {
                Function1 function1 = this.f14499b;
                if (andDecrement > 0) {
                    aVar.k(Unit.f21786a, function1);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14495e;
                l lVar = (l) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f14496f.getAndIncrement(this);
                g gVar2 = g.f14490q;
                long j11 = andIncrement / k.f14505f;
                while (true) {
                    b9 = bt.d.b(lVar, j11, gVar2);
                    if (bt.a.b(b9)) {
                        break;
                    }
                    w a10 = bt.a.a(b9);
                    while (true) {
                        w wVar = (w) atomicReferenceFieldUpdater.get(this);
                        gVar = gVar2;
                        j10 = j11;
                        if (wVar.f7008c >= a10.f7008c) {
                            break;
                        }
                        if (!a10.i()) {
                            z13 = false;
                            break;
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, a10)) {
                                z14 = true;
                                break;
                            } else if (atomicReferenceFieldUpdater.get(this) != wVar) {
                                z14 = false;
                                break;
                            }
                        }
                        if (z14) {
                            if (wVar.e()) {
                                wVar.d();
                            }
                        } else {
                            if (a10.e()) {
                                a10.d();
                            }
                            gVar2 = gVar;
                            j11 = j10;
                        }
                    }
                    if (z13) {
                        break;
                    }
                    gVar2 = gVar;
                    j11 = j10;
                }
                l lVar2 = (l) bt.a.a(b9);
                int i10 = (int) (andIncrement % k.f14505f);
                AtomicReferenceArray atomicReferenceArray = lVar2.f14506e;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i10, null, aVar)) {
                        z10 = true;
                        break;
                    } else if (atomicReferenceArray.get(i10) != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    aVar.e(lVar2, i10);
                } else {
                    y yVar = k.f14501b;
                    y yVar2 = k.f14502c;
                    AtomicReferenceArray atomicReferenceArray2 = lVar2.f14506e;
                    while (true) {
                        if (atomicReferenceArray2.compareAndSet(i10, yVar, yVar2)) {
                            z11 = true;
                            break;
                        } else if (atomicReferenceArray2.get(i10) != yVar) {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        aVar.k(Unit.f21786a, function1);
                    } else {
                        z12 = false;
                        if (!z12) {
                            return;
                        }
                    }
                }
                z12 = true;
                if (!z12) {
                }
            }
        }
    }

    public final void d() {
        int i10;
        Object b9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14497g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f14498a;
            if (andIncrement < i11) {
                if (andIncrement >= 0) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14493c;
                l lVar = (l) atomicReferenceFieldUpdater.get(this);
                long andIncrement2 = f14494d.getAndIncrement(this);
                long j10 = andIncrement2 / k.f14505f;
                i iVar = i.f14492q;
                do {
                    b9 = bt.d.b(lVar, j10, iVar);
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
                            z13 = false;
                            break;
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, a10)) {
                                z14 = true;
                                break;
                            } else if (atomicReferenceFieldUpdater.get(this) != wVar) {
                                z14 = false;
                                break;
                            }
                        }
                        if (z14) {
                            if (wVar.e()) {
                                wVar.d();
                            }
                        } else if (a10.e()) {
                            a10.d();
                        }
                    }
                    z13 = true;
                } while (!z13);
                l lVar2 = (l) bt.a.a(b9);
                lVar2.a();
                if (lVar2.f7008c <= j10) {
                    int i12 = (int) (andIncrement2 % k.f14505f);
                    y yVar = k.f14501b;
                    AtomicReferenceArray atomicReferenceArray = lVar2.f14506e;
                    Object andSet = atomicReferenceArray.getAndSet(i12, yVar);
                    if (andSet == null) {
                        int i13 = k.f14500a;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i13) {
                                if (atomicReferenceArray.get(i12) == k.f14502c) {
                                    z10 = true;
                                    break;
                                }
                                i14++;
                            } else {
                                y yVar2 = k.f14501b;
                                y yVar3 = k.f14503d;
                                while (true) {
                                    if (atomicReferenceArray.compareAndSet(i12, yVar2, yVar3)) {
                                        z11 = true;
                                        z12 = true;
                                        break;
                                    } else if (atomicReferenceArray.get(i12) != yVar2) {
                                        z11 = true;
                                        z12 = false;
                                        break;
                                    }
                                }
                                z10 = z12 ^ z11;
                            }
                        }
                    } else if (andSet != k.f14504e) {
                        if (andSet instanceof ws.l) {
                            ws.l lVar3 = (ws.l) andSet;
                            y b10 = lVar3.b(Unit.f21786a, this.f14499b);
                            if (b10 != null) {
                                lVar3.o(b10);
                                z10 = true;
                            }
                        } else if (andSet instanceof et.f) {
                            z10 = ((et.f) andSet).d(this, Unit.f21786a);
                        } else {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                    }
                }
                z10 = false;
            } else {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
        } while (!z10);
    }
}
