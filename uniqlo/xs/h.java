package xs;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;
import yr.i;

/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes2.dex */
public final class h {
    private static volatile Choreographer choreographer;

    static {
        Object a10;
        try {
            h.a aVar = yr.h.f37737b;
            a10 = new f(a(Looper.getMainLooper()));
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = i.a(th2);
        }
        if (a10 instanceof h.b) {
            a10 = null;
        }
    }

    @NotNull
    public static final Handler a(@NotNull Looper looper) {
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics.d(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) invoke;
    }
}
