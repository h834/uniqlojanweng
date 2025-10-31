package p5;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemIdInfoDao.kt */
/* loaded from: classes.dex */
public interface j {
    default void a(@NotNull l id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        f(id2.f27061b, id2.f27060a);
    }

    @NotNull
    ArrayList c();

    void d(@NotNull i iVar);

    i e(int i10, @NotNull String str);

    void f(int i10, @NotNull String str);

    default i h(@NotNull l id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return e(id2.f27061b, id2.f27060a);
    }

    void i(@NotNull String str);
}
