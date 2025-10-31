package sn;

import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: HomeActivity.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f31178a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(HomeActivity homeActivity) {
        super(1);
        this.f31178a = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        this.f31178a.F = num.intValue();
        return Unit.f21786a;
    }
}
