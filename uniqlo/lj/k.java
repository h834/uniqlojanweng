package lj;

import an.r1;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Extensions.kt */
/* loaded from: classes2.dex */
public final class k {
    public static final float a(@NotNull Number number, @NotNull DisplayMetrics metrics) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return number.floatValue() * metrics.density;
    }

    public static /* synthetic */ float b(Number number) {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return a(number, displayMetrics);
    }

    public static final boolean c(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (Intrinsics.a("uq", r1.UQ.getCode())) {
            return Intrinsics.a("uniqloapp", uri.getScheme());
        }
        if (Intrinsics.a("uq", r1.PL.getCode())) {
            return Intrinsics.a("plstapp", uri.getScheme());
        }
        return false;
    }
}
