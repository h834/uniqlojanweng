package l9;

import android.content.res.Resources;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.v;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import hr.w0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.j;

/* compiled from: ActivityExt.kt */
/* loaded from: classes.dex */
public final class a {
    public static final void a(@NotNull v vVar) {
        IBinder windowToken;
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        View currentFocus = vVar.getCurrentFocus();
        if (currentFocus != null && (windowToken = currentFocus.getWindowToken()) != null) {
            Object systemService = vVar.getSystemService("input_method");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @NotNull
    public static final h0 b(@NotNull j jVar, @NotNull Resources res) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(res, "<this>");
        long integer = res.getInteger(R.integer.lib_payment_click_duration);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        w0 y10 = jVar.y(integer, timeUnit);
        Intrinsics.checkNotNullParameter(res, "<this>");
        return a0.a.g(y10.i(res.getInteger(R.integer.lib_payment_delay_ripple), timeUnit), "observeOn(...)");
    }
}
