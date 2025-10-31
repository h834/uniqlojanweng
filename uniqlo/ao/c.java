package ao;

import an.a0;
import an.c2;
import an.x1;
import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import rl.s;
import zr.z;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public final class c extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6103a;

    @Override // ao.j
    public final i a(rl.l model, Context context, a0 featureFlagsConfiguration) {
        boolean z10 = true;
        switch (this.f6103a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string = context.getString(R.string.text_app_order_status_order_complete_cvs_pick_up);
                String str = model.h;
                String k10 = j.k(model.f29947i, model.f29948j, context);
                String i10 = j.i(context, model.f29957s, model.f29956r);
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
                return new h(k10, i10, str, n10, m4, string, h, false, a10, c10, b9, p10, g4, false, 8320);
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string2 = context.getString(R.string.text_app_order_status_preparing_order_store_pick_up_order_pick);
                String str3 = model.h;
                String k11 = j.k(model.f29947i, model.f29948j, context);
                String i11 = j.i(context, model.f29955q, model.f29956r);
                String n11 = j.n(model.f29952n, context);
                String m7 = j.m(model.f29953o, model.f29954p, context);
                String str4 = model.f29959v;
                String h10 = j.h(str4, featureFlagsConfiguration);
                boolean z11 = !featureFlagsConfiguration.S();
                boolean a11 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c11 = j.c(model, featureFlagsConfiguration);
                int b10 = j.b(model, featureFlagsConfiguration);
                boolean p11 = j.p(model, featureFlagsConfiguration);
                String g10 = j.g(str4, featureFlagsConfiguration);
                Intrinsics.c(string2);
                return new h(k11, i11, str3, n11, m7, string2, h10, z11, a11, c11, b10, p11, g10, false, 8192);
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string3 = context.getString(R.string.text_app_order_status_arrival_at_store_store_pick_up);
                String str5 = model.h;
                String j10 = j.j(model.f29948j, context);
                String i12 = j.i(context, model.f29955q, model.f29956r);
                String n12 = j.n(model.f29952n, context);
                String m10 = j.m(model.f29953o, model.f29954p, context);
                String str6 = model.f29959v;
                String h11 = j.h(str6, featureFlagsConfiguration);
                boolean a12 = Intrinsics.a(model.f29950l, Boolean.TRUE);
                l c12 = j.c(model, featureFlagsConfiguration);
                int b11 = j.b(model, featureFlagsConfiguration);
                boolean p12 = j.p(model, featureFlagsConfiguration);
                String g11 = j.g(str6, featureFlagsConfiguration);
                if (!(featureFlagsConfiguration instanceof x1) && !(featureFlagsConfiguration instanceof c2)) {
                    z10 = false;
                }
                Intrinsics.c(string3);
                return new h(j10, i12, str5, n12, m10, string3, h11, false, a12, c12, b11, p12, g11, z10, 128);
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                String string4 = context.getString(R.string.text_app_order_status_pick_up_completed_store_pick_up_order_pick);
                String str7 = model.h;
                String k12 = j.k(model.f29947i, model.f29948j, context);
                String i13 = j.i(context, model.f29955q, model.f29956r);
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
                return new h(k12, i13, str7, n13, m11, string4, h12, false, a13, c13, b12, p13, g12, false, 8320);
        }
    }

    @Override // ao.j
    public final boolean q(rl.l model) {
        switch (this.f6103a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.ORDER_CONFIRMATION && model.f29943d == rl.f.CVS && (model.f29944e || z.p(zr.p.e(rl.g.COD, rl.g.PAY_LATER), model.f29945f))) {
                    return true;
                }
                return false;
            case 1:
                Intrinsics.checkNotNullParameter(model, "model");
                if (zr.p.e(rl.h.SHIPMENT_ORDER, rl.h.SHIPMENT_ORDER_WAIT, rl.h.SHIPMENT_PENDING).contains(model.f29941b) && model.f29942c == s.NONE && model.f29943d == rl.f.STORE) {
                    return true;
                }
                return false;
            case 2:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.SHIPMENT_CONFIRMED && model.f29942c == s.RECEIVABLE && model.f29943d == rl.f.STORE && model.f29946g == null) {
                    return true;
                }
                return false;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f29941b == rl.h.DELIVERY_COMPLETED && model.f29942c == s.RECEIVED_COMPLETE && model.f29943d == rl.f.STORE) {
                    return true;
                }
                return false;
        }
    }
}
