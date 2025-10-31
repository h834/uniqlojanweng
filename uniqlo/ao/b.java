package ao;

import an.a0;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import rl.s;
import zr.z;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6102a;

    @Override // ao.j
    public final i a(rl.l model, Context context, a0 featureFlagsConfiguration) {
        switch (this.f6102a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string = context.getString(R.string.text_app_order_status_order_complete_store_pick_up);
                String str = model.h;
                String k10 = j.k(model.f29947i, model.f29948j, context);
                String i10 = j.i(context, model.f29955q, model.f29956r);
                String n10 = j.n(model.f29952n, context);
                String m4 = j.m(model.f29953o, model.f29954p, context);
                String str2 = model.f29959v;
                String h = j.h(str2, featureFlagsConfiguration);
                boolean z10 = !featureFlagsConfiguration.S();
                boolean a10 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c10 = j.c(model, featureFlagsConfiguration);
                int b9 = j.b(model, featureFlagsConfiguration);
                boolean p10 = j.p(model, featureFlagsConfiguration);
                String g4 = j.g(str2, featureFlagsConfiguration);
                Intrinsics.c(string);
                return new h(k10, i10, str, n10, m4, string, h, z10, a10, c10, b9, p10, g4, false, 8192);
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string2 = context.getString(R.string.text_app_order_status_preparing_order_ship_to_address);
                String str3 = model.h;
                String f10 = j.f(model.f29947i, model.f29948j, model.f29949k, context);
                String o10 = j.o(model.f29951m, context);
                String n11 = j.n(model.f29952n, context);
                String m7 = j.m(model.f29953o, model.f29954p, context);
                String str4 = model.f29959v;
                String h10 = j.h(str4, featureFlagsConfiguration);
                boolean a11 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c11 = j.c(model, featureFlagsConfiguration);
                int b10 = j.b(model, featureFlagsConfiguration);
                boolean p11 = j.p(model, featureFlagsConfiguration);
                String g10 = j.g(str4, featureFlagsConfiguration);
                Intrinsics.c(string2);
                return new h(f10, o10, str3, n11, m7, string2, h10, false, a11, c11, b10, p11, g10, false, 8320);
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string3 = context.getString(R.string.text_app_order_status_shipment_confirmed_cvs_pick_up);
                String str5 = model.h;
                String k11 = j.k(model.f29947i, model.f29948j, context);
                String i11 = j.i(context, model.f29957s, model.f29956r);
                String n12 = j.n(model.f29952n, context);
                String m10 = j.m(model.f29953o, model.f29954p, context);
                String str6 = model.f29959v;
                String h11 = j.h(str6, featureFlagsConfiguration);
                boolean a12 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c12 = j.c(model, featureFlagsConfiguration);
                int b11 = j.b(model, featureFlagsConfiguration);
                boolean p12 = j.p(model, featureFlagsConfiguration);
                String g11 = j.g(str6, featureFlagsConfiguration);
                Intrinsics.c(string3);
                return new h(k11, i11, str5, n12, m10, string3, h11, false, a12, c12, b11, p12, g11, false, 8320);
            case 3:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string4 = context.getString(R.string.text_app_order_status_delivery_complited_ship_to_address);
                String str7 = model.h;
                String f11 = j.f(model.f29947i, model.f29948j, model.f29949k, context);
                String o11 = j.o(model.f29951m, context);
                String n13 = j.n(model.f29952n, context);
                String m11 = j.m(model.f29953o, model.f29954p, context);
                String str8 = model.f29959v;
                String h12 = j.h(str8, featureFlagsConfiguration);
                boolean a13 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c13 = j.c(model, featureFlagsConfiguration);
                int b12 = j.b(model, featureFlagsConfiguration);
                boolean p13 = j.p(model, featureFlagsConfiguration);
                String g12 = j.g(str8, featureFlagsConfiguration);
                Intrinsics.c(string4);
                return new h(f11, o11, str7, n13, m11, string4, h12, false, a13, c13, b12, p13, g12, false, 8320);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string5 = context.getString(R.string.text_app_order_status_failed_get_order_information);
                String str9 = model.h;
                String str10 = context.getString(R.string.text_orderid) + context.getString(R.string.text_symbol_colon) + " " + model.f29940a;
                String h13 = j.h(model.f29959v, featureFlagsConfiguration);
                Intrinsics.c(string5);
                return new h(str10, "", str9, "", "", string5, h13, false, false, null, 0, false, null, false, 16000);
        }
    }

    @Override // ao.j
    public final boolean q(rl.l model) {
        switch (this.f6102a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b != rl.h.ORDER_CONFIRMATION || model.f29943d != rl.f.STORE) {
                    return false;
                }
                if (!model.f29944e && !z.p(zr.p.e(rl.g.COD, rl.g.PAY_LATER), model.f29945f)) {
                    return false;
                }
                return true;
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                if (!zr.p.e(rl.h.SHIPMENT_ORDERED, rl.h.SHIPMENT_ORDER_WAIT, rl.h.SHIPMENT_PENDING).contains(model.f29941b) || !z.p(zr.p.e(rl.f.HOME, rl.f.MAIL), model.f29943d)) {
                    return false;
                }
                return true;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b != rl.h.SHIPMENT_CONFIRMED || !zr.p.e(s.NONE, s.ARRIVE_WAIT).contains(model.f29942c) || model.f29943d != rl.f.CVS || !z.p(zr.p.e(rl.e.FAMILY_MART, rl.e.LAWSON, rl.e.SEVEN_ELEVEN), model.f29946g)) {
                    return false;
                }
                return true;
            case 3:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b != rl.h.DELIVERY_COMPLETED || !z.p(zr.p.e(rl.f.HOME, rl.f.MAIL), model.f29943d)) {
                    return false;
                }
                return true;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                return true;
        }
    }
}
