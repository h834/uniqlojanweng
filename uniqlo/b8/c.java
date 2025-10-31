package b8;

import jh.m;
import jh.o;
import jh.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GsonExt.kt */
/* loaded from: classes.dex */
public final class c {
    public static final String a(@NotNull o oVar, @NotNull String name) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        m mVar = oVar.f18057a.get(name);
        if (mVar == null) {
            return null;
        }
        if (!(mVar instanceof p)) {
            mVar = null;
        }
        if (mVar == null) {
            return null;
        }
        return mVar.h();
    }
}
