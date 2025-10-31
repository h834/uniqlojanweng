package ao;

import an.a0;
import android.content.Context;
import ao.j;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import rl.s;
import zr.z;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public final class d extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6104a;

    @Override // ao.j
    public final i a(rl.l model, Context context, a0 featureFlagsConfiguration) {
        int i10;
        String string;
        switch (this.f6104a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                Object[] objArr = new Object[2];
                rl.g gVar = model.f29945f;
                Intrinsics.checkNotNullParameter(context, "context");
                if (gVar == null) {
                    i10 = -1;
                } else {
                    i10 = j.a.f6129d[gVar.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        string = "";
                    } else {
                        string = context.getString(R.string.text_paypay);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    string = context.getString(R.string.text_d_pay);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                objArr[0] = string;
                objArr[1] = j.e(model.f29958t, context);
                String string2 = context.getString(R.string.text_app_order_status_waiting_for_post_payment, objArr);
                String str = model.h;
                String n10 = j.n(model.f29952n, context);
                String m4 = j.m(model.f29953o, model.f29954p, context);
                String str2 = model.f29959v;
                String h = j.h(str2, featureFlagsConfiguration);
                boolean p10 = j.p(model, featureFlagsConfiguration);
                String g4 = j.g(str2, featureFlagsConfiguration);
                Intrinsics.c(string2);
                return new h("", null, str, n10, m4, string2, h, false, false, null, 0, p10, g4, false, 9858);
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string3 = context.getString(R.string.text_app_order_status_preparing_order_cvs_pick_up);
                String str3 = model.h;
                String k10 = j.k(model.f29947i, model.f29948j, context);
                String i11 = j.i(context, model.f29957s, model.f29956r);
                String n11 = j.n(model.f29952n, context);
                String m7 = j.m(model.f29953o, model.f29954p, context);
                String str4 = model.f29959v;
                String h10 = j.h(str4, featureFlagsConfiguration);
                boolean a10 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c10 = j.c(model, featureFlagsConfiguration);
                int b9 = j.b(model, featureFlagsConfiguration);
                boolean p11 = j.p(model, featureFlagsConfiguration);
                String g10 = j.g(str4, featureFlagsConfiguration);
                Intrinsics.c(string3);
                return new h(k10, i11, str3, n11, m7, string3, h10, false, a10, c10, b9, p11, g10, false, 8320);
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string4 = context.getString(R.string.text_app_order_status_arrival_at_store_sej);
                String str5 = model.h;
                String j10 = j.j(model.f29948j, context);
                String i12 = j.i(context, model.f29957s, model.f29956r);
                String n12 = j.n(model.f29952n, context);
                String m10 = j.m(model.f29953o, model.f29954p, context);
                String str6 = model.f29959v;
                String h11 = j.h(str6, featureFlagsConfiguration);
                boolean a11 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c11 = j.c(model, featureFlagsConfiguration);
                int b10 = j.b(model, featureFlagsConfiguration);
                boolean p12 = j.p(model, featureFlagsConfiguration);
                String g11 = j.g(str6, featureFlagsConfiguration);
                Intrinsics.c(string4);
                return new h(j10, i12, str5, n12, m10, string4, h11, false, a11, c11, b10, p12, g11, false, 8320);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string5 = context.getString(R.string.text_app_order_status_pick_up_completed_cvs_pick_up);
                String str7 = model.h;
                String k11 = j.k(model.f29947i, model.f29948j, context);
                String i13 = j.i(context, model.f29957s, model.f29956r);
                String n13 = j.n(model.f29952n, context);
                String m11 = j.m(model.f29953o, model.f29954p, context);
                String str8 = model.f29959v;
                String h12 = j.h(str8, featureFlagsConfiguration);
                boolean a12 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c12 = j.c(model, featureFlagsConfiguration);
                int b11 = j.b(model, featureFlagsConfiguration);
                boolean p13 = j.p(model, featureFlagsConfiguration);
                String g12 = j.g(str8, featureFlagsConfiguration);
                Intrinsics.c(string5);
                return new h(k11, i13, str7, n13, m11, string5, h12, false, a12, c12, b11, p13, g12, false, 8320);
        }
    }

    @Override // ao.j
    public final boolean q(rl.l model) {
        switch (this.f6104a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                if (zr.p.e(rl.h.ORDER_CONFIRMATION, rl.h.SHIPMENT_PENDING).contains(model.f29941b) && z.p(zr.p.e(rl.g.PAYPAY, rl.g.D_PAY), model.f29945f) && !model.f29944e) {
                    return true;
                }
                return false;
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                if (zr.p.e(rl.h.SHIPMENT_ORDERED, rl.h.SHIPMENT_ORDER_WAIT, rl.h.SHIPMENT_PENDING).contains(model.f29941b) && model.f29943d == rl.f.CVS) {
                    return true;
                }
                return false;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && model.f29942c == s.RECEIVABLE && model.f29943d == rl.f.CVS && model.f29946g == rl.e.SEVEN_ELEVEN) {
                    return true;
                }
                return false;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.DELIVERY_COMPLETED && model.f29942c == s.RECEIVED_COMPLETE && model.f29943d == rl.f.CVS) {
                    return true;
                }
                return false;
        }
    }
}
