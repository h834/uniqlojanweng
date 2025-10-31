package ao;

import an.a0;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import rl.s;
import zr.z;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public final class a extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6101a;

    @Override // ao.j
    public final i a(rl.l model, Context context, a0 featureFlagsConfiguration) {
        switch (this.f6101a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string = context.getString(R.string.text_app_order_status_order_complete_ship_to_address);
                String str = model.h;
                String f10 = j.f(model.f29947i, model.f29948j, model.f29949k, context);
                String o10 = j.o(model.f29951m, context);
                String n10 = j.n(model.f29952n, context);
                String m4 = j.m(model.f29953o, model.f29954p, context);
                String str2 = model.f29959v;
                String h = j.h(str2, featureFlagsConfiguration);
                boolean a10 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c10 = j.c(model, featureFlagsConfiguration);
                int b9 = j.b(model, featureFlagsConfiguration);
                boolean p10 = j.p(model, featureFlagsConfiguration);
                String g4 = j.g(str2, featureFlagsConfiguration);
                Intrinsics.c(string);
                return new h(f10, o10, str, n10, m4, string, h, false, a10, c10, b9, p10, g4, false, 8320);
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                return p.f6151a;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string2 = context.getString(R.string.text_app_order_status_shipment_confirmed_store_pick_up_order_pick);
                String str3 = model.h;
                String k10 = j.k(model.f29947i, model.f29948j, context);
                String i10 = j.i(context, model.f29955q, model.f29956r);
                String n11 = j.n(model.f29952n, context);
                String m7 = j.m(model.f29953o, model.f29954p, context);
                String str4 = model.f29959v;
                String h10 = j.h(str4, featureFlagsConfiguration);
                boolean z10 = !featureFlagsConfiguration.S();
                boolean a11 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c11 = j.c(model, featureFlagsConfiguration);
                int b10 = j.b(model, featureFlagsConfiguration);
                boolean p11 = j.p(model, featureFlagsConfiguration);
                String g10 = j.g(str4, featureFlagsConfiguration);
                Intrinsics.c(string2);
                return new h(k10, i10, str3, n11, m7, string2, h10, z10, a11, c11, b10, p11, g10, false, 8192);
            case 3:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string3 = context.getString(R.string.text_app_order_status_arrival_at_store_family_mart);
                String str5 = model.h;
                String j10 = j.j(model.f29948j, context);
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
                return new h(j10, i11, str5, n12, m10, string3, h11, false, a12, c12, b11, p12, g11, false, 8320);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string4 = context.getString(R.string.text_app_order_status_receivable_term_expired);
                String str7 = model.h;
                String i12 = j.i(context, model.f29955q, model.f29956r);
                String string5 = context.getString(R.string.text_order_status_canceled);
                String n13 = j.n(model.f29952n, context);
                String m11 = j.m(model.f29953o, model.f29954p, context);
                String str8 = model.f29959v;
                String h12 = j.h(str8, featureFlagsConfiguration);
                boolean p13 = j.p(model, featureFlagsConfiguration);
                String g12 = j.g(str8, featureFlagsConfiguration);
                Intrinsics.c(string5);
                Intrinsics.c(string4);
                return new h(string5, i12, str7, n13, m11, string4, h12, false, false, null, 0, p13, g12, false, 9856);
        }
    }

    @Override // ao.j
    public final boolean q(rl.l model) {
        switch (this.f6101a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.ORDER_CONFIRMATION && z.p(zr.p.e(rl.f.HOME, rl.f.MAIL), model.f29943d) && (model.f29944e || z.p(zr.p.e(rl.g.COD, rl.g.PAY_LATER), model.f29945f))) {
                    return true;
                }
                return false;
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                return model.f29960w;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                if (zr.p.e(rl.h.SHIPMENT_CONFIRMED, rl.h.SHIPMENT_ORDERED).contains(model.f29941b) && zr.p.e(s.NONE, s.ARRIVE_WAIT).contains(model.f29942c) && model.f29943d == rl.f.STORE) {
                    return true;
                }
                return false;
            case 3:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && model.f29942c == s.RECEIVABLE && model.f29943d == rl.f.CVS && model.f29946g == rl.e.FAMILY_MART) {
                    return true;
                }
                return false;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && zr.p.e(s.RETURNING_ITEM_PICKUP, s.RETURNING_ITEM_COMPLETE, s.PARTLY_RETURNING_ITEM_PICKUP, s.PARTLY_RETURNING_ITEM_COMPLETE).contains(model.f29942c) && z.p(zr.p.e(rl.f.CVS, rl.f.STORE), model.f29943d)) {
                    return true;
                }
                return false;
        }
    }
}
