package jo;

import aj.b;
import aj.h;
import aj.n;
import android.content.Context;
import androidx.lifecycle.r;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SizeRecommendationTooltipFactory.kt */
/* loaded from: classes2.dex */
public final class a extends h.b {
    @Override // aj.h.b
    @NotNull
    public final h a(@NotNull Context context, r rVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        h.a aVar = new h.a(context);
        aVar.g();
        aVar.e();
        aVar.E = Integer.valueOf(R.layout.view_size_recommendation_tooltip);
        aVar.b(12);
        aVar.a(aj.a.TOP);
        b value = b.ALIGN_FIXED;
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.f1051m = value;
        aVar.f1049k = 0.5f;
        aVar.d(0.0f);
        aVar.B = 0.9f;
        aVar.f1046g = a0.a.c(1, 8);
        aVar.c(n.FADE);
        aVar.I = aVar.I;
        aVar.F = false;
        aVar.S = false;
        return new h(aVar.f1040a, aVar);
    }
}
