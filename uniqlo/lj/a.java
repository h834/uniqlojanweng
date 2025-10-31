package lj;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.x0;

/* compiled from: ActivityExt.kt */
/* loaded from: classes2.dex */
public final class a {
    public static final void a(@NotNull Activity activity) {
        IBinder windowToken;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null && (windowToken = currentFocus.getWindowToken()) != null) {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public static final void b(@NotNull i.c cVar, boolean z10) {
        int color;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Window window = cVar.getWindow();
        if (window != null) {
            if (z10) {
                color = j0.a.getColor(cVar.getApplicationContext(), R.color.live_station_black_bg);
            } else {
                color = j0.a.getColor(cVar.getApplicationContext(), android.R.color.white);
            }
            window.setStatusBarColor(color);
        }
        new x0(cVar.getWindow(), cVar.getWindow().getDecorView()).a(!z10);
    }

    public static final void c(@NotNull androidx.fragment.app.v vVar, @NotNull EditText view) {
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        View currentFocus = vVar.getCurrentFocus();
        if (currentFocus != null && currentFocus.getWindowToken() != null) {
            Object systemService = vVar.getSystemService("input_method");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(view, 0);
        }
    }
}
