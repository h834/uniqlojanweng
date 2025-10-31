package fo;

import aj.h;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloormapTooltipFactory.kt */
/* loaded from: classes2.dex */
public final class k extends h.b {
    @Override // aj.h.b
    @NotNull
    public final aj.h a(@NotNull Context context, androidx.lifecycle.r rVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        h.a aVar = new h.a(context);
        aVar.g();
        aVar.e();
        aVar.E = Integer.valueOf(R.layout.view_floormap_tooltip);
        aVar.b(12);
        aVar.a(aj.a.TOP);
        aj.b value = aj.b.ALIGN_FIXED;
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.f1051m = value;
        aVar.f1049k = 0.9f;
        aVar.f1045f = a0.a.c(1, 55);
        aVar.f1046g = a0.a.c(1, 2);
        aVar.d(0.0f);
        aVar.B = 0.9f;
        aVar.c(aj.n.FADE);
        aVar.F = false;
        aVar.S = false;
        aVar.I = aVar.I;
        return new aj.h(aVar.f1040a, aVar);
    }
}
