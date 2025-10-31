package ws;

import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: DebugStrings.kt */
/* loaded from: classes2.dex */
public final class k0 {
    @NotNull
    public static final String a(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    public static final String b(@NotNull cs.a<?> aVar) {
        Object a10;
        if (aVar instanceof bt.i) {
            return aVar.toString();
        }
        try {
            h.a aVar2 = yr.h.f37737b;
            a10 = aVar + '@' + a(aVar);
        } catch (Throwable th2) {
            h.a aVar3 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        if (yr.h.a(a10) != null) {
            a10 = aVar.getClass().getName() + '@' + a(aVar);
        }
        return (String) a10;
    }
}
