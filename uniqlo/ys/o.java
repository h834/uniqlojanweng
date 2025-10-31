package ys;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import m5.c;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: Produce.kt */
/* loaded from: classes2.dex */
public final class o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r5v0, types: [m5.c$a, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [kotlin.jvm.functions.Function0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@NotNull q qVar, @NotNull c.a aVar, @NotNull cs.a aVar2) {
        m frame;
        int i10;
        boolean z10;
        try {
            if (aVar2 instanceof m) {
                frame = (m) aVar2;
                int i11 = frame.f37810d;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    frame.f37810d = i11 - Integer.MIN_VALUE;
                    Object obj = frame.f37809c;
                    ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                    i10 = frame.f37810d;
                    if (i10 == 0) {
                        if (i10 == 1) {
                            aVar = frame.f37808b;
                            yr.i.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        yr.i.b(obj);
                        if (frame.getContext().get(o1.b.f34963a) == qVar) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            frame.f37807a = qVar;
                            frame.f37808b = aVar;
                            frame.f37810d = 1;
                            ws.m mVar = new ws.m(1, ds.b.c(frame));
                            mVar.t();
                            qVar.j(new n(mVar));
                            Object s10 = mVar.s();
                            if (s10 == aVar3) {
                                Intrinsics.checkNotNullParameter(frame, "frame");
                            }
                            if (s10 == aVar3) {
                                return aVar3;
                            }
                        } else {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                        }
                    }
                    aVar.invoke();
                    return Unit.f21786a;
                }
            }
            if (i10 == 0) {
            }
            aVar.invoke();
            return Unit.f21786a;
        } catch (Throwable th2) {
            aVar.invoke();
            throw th2;
        }
        frame = new m(aVar2);
        Object obj2 = frame.f37809c;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = frame.f37810d;
    }
}
