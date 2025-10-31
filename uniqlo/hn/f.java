package hn;

import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: AccountSettingFragment.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16061a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar) {
        super(0);
        this.f16061a = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        fn.a u02 = this.f16061a.u0();
        fn.a.T(u02, u02.f14020e.u(), u02.f14016a.getString(R.string.text_wishto_withdraw), false, null, null, 492);
        return Unit.f21786a;
    }
}
