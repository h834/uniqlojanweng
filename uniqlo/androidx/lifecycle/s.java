package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.i2;
import ws.w0;

/* compiled from: LifecycleOwner.kt */
/* loaded from: classes.dex */
public final class s {
    @NotNull
    public static final n a(@NotNull r rVar) {
        n nVar;
        boolean z10;
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        k lifecycle = rVar.getLifecycle();
        Intrinsics.checkNotNullParameter(lifecycle, "<this>");
        while (true) {
            nVar = (n) lifecycle.f3728a.get();
            if (nVar != null) {
                break;
            }
            i2 i2Var = new i2(null);
            dt.c cVar = w0.f35006a;
            nVar = new n(lifecycle, i2Var.plus(bt.q.f7001a.J0()));
            AtomicReference<Object> atomicReference = lifecycle.f3728a;
            while (true) {
                if (atomicReference.compareAndSet(null, nVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReference.get() != null) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                dt.c cVar2 = w0.f35006a;
                ws.h.c(nVar, bt.q.f7001a.J0(), new m(nVar, null), 2);
                break;
            }
        }
        return nVar;
    }
}
