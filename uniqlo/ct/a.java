package ct;

import bt.v;
import kotlin.jvm.functions.Function2;
import ms.c0;
import org.jetbrains.annotations.NotNull;
import ws.w;
import ws.w1;

/* compiled from: Undispatched.kt */
/* loaded from: classes2.dex */
public final class a {
    public static final Object a(@NotNull v vVar, v vVar2, @NotNull Function2 function2) {
        Object wVar;
        Object L;
        try {
            c0.b(2, function2);
            wVar = function2.invoke(vVar2, vVar);
        } catch (Throwable th2) {
            wVar = new w(th2, false);
        }
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (wVar != aVar && (L = vVar.L(wVar)) != w1.f35009b) {
            if (!(L instanceof w)) {
                return w1.a(L);
            }
            throw ((w) L).f35005a;
        }
        return aVar;
    }
}
