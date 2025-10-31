package f9;

import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Delegates.kt */
/* loaded from: classes.dex */
public final class i extends ps.a<Object> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SimpleRangeView f13643b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Number number, SimpleRangeView simpleRangeView) {
        super(number);
        this.f13643b = simpleRangeView;
    }

    @Override // ps.a
    public final void a(@NotNull ts.h property) {
        Intrinsics.checkNotNullParameter(property, "property");
        ts.h<Object>[] hVarArr = SimpleRangeView.M0;
        SimpleRangeView simpleRangeView = this.f13643b;
        simpleRangeView.k();
        simpleRangeView.requestLayout();
    }
}
