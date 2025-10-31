package lj;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import hr.w0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ObservableExt.kt */
/* loaded from: classes2.dex */
public final class k0 {
    public static final int a(int i10) {
        return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
    }

    @NotNull
    public static final hr.h0 b(@NotNull wq.j jVar, @NotNull Resources res) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(res, "<this>");
        long integer = res.getInteger(R.integer.click_duration);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        w0 y10 = jVar.y(integer, timeUnit);
        Intrinsics.checkNotNullParameter(res, "<this>");
        return a0.a.g(y10.i(res.getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)");
    }
}
