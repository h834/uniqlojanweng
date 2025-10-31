package fo;

import aj.h;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SizeChartToolTipFactory.kt */
/* loaded from: classes2.dex */
public final class e3 extends h.b {
    @Override // aj.h.b
    @NotNull
    public final aj.h a(@NotNull Context context, androidx.lifecycle.r rVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        h.a aVar = new h.a(context);
        aVar.g();
        aVar.e();
        aVar.f1042c = a0.a.c(1, 0);
        aVar.f(320);
        aVar.E = Integer.valueOf(R.layout.view_size_chart_tooltip);
        aVar.b(12);
        aVar.a(aj.a.TOP);
        aj.b value = aj.b.ALIGN_FIXED;
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.f1051m = value;
        aVar.f1049k = 0.9f;
        aVar.d(0.0f);
        aVar.B = 0.9f;
        aVar.f1045f = a0.a.c(1, 55);
        aVar.c(aj.n.FADE);
        aVar.I = aVar.I;
        aVar.F = false;
        aVar.S = false;
        return new aj.h(aVar.f1040a, aVar);
    }
}
