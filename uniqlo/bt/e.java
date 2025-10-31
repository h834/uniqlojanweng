package bt;

import bt.e;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes2.dex */
public abstract class e<N extends e<N>> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6968a = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6969b = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public e(N n10) {
        this._prev = n10;
    }

    public final void a() {
        f6969b.lazySet(this, null);
    }

    public final N b() {
        Object obj = f6968a.get(this);
        if (obj == d.f6962a) {
            return null;
        }
        return (N) obj;
    }

    public abstract boolean c();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [bt.e] */
    public final void d() {
        boolean z10;
        e eVar;
        boolean z11;
        boolean z12;
        ?? b9;
        if (b() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6969b;
            e eVar2 = (e) atomicReferenceFieldUpdater.get(this);
            while (eVar2 != null && eVar2.c()) {
                eVar2 = (e) atomicReferenceFieldUpdater.get(eVar2);
            }
            N b10 = b();
            Intrinsics.c(b10);
            while (b10.c() && (b9 = b10.b()) != 0) {
                b10 = b9;
            }
            do {
                Object obj = atomicReferenceFieldUpdater.get(b10);
                if (((e) obj) == null) {
                    eVar = null;
                } else {
                    eVar = eVar2;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(b10, obj, eVar)) {
                        z11 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(b10) != obj) {
                        z11 = false;
                        break;
                    }
                }
            } while (!z11);
            if (eVar2 != null) {
                f6968a.set(eVar2, b10);
            }
            if (b10.c()) {
                if (b10.b() == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    continue;
                }
            }
            if (eVar2 == null || !eVar2.c()) {
                return;
            }
        }
    }
}
