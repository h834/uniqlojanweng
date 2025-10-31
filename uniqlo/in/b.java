package in;

import com.uniqlo.sg.catalogue.R;
import ho.g;
import in.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppSettingFragment.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function1<uj.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f17106a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        super(1);
        this.f17106a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(uj.a aVar) {
        uj.a aVar2 = aVar;
        Intrinsics.c(aVar2);
        a.C0239a c0239a = a.f17095o0;
        a aVar3 = this.f17106a;
        aVar3.getClass();
        int i10 = a.b.f17105a[aVar2.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            if (aVar3.u0().f32640e.f15069b) {
                                fn.a t02 = aVar3.t0();
                                fn.a.S(t02, t02.f14020e.m(), t02.f14016a.getString(R.string.text_privacy_settings), null, null, null, 124);
                            } else {
                                g.a aVar4 = ho.g.B0;
                                String string = aVar3.g0().getString(R.string.text_app_push_notification_settings_allow_required);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                aVar4.getClass();
                                g.a.a(string, R.string.text_app_push_notification_off, R.string.text_app_push_notification_settings, "dialogTagNotificationsSettings", null).z0(aVar3.t(), "");
                            }
                        }
                    } else {
                        wi.a a10 = aVar3.t0().a();
                        if (a10 != null) {
                            f.f17111l0.getClass();
                            a10.n(new f(), a10.f34271d);
                        }
                    }
                } else {
                    wi.a a11 = aVar3.t0().a();
                    if (a11 != null) {
                        v.f17145m0.getClass();
                        a11.n(new v(), a11.f34271d);
                    }
                }
            } else {
                fn.a.R(aVar3.t0());
            }
        } else {
            aVar3.t0().p();
        }
        return Unit.f21786a;
    }
}
