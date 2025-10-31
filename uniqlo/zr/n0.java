package zr;

import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SetsJVM.kt */
/* loaded from: classes2.dex */
public class n0 {
    @NotNull
    public static final as.h a(@NotNull as.h builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        as.d<E, ?> dVar = builder.f6276a;
        dVar.d();
        dVar.u = true;
        if (dVar.f6262q <= 0) {
            Intrinsics.d(as.d.f6253w, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        }
        if (dVar.f6262q <= 0) {
            return as.h.f6275b;
        }
        return builder;
    }

    @NotNull
    public static final <T> Set<T> b(T t7) {
        Set<T> singleton = Collections.singleton(t7);
        Intrinsics.checkNotNullExpressionValue(singleton, "singleton(...)");
        return singleton;
    }
}
