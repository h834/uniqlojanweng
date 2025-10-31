package ao;

import an.a0;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import rl.s;
import zr.z;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public final class e extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6105a;

    @Override // ao.j
    public final i a(rl.l model, Context context, a0 featureFlagsConfiguration) {
        String str;
        switch (this.f6105a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                if (model.u != null) {
                    str = context.getString(R.string.text_app_order_status_waiting_for_payment_pay_in_store, j.e(model.f29958t, context), model.u);
                } else {
                    str = "";
                }
                String str2 = str;
                String str3 = model.h;
                String string = context.getString(R.string.text_app_order_status_waiting_for_payment);
                String n10 = j.n(model.f29952n, context);
                String m4 = j.m(model.f29953o, model.f29954p, context);
                String str4 = model.f29959v;
                String h = j.h(str4, featureFlagsConfiguration);
                boolean p10 = j.p(model, featureFlagsConfiguration);
                String g4 = j.g(str4, featureFlagsConfiguration);
                Intrinsics.c(string);
                Intrinsics.c(str2);
                return new h(string, null, str3, n10, m4, str2, h, false, false, null, 0, p10, g4, false, 9858);
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string2 = context.getString(R.string.text_app_order_status_shipment_confirmed_ship_to_address);
                String str5 = model.h;
                String f10 = j.f(model.f29947i, model.f29948j, model.f29949k, context);
                String o10 = j.o(model.f29951m, context);
                String n11 = j.n(model.f29952n, context);
                String m7 = j.m(model.f29953o, model.f29954p, context);
                String str6 = model.f29959v;
                String h10 = j.h(str6, featureFlagsConfiguration);
                boolean a10 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c10 = j.c(model, featureFlagsConfiguration);
                int b9 = j.b(model, featureFlagsConfiguration);
                boolean p11 = j.p(model, featureFlagsConfiguration);
                String g10 = j.g(str6, featureFlagsConfiguration);
                Intrinsics.c(string2);
                return new h(f10, o10, str5, n11, m7, string2, h10, false, a10, c10, b9, p11, g10, false, 8320);
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string3 = context.getString(R.string.text_app_order_status_arrival_at_store_lawson);
                String str7 = model.h;
                String j10 = j.j(model.f29948j, context);
                String i10 = j.i(context, model.f29957s, model.f29956r);
                String n12 = j.n(model.f29952n, context);
                String m10 = j.m(model.f29953o, model.f29954p, context);
                String str8 = model.f29959v;
                String h11 = j.h(str8, featureFlagsConfiguration);
                boolean a11 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c11 = j.c(model, featureFlagsConfiguration);
                int b10 = j.b(model, featureFlagsConfiguration);
                boolean p12 = j.p(model, featureFlagsConfiguration);
                String g11 = j.g(str8, featureFlagsConfiguration);
                Intrinsics.c(string3);
                return new h(j10, i10, str7, n12, m10, string3, h11, false, a11, c11, b10, p12, g11, false, 8320);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string4 = context.getString(R.string.text_app_order_status_order_cancel);
                String str9 = model.h;
                String string5 = context.getString(R.string.text_order_status_canceled);
                String n13 = j.n(model.f29952n, context);
                String m11 = j.m(model.f29953o, model.f29954p, context);
                String str10 = model.f29959v;
                String h12 = j.h(str10, featureFlagsConfiguration);
                boolean p13 = j.p(model, featureFlagsConfiguration);
                String g12 = j.g(str10, featureFlagsConfiguration);
                Intrinsics.c(string5);
                Intrinsics.c(string4);
                return new h(string5, null, str9, n13, m11, string4, h12, false, false, null, 0, p13, g12, false, 9858);
        }
    }

    @Override // ao.j
    public final boolean q(rl.l model) {
        switch (this.f6105a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_ORDER_WAIT && model.f29945f == rl.g.PAY_AT_STORE && !model.f29944e) {
                    return true;
                }
                return false;
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && z.p(zr.p.e(rl.f.HOME, rl.f.MAIL), model.f29943d)) {
                    return true;
                }
                return false;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && model.f29942c == s.RECEIVABLE && model.f29943d == rl.f.CVS && model.f29946g == rl.e.LAWSON) {
                    return true;
                }
                return false;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.ORDER_CANCEL) {
                    return true;
                }
                return false;
        }
    }
}
