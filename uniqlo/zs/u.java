package zs;

import bt.y;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;
import zs.s;

/* compiled from: StateFlow.kt */
/* loaded from: classes2.dex */
public final class u extends at.b<s<?>> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f39340a = AtomicReferenceFieldUpdater.newUpdater(u.class, Object.class, "_state");
    private volatile Object _state;

    @Override // at.b
    public final boolean a(s<?> sVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f39340a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, t.f39338a);
        return true;
    }

    public final Object b(@NotNull s.a frame) {
        boolean z10 = true;
        ws.m mVar = new ws.m(1, ds.b.c(frame));
        mVar.t();
        y yVar = t.f39338a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f39340a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, yVar, mVar)) {
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != yVar) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            h.a aVar = yr.h.f37737b;
            mVar.resumeWith(Unit.f21786a);
        }
        Object s10 = mVar.s();
        ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
        if (s10 == aVar2) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (s10 == aVar2) {
            return s10;
        }
        return Unit.f21786a;
    }

    public final void c(s sVar) {
        f39340a.set(this, null);
    }
}
