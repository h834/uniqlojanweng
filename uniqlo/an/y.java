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
public final class y implements w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f1862a;

    public y(@NotNull sn.d applyBottomEdgeDelegate) {
        Intrinsics.checkNotNullParameter(applyBottomEdgeDelegate, "applyBottomEdgeDelegate");
        this.f1862a = applyBottomEdgeDelegate;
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
        if (Build.VERSION.SDK_INT >= 30) {
            cVar = new x0.d(window);
        } else {
            cVar = new x0.c(window, view);
        }
        cVar.c(false);
        cVar.b(true);
        this.f1862a.invoke();
    }
}
