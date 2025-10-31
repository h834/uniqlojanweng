package l9;

import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogFragmentExt.kt */
/* loaded from: classes.dex */
public final class e {
    public static final void a(@NotNull n nVar, @NotNull h0 manager, String str) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            nVar.z0(manager, str);
        } catch (IllegalStateException unused) {
            manager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(manager);
            Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
            aVar.d(0, nVar, str, 1);
            aVar.h();
        }
    }
}
