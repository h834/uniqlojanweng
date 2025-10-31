package hn;

import an.o1;
import android.os.Bundle;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import hn.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSettingFragment.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<sj.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16065a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar) {
        super(1);
        this.f16065a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(sj.a aVar) {
        sj.a aVar2 = aVar;
        Intrinsics.c(aVar2);
        e.a aVar3 = e.f16047o0;
        e fragment = this.f16065a;
        fragment.getClass();
        switch (e.b.f16057a[aVar2.ordinal()]) {
            case 1:
                fn.a u02 = fragment.u0();
                fn.a.T(u02, u02.f14020e.f(), u02.f14016a.getString(R.string.text_memberinfo_edit), false, null, null, 492);
                break;
            case 2:
                fn.a u03 = fragment.u0();
                fn.a.T(u03, u03.f14020e.d(), u03.f14016a.getString(R.string.text_change_email_title), false, null, null, 492);
                break;
            case 3:
                fn.a u04 = fragment.u0();
                fn.a.T(u04, u04.f14020e.e(), u04.f14016a.getString(R.string.text_edit_pw_title), false, null, null, 492);
                break;
            case 4:
                fn.a u05 = fragment.u0();
                fn.a.T(u05, u05.f14020e.k(), u05.f14016a.getString(R.string.text_express_order_setting_title), false, null, null, 492);
                break;
            case 5:
                fn.a u06 = fragment.u0();
                fn.a.T(u06, u06.f14020e.c(), u06.f14016a.getString(R.string.text_creditcard_list), false, null, null, 492);
                break;
            case 6:
                fn.a u07 = fragment.u0();
                fn.a.S(u07, u07.f14020e.h(), u07.f14016a.getString(R.string.text_giftcard_balance), null, null, null, 124);
                break;
            case 7:
                fn.a u08 = fragment.u0();
                fn.a.T(u08, u08.f14020e.b(), u08.f14016a.getString(R.string.text_addressbook_edit), false, null, null, 492);
                break;
            case 8:
                fn.a u09 = fragment.u0();
                fn.a.T(u09, u09.f14020e.g(), u09.f14016a.getString(R.string.text_mysize_confirm_edit), false, null, null, 492);
                break;
            case 9:
                fn.a u010 = fragment.u0();
                fn.a.T(u010, u010.f14020e.s(), u010.f14016a.getString(R.string.text_see_all_submited_review), false, null, null, 492);
                break;
            case 10:
                fragment.v0().f30857z.c(o1.f1589a);
                break;
            case 11:
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Bundle bundle = new Bundle();
                h0 t7 = fragment.t();
                if (t7 == null) {
                    t7 = null;
                }
                if (t7 != null) {
                    a1 A = fragment.A();
                    bundle.putInt("title", R.string.text_withdraw_from_app_membership);
                    String message = fragment.g0().getString(R.string.text_explanation_withdraw_from_app_membership);
                    Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    Intrinsics.checkNotNullParameter(message, "message");
                    bundle.putString("message_string", message);
                    t7.c0("positive_listener", A, new a1.d(new f(fragment), 7));
                    bundle.putInt("positive_label", R.string.text_ok);
                    t7.c0("negative_listener", A, new a1.g(null, 5));
                    bundle.putInt("negative_label", R.string.text_cancel);
                    e9.a aVar4 = new e9.a();
                    aVar4.k0(bundle);
                    aVar4.z0(fragment.t(), "");
                    break;
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
        }
        return Unit.f21786a;
    }
}
