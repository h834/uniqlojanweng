package ao;

import ag.x;
import an.a0;
import an.j1;
import an.s1;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.stetho.websocket.CloseCodes;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import lj.p0;
import org.jetbrains.annotations.NotNull;
import q8.a1;
import rl.s;
import rl.u;

/* compiled from: OrderStatusDisplayItemMapper.kt */
/* loaded from: classes2.dex */
public abstract class j {

    /* compiled from: OrderStatusDisplayItemMapper.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6126a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f6127b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f6128c;

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f6129d;

        static {
            int[] iArr = new int[rl.f.values().length];
            try {
                iArr[rl.f.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rl.f.MAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rl.f.CVS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rl.f.STORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[rl.f.EU_PUDO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f6126a = iArr;
            int[] iArr2 = new int[rl.b.values().length];
            try {
                iArr2[rl.b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[rl.b.DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[rl.b.DATETIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[rl.b.TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f6127b = iArr2;
            int[] iArr3 = new int[u.values().length];
            try {
                iArr3[u.FRONT_DOOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[u.DELIVERY_BOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[u.BICYCLE_BASKET.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[u.METER_BOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[u.GARAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[u.STORAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[u.RECEPTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            f6128c = iArr3;
            int[] iArr4 = new int[rl.g.values().length];
            try {
                iArr4[rl.g.D_PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[rl.g.PAYPAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            f6129d = iArr4;
        }
    }

    public static int b(@NotNull rl.l model, @NotNull a0 featureFlagsConfiguration) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        l c10 = c(model, featureFlagsConfiguration);
        rl.h hVar = rl.h.PROVISIONAL_ORDER;
        rl.h hVar2 = model.f29941b;
        if (hVar2 == hVar || hVar2 == rl.h.PROVISIONAL_ORDER_CANCEL || hVar2 == rl.h.ORDER_ACCEPTANCE || hVar2 == rl.h.ORDER_PENDING || hVar2 == rl.h.ORDER_CONFIRMATION) {
            return 1;
        }
        if (hVar2 == rl.h.SHIPMENT_PENDING) {
            if (c10 != l.PICKUP) {
                return 1;
            }
            return 2;
        }
        if (hVar2 == rl.h.SHIPMENT_ORDER_WAIT || hVar2 == rl.h.SHIPMENT_ORDERED) {
            return 2;
        }
        rl.h hVar3 = rl.h.SHIPMENT_CONFIRMED;
        s sVar = model.f29942c;
        if (hVar2 == hVar3 && sVar == s.NONE) {
            if (c10 == l.PICKUP) {
                return 2;
            }
            return 3;
        }
        if (hVar2 == hVar3 && sVar == s.ARRIVE_WAIT) {
            if (c10 == l.PICKUP) {
                return 2;
            }
            return -1;
        }
        if (hVar2 == hVar3 && sVar == s.RECEIVABLE) {
            if (c10 == l.PICKUP) {
                return 3;
            }
            return -1;
        }
        if (hVar2 == hVar3 && sVar == s.PARTLY_RECEIVED_COMPLETE) {
            if (c10 == l.PICKUP) {
                return 3;
            }
            return -1;
        }
        rl.h hVar4 = rl.h.DELIVERY_COMPLETED;
        if (hVar2 == hVar4 && sVar == s.NONE) {
            if (c10 != l.SHIP) {
                return -1;
            }
            return 4;
        }
        if (hVar2 == hVar4 && sVar == s.RECEIVED_COMPLETE) {
            if (c10 != l.PICKUP) {
                return -1;
            }
            return 4;
        }
        return 0;
    }

    public static l c(@NotNull rl.l model, @NotNull a0 featureFlagsConfiguration) {
        int i10;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        rl.f fVar = model.f29943d;
        if (fVar == null) {
            i10 = -1;
        } else {
            i10 = a.f6126a[fVar.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 4 && i10 != 5) {
                    return null;
                }
                return l.PICKUP;
            }
            return l.SHIP;
        }
        if (featureFlagsConfiguration.B()) {
            return l.SHIP;
        }
        return l.SHIP_US;
    }

    public static String d(long j10, Context context) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getString(R.string.text_app_date_format), lj.i.b(context));
        simpleDateFormat.setTimeZone(p0.a());
        String format = simpleDateFormat.format(new Date(j10 * CloseCodes.NORMAL_CLOSURE));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @NotNull
    public static String e(Long l10, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l10 != null) {
            l10.longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getString(R.string.text_app_date_time_format), lj.i.b(context));
            simpleDateFormat.setTimeZone(p0.a());
            String format = simpleDateFormat.format(Long.valueOf(l10.longValue() * CloseCodes.NORMAL_CLOSURE));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        return "";
    }

    @NotNull
    public static String f(Long l10, Long l11, rl.b bVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l10 != null && l11 != null && bVar != null) {
            int i10 = a.f6127b[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            long longValue = l10.longValue();
                            long longValue2 = l11.longValue();
                            String l12 = l(longValue, context);
                            String l13 = l(longValue2, context);
                            return x.h(context.getString(R.string.text_deliverydate), ": ", context.getString(R.string.text_delivery_planning_time_and_date_range, d(longValue, context), l12, l13));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return x.h(context.getString(R.string.text_deliverydate), ": ", context.getString(R.string.text_delivery_planning_date, l(l11.longValue(), context), e(l10, context)));
                }
                return x.h(context.getString(R.string.text_deliverydate), ": ", d(l10.longValue(), context));
            }
            return k(l10, l11, context);
        }
        return "";
    }

    @NotNull
    public static String g(@NotNull String orderNum, @NotNull a0 featureFlagsConfiguration) {
        Intrinsics.checkNotNullParameter(orderNum, "orderNum");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        return a0.f.n(new Object[]{orderNum}, 1, featureFlagsConfiguration.i0(), "format(...)");
    }

    @NotNull
    public static String h(@NotNull String orderNum, @NotNull a0 featureFlagsConfiguration) {
        Intrinsics.checkNotNullParameter(orderNum, "orderNum");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        return a0.f.n(new Object[]{orderNum}, 1, featureFlagsConfiguration.j0(), "format(...)");
    }

    @NotNull
    public static String i(@NotNull Context context, String str, String str2) {
        boolean z10;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z11 = false;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            q.Companion.getClass();
            q qVar = q.LAWSON;
            if (Intrinsics.a(str2, qVar.getLocation())) {
                num = Integer.valueOf(qVar.getResourceId());
            } else {
                q qVar2 = q.FAMILYMART;
                if (Intrinsics.a(str2, qVar2.getLocation())) {
                    num = Integer.valueOf(qVar2.getResourceId());
                } else {
                    q qVar3 = q.SEVENELEVEN;
                    if (Intrinsics.a(str2, qVar3.getLocation())) {
                        num = Integer.valueOf(qVar3.getResourceId());
                    } else {
                        num = null;
                    }
                }
            }
            if (num == null) {
                str = str2;
            } else {
                str = context.getString(num.intValue());
            }
        }
        if (str == null || str.length() == 0) {
            z11 = true;
        }
        if (z11) {
            return "";
        }
        return x.h(context.getString(R.string.text_pickup_store), ": ", str);
    }

    @NotNull
    public static String j(Long l10, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l10 == null) {
            return "";
        }
        return x.h(context.getString(R.string.text_app_pickup_due_date), ": ", d(l10.longValue(), context));
    }

    @NotNull
    public static String k(Long l10, Long l11, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l10 != null && l11 != null) {
            return x.h(context.getString(R.string.text_deliverydate), ": ", context.getString(R.string.text_delivery_planning_date, d(l11.longValue(), context), d(l10.longValue(), context)));
        }
        return "";
    }

    public static String l(long j10, Context context) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("KK:mm", lj.i.b(context));
        simpleDateFormat.setTimeZone(p0.a());
        String format = simpleDateFormat.format(new Date(j10 * CloseCodes.NORMAL_CLOSURE));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @NotNull
    public static String m(double d5, @NotNull String currencyCode, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.text_app_order_total);
        PriceView.a.C0148a c0148a = PriceView.a.Companion;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c0148a.getClass();
        return x.h(string, ": ", PriceView.a.C0148a.a(currencyCode, resources, (float) d5));
    }

    @NotNull
    public static String n(Integer num, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (num == null) {
            return "";
        }
        return context.getString(R.string.text_app_order_quantity) + ": " + num;
    }

    @NotNull
    public static String o(u uVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (uVar == null) {
            return "";
        }
        a1 a1Var = ac.g.f451b;
        if (a1Var != null) {
            if (l0.a(a1Var) != s1.JP) {
                return "";
            }
            String string = context.getString(R.string.text_app_unattended_delivery_location);
            switch (a.f6128c[uVar.ordinal()]) {
                case 1:
                    str = context.getString(R.string.text_unattended_delivery_location_front_door);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 2:
                    str = context.getString(R.string.text_unattended_delivery_location_delivery_box);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 3:
                    str = context.getString(R.string.text_unattended_delivery_location_bicycle_basket);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 4:
                    str = context.getString(R.string.text_unattended_delivery_location_meter_box);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 5:
                    str = context.getString(R.string.text_unattended_delivery_location_garage);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 6:
                    str = context.getString(R.string.text_unattended_delivery_location_storage);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 7:
                    str = context.getString(R.string.text_unattended_delivery_location_reception);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
            }
            return x.h(string, ": ", str);
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }

    public static boolean p(@NotNull rl.l model, @NotNull a0 featureFlagsConfiguration) {
        boolean z10;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        boolean z11 = !(featureFlagsConfiguration instanceof j1);
        Boolean bool = model.f29962y;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = false;
        }
        if (z11 && z10) {
            return true;
        }
        return false;
    }

    @NotNull
    public abstract i a(@NotNull rl.l lVar, @NotNull Context context, @NotNull a0 a0Var);

    public abstract boolean q(@NotNull rl.l lVar);
}
