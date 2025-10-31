package bt;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f6962a = new y("CLOSED");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final y f6963b = new y("CONDITION_FALSE");

    public static final void a(int i10) {
        boolean z10 = true;
        if (i10 < 1) {
            z10 = false;
        }
        if (z10) {
        } else {
            throw new IllegalArgumentException(ag.x.f("Expected positive parallelism level, but got ", i10).toString());
        }
    }

    @NotNull
    public static final Object b(@NotNull w wVar, long j10, @NotNull Function2 function2) {
        boolean z10;
        while (true) {
            if (wVar.f7008c >= j10 && !wVar.c()) {
                return wVar;
            }
            Object obj = e.f6968a.get(wVar);
            y yVar = f6962a;
            if (obj == yVar) {
                return yVar;
            }
            w wVar2 = (w) ((e) obj);
            if (wVar2 == null) {
                wVar2 = (w) function2.invoke(Long.valueOf(wVar.f7008c + 1), wVar);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f6968a;
                    if (atomicReferenceFieldUpdater.compareAndSet(wVar, null, wVar2)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(wVar) != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    if (wVar.c()) {
                        wVar.d();
                    }
                }
            }
            wVar = wVar2;
        }
    }
}
