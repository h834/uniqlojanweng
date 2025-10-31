package an;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l0.f;
import org.jetbrains.annotations.NotNull;
import v0.x0;

/* compiled from: ScreenModeHandler.kt */
/* loaded from: classes2.dex */
public final class x implements w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f1809a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f1810b;

    public x(@NotNull sn.d applyBottomEdgeDelegate, @NotNull sn.e applyTopEdgeDelegate) {
        Intrinsics.checkNotNullParameter(applyBottomEdgeDelegate, "applyBottomEdgeDelegate");
        Intrinsics.checkNotNullParameter(applyTopEdgeDelegate, "applyTopEdgeDelegate");
        this.f1809a = applyBottomEdgeDelegate;
        this.f1810b = applyTopEdgeDelegate;
    }

    @Override // an.w
    public final void a(@NotNull Window window, @NotNull View view, @NotNull Resources.Theme theme) {
        x0.e cVar;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(theme, "theme");
        v0.t0.a(window, false);
        Resources resources = view.getResources();
        ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
        window.setStatusBarColor(f.b.a(resources, R.color.transparent, theme));
        window.setNavigationBarColor(-1);
        if (Build.VERSION.SDK_INT >= 30) {
            cVar = new x0.d(window);
        } else {
            cVar = new x0.c(window, view);
        }
        cVar.c(true);
        cVar.b(true);
        this.f1810b.invoke();
        this.f1809a.invoke();
    }
}
