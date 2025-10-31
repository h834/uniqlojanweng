package y9;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import f4.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class c {
    public static final void a(@NotNull i.c cVar, int i10, @NotNull g9.a fragment) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        h0 supportFragmentManager = cVar.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
        aVar.d(i10, fragment, null, 1);
        Intrinsics.checkNotNullExpressionValue(aVar, "add(...)");
        aVar.g();
    }

    public static float b(Number number) {
        DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(metrics, "getDisplayMetrics(...)");
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return number.floatValue() * metrics.density;
    }

    public static final int c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("window");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static final void d(@NotNull Fragment fragment, @NotNull b errorData, View view) {
        Integer num;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Integer num2 = errorData.f36727b;
        if (num2 != null && view != null) {
            Snackbar i10 = Snackbar.i(view, fragment.y(num2.intValue()), -2);
            Intrinsics.checkNotNullExpressionValue(i10, "make(...)");
            boolean z10 = errorData.f36726a;
            BaseTransientBottomBar.f fVar = i10.f9442i;
            int i11 = 4;
            if (z10 && (num = errorData.f36728c) != null) {
                Intrinsics.checkNotNullParameter(i10, "<this>");
                ((TextView) fVar.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i10.j(num.intValue(), new f4.e(errorData, i11));
            } else {
                Intrinsics.checkNotNullParameter(i10, "<this>");
                ((TextView) fVar.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i10.j(R.string.text_ok, new o(i10, 4));
            }
            i10.l();
        }
    }
}
