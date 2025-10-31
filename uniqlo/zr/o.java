package zr;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsJVM.kt */
/* loaded from: classes2.dex */
public class o {
    @NotNull
    public static final as.b a(@NotNull as.b builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (builder.f6246e == null) {
            builder.p();
            builder.f6245d = true;
            if (builder.f6244c <= 0) {
                return as.b.f6241i;
            }
            return builder;
        }
        throw new IllegalStateException();
    }

    @NotNull
    public static final <T> List<T> b(T t7) {
        List<T> singletonList = Collections.singletonList(t7);
        Intrinsics.checkNotNullExpressionValue(singletonList, "singletonList(...)");
        return singletonList;
    }
}
