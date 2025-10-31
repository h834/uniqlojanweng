package lj;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class g {
    public static final <T> T a(@NotNull h1.o<T> oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        return oVar.f15070b;
    }

    public static final boolean b(@NotNull h1.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.f15069b;
    }

    public static final void c(@NotNull h1.n nVar, boolean z10) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        nVar.s(z10);
    }

    public static final void d(@NotNull h1.o oVar, Serializable serializable) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        oVar.s(serializable);
    }
}
