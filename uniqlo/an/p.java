package an;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogUtil.kt */
/* loaded from: classes2.dex */
public final class p {
    @NotNull
    public static final hr.l a(@NotNull wq.j jVar, @NotNull r doubleClickPreventer, @NotNull Function1 ignoreCase) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(doubleClickPreventer, "doubleClickPreventer");
        Intrinsics.checkNotNullParameter(ignoreCase, "ignoreCase");
        t tVar = new t(ignoreCase, doubleClickPreventer);
        jVar.getClass();
        hr.l lVar = new hr.l(new hr.s(jVar, tVar), new u(doubleClickPreventer), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    public static final void c(@NotNull DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<this>");
        if (dialogInterface instanceof androidx.appcompat.app.b) {
            ((androidx.appcompat.app.b) dialogInterface).e(-2).setAllCaps(false);
        }
    }

    public static final void d(@NotNull DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<this>");
        if (dialogInterface instanceof androidx.appcompat.app.b) {
            ((androidx.appcompat.app.b) dialogInterface).e(-1).setAllCaps(false);
        }
    }
}
