package sn;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import v0.e0;
import v0.p0;

/* compiled from: HomeActivity.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f31179a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(HomeActivity homeActivity) {
        super(0);
        this.f31179a = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        HomeActivity homeActivity = this.f31179a;
        ij.g gVar = homeActivity.f10915x;
        if (gVar != null) {
            ConstraintLayout rootView = gVar.G;
            Intrinsics.checkNotNullExpressionValue(rootView, "mainContainer");
            ij.g gVar2 = homeActivity.f10915x;
            if (gVar2 != null) {
                View navigationView = gVar2.F.f15082e;
                Intrinsics.checkNotNullExpressionValue(navigationView, "getRoot(...)");
                c margin = new c(homeActivity);
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(navigationView, "navigationView");
                Intrinsics.checkNotNullParameter(margin, "margin");
                i2.g gVar3 = new i2.g(12, margin, navigationView);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.i.u(rootView, gVar3);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
