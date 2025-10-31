package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public abstract class s1 extends y implements y0, j1 {

    /* renamed from: d, reason: collision with root package name */
    public t1 f34972d;

    @Override // ws.j1
    public final a2 b() {
        return null;
    }

    @Override // ws.y0
    public final void dispose() {
        boolean z10;
        bt.m mVar;
        boolean z11;
        t1 m4 = m();
        do {
            Object F = m4.F();
            z10 = false;
            if (F instanceof s1) {
                if (F == this) {
                    b1 b1Var = w1.f35014g;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34974a;
                        if (atomicReferenceFieldUpdater.compareAndSet(m4, F, b1Var)) {
                            z10 = true;
                            break;
                        } else if (atomicReferenceFieldUpdater.get(m4) != F) {
                            break;
                        }
                    }
                } else {
                    return;
                }
            } else {
                if (!(F instanceof j1) || ((j1) F).b() == null) {
                    return;
                }
                do {
                    Object g4 = g();
                    if (g4 instanceof bt.t) {
                        bt.m mVar2 = ((bt.t) g4).f7005a;
                        return;
                    }
                    if (g4 == this) {
                        return;
                    }
                    Intrinsics.d(g4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    mVar = (bt.m) g4;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = bt.m.f6989c;
                    bt.t tVar = (bt.t) atomicReferenceFieldUpdater2.get(mVar);
                    if (tVar == null) {
                        tVar = new bt.t(mVar);
                        atomicReferenceFieldUpdater2.lazySet(mVar, tVar);
                    }
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = bt.m.f6987a;
                        if (atomicReferenceFieldUpdater3.compareAndSet(this, g4, tVar)) {
                            z11 = true;
                            break;
                        } else if (atomicReferenceFieldUpdater3.get(this) != g4) {
                            z11 = false;
                            break;
                        }
                    }
                } while (!z11);
                mVar.d();
                return;
            }
        } while (!z10);
    }

    @Override // ws.j1
    public final boolean isActive() {
        return true;
    }

    @NotNull
    public final t1 m() {
        t1 t1Var = this.f34972d;
        if (t1Var != null) {
            return t1Var;
        }
        Intrinsics.k("job");
        throw null;
    }

    @Override // bt.m
    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '@' + k0.a(this) + "[job@" + k0.a(m()) + ']';
    }
}
