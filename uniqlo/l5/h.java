package l5;

import g5.l;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p5.s;
import ws.d0;
import ws.h0;
import ws.q1;

/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f22195a;

    static {
        String f10 = l.f("WorkConstraintsTracker");
        Intrinsics.checkNotNullExpressionValue(f10, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f22195a = f10;
    }

    @NotNull
    public static final q1 a(@NotNull e eVar, @NotNull s spec, @NotNull d0 dispatcher, @NotNull d listener) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(listener, "listener");
        q1 context = new q1(null);
        dispatcher.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ws.h.c(h0.a(CoroutineContext.a.a(dispatcher, context)), null, new g(eVar, spec, listener, null), 3);
        return context;
    }
}
