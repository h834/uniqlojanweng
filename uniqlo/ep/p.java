package ep;

import android.view.View;
import com.uniqlo.ja.catalogue.view.widget.VerticalFlingLayout;
import g1.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerticalFlingLayout.kt */
/* loaded from: classes2.dex */
public final class p extends c.AbstractC0193c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VerticalFlingLayout f13369a;

    public p(VerticalFlingLayout verticalFlingLayout) {
        this.f13369a = verticalFlingLayout;
    }

    @Override // g1.c.AbstractC0193c
    public final int b(@NotNull View child, int i10) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (i10 <= 0) {
            return 0;
        }
        return i10;
    }

    @Override // g1.c.AbstractC0193c
    public final int d(@NotNull View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return 1;
    }

    @Override // g1.c.AbstractC0193c
    public final void g(@NotNull View changedView, int i10, int i11) {
        float f10;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        VerticalFlingLayout verticalFlingLayout = this.f13369a;
        if (verticalFlingLayout.f11152f != null) {
            verticalFlingLayout.f11153i = Float.valueOf(Math.min(1.0f, Math.abs(i11 - r0.intValue()) / (verticalFlingLayout.getMeasuredHeight() / 2)));
            ls.n<Integer, Integer, Float, Unit> positionChangeListener = verticalFlingLayout.getPositionChangeListener();
            if (positionChangeListener != null) {
                Integer valueOf = Integer.valueOf(i11);
                Integer valueOf2 = Integer.valueOf(i10);
                Float f11 = verticalFlingLayout.f11153i;
                if (f11 != null) {
                    f10 = f11.floatValue();
                } else {
                    f10 = 0.0f;
                }
                positionChangeListener.a(valueOf, valueOf2, Float.valueOf(f10));
            }
        }
    }

    @Override // g1.c.AbstractC0193c
    public final void h(@NotNull View releasedChild, float f10, float f11) {
        int i10;
        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
        VerticalFlingLayout verticalFlingLayout = this.f13369a;
        verticalFlingLayout.f11153i = null;
        Integer num = verticalFlingLayout.f11151e;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = verticalFlingLayout.f11152f;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                if (Math.abs(f11) >= 1500.0f && f11 >= 0.0f) {
                    if (f11 > 0.0f) {
                        i10 = verticalFlingLayout.getMeasuredHeight();
                    } else {
                        i10 = -releasedChild.getMeasuredHeight();
                    }
                    g1.c cVar = verticalFlingLayout.f11150d;
                    if (cVar != null) {
                        cVar.s(releasedChild, intValue, i10);
                    }
                    verticalFlingLayout.invalidate();
                    Function0<Unit> function0 = verticalFlingLayout.f11149c;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                g1.c cVar2 = verticalFlingLayout.f11150d;
                if (cVar2 != null) {
                    cVar2.q(intValue, intValue2);
                }
                verticalFlingLayout.invalidate();
            }
        }
    }

    @Override // g1.c.AbstractC0193c
    public final boolean i(@NotNull View child, int i10) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.f13369a.f11147a && child.getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
