package et;

import bt.w;
import bt.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.j;
import ws.l;
import ws.q2;
import ws.y0;
import zr.o;
import zr.z;

/* compiled from: Select.kt */
/* loaded from: classes2.dex */
public final class e<R> extends j implements f, q2 {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f13417c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "state");

    /* renamed from: a, reason: collision with root package name */
    public y0 f13418a;

    /* renamed from: b, reason: collision with root package name */
    public Object f13419b;
    private volatile Object state;

    /* compiled from: Select.kt */
    /* loaded from: classes2.dex */
    public final class a {
    }

    @Override // et.f
    public final void b(@NotNull y0 y0Var) {
        this.f13418a = y0Var;
    }

    @Override // et.f
    public final boolean d(@NotNull Object obj, Object obj2) {
        if (h(obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // et.f
    public final void f(Object obj) {
        this.f13419b = obj;
    }

    @Override // ws.k
    public final void g(Throwable th2) {
        boolean z10;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13417c;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == g.f13422c) {
                return;
            }
            y yVar = g.f13423d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, yVar)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
    }

    @Override // et.f
    @NotNull
    public final CoroutineContext getContext() {
        return null;
    }

    public final int h(Object obj) {
        boolean z10;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13417c;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof l)) {
                if (Intrinsics.a(obj2, g.f13422c)) {
                    z10 = true;
                } else {
                    z10 = obj2 instanceof a;
                }
                if (z10) {
                    return 3;
                }
                if (Intrinsics.a(obj2, g.f13423d)) {
                    return 2;
                }
                boolean z11 = false;
                if (Intrinsics.a(obj2, g.f13421b)) {
                    List b9 = o.b(obj);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, b9)) {
                            z11 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    if (z11) {
                        return 1;
                    }
                } else if (obj2 instanceof List) {
                    ArrayList E = z.E(obj, (Collection) obj2);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, E)) {
                            z11 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    if (z11) {
                        return 1;
                    }
                } else {
                    throw new IllegalStateException(("Unexpected state: " + obj2).toString());
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        g(th2);
        return Unit.f21786a;
    }

    @Override // ws.q2
    public final void e(@NotNull w<?> wVar, int i10) {
    }
}
