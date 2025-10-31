package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class p extends p1 {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m<?> f34965e;

    public p(@NotNull m<?> mVar) {
        this.f34965e = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        l(th2);
        return Unit.f21786a;
    }

    @Override // ws.y
    public final void l(Throwable th2) {
        boolean z10;
        t1 m4 = m();
        m<?> mVar = this.f34965e;
        Throwable r10 = mVar.r(m4);
        boolean z11 = false;
        if (mVar.x()) {
            cs.a<?> aVar = mVar.f34953d;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            bt.i iVar = (bt.i) aVar;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bt.i.f6972p;
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                bt.y yVar = bt.j.f6978b;
                boolean z12 = true;
                if (Intrinsics.a(obj, yVar)) {
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(iVar, yVar, r10)) {
                            z10 = true;
                            break;
                        } else if (atomicReferenceFieldUpdater.get(iVar) != yVar) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        break;
                    }
                } else {
                    if (obj instanceof Throwable) {
                        break;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(iVar, obj, null)) {
                            break;
                        } else if (atomicReferenceFieldUpdater.get(iVar) != obj) {
                            z12 = false;
                            break;
                        }
                    }
                    if (z12) {
                        break;
                    }
                }
            }
            z11 = true;
        }
        if (!z11) {
            mVar.cancel(r10);
            if (!mVar.x()) {
                mVar.p();
            }
        }
    }
}
