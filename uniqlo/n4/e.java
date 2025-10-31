package n4;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EntityInsertionAdapter.kt */
/* loaded from: classes.dex */
public abstract class e<T> extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull o database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    public abstract void e(r4.f fVar, T t7);

    public final void f(T t7) {
        r4.f a10 = a();
        try {
            e(a10, t7);
            a10.C0();
        } finally {
            d(a10);
        }
    }
}
