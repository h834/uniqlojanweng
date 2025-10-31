package com.uniqlo.ja.catalogue.view.widget;

import a0.f;
import am.e;
import an.k1;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import fs.b;
import h1.g;
import h1.v;
import ij.aw;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.i;
import lj.k;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import wl.a0;
import xl.g0;

/* compiled from: PriceView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PriceView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final aw f11123a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k1 f11124b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PriceView.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        @NotNull
        public static final C0148a Companion;

        @NotNull
        private final String currency;
        private final int formatRes;
        private final Locale locale;
        public static final a CURRENCY_KRW = new a("CURRENCY_KRW", 0, "KRW", R.string.currency_format_krw, null);
        public static final a CURRENCY_CAD = new a("CURRENCY_CAD", 1, "CAD", R.string.currency_format_cad, null);
        public static final a CURRENCY_JPY = new a("CURRENCY_JPY", 2, "JPY", R.string.currency_format_jpy, null);
        public static final a CURRENCY_AUD = new a("CURRENCY_AUD", 3, "AUD", R.string.currency_format_aud, null);
        public static final a CURRENCY_CNY = new a("CURRENCY_CNY", 4, "CNY", R.string.currency_format_cny, null);
        public static final a CURRENCY_EUR = new a("CURRENCY_EUR", 5, "EUR", R.string.currency_format_eur, null);
        public static final a CURRENCY_HKD = new a("CURRENCY_HKD", 6, "HKD", R.string.currency_format_hkd, null);
        public static final a CURRENCY_IDR = new a("CURRENCY_IDR", 7, "IDR", R.string.currency_format_idr, new Locale("in", "id"));
        public static final a CURRENCY_MYR = new a("CURRENCY_MYR", 8, "MYR", R.string.currency_format_myr, null);
        public static final a CURRENCY_PHP = new a("CURRENCY_PHP", 9, "PHP", R.string.currency_format_php, null);
        public static final a CURRENCY_RUB = new a("CURRENCY_RUB", 10, "RUB", R.string.currency_format_rub, null);
        public static final a CURRENCY_SGD = new a("CURRENCY_SGD", 11, "SGD", R.string.currency_format_sgd, null);
        public static final a CURRENCY_TWD = new a("CURRENCY_TWD", 12, "TWD", R.string.currency_format_twd, null);
        public static final a CURRENCY_THB = new a("CURRENCY_THB", 13, "THB", R.string.currency_format_thb, null);
        public static final a CURRENCY_GBP = new a("CURRENCY_GBP", 14, "GBP", R.string.currency_format_gbp, null);
        public static final a CURRENCY_USD = new a("CURRENCY_USD", 15, "USD", R.string.currency_format_usd, null);
        public static final a CURRENCY_CHF = new a("CURRENCY_CHF", 16, "CHF", R.string.currency_format_chf, null);
        public static final a CURRENCY_AED = new a("CURRENCY_AED", 17, "AED", R.string.currency_format_aed, null);
        public static final a CURRENCY_INR = new a("CURRENCY_INR", 18, "INR", R.string.currency_format_inr, null);
        public static final a CURRENCY_VND = new a("CURRENCY_VND", 19, "VND", R.string.currency_format_vnd, new Locale("vi", "vn"));

        /* compiled from: PriceView.kt */
        /* renamed from: com.uniqlo.ja.catalogue.view.widget.PriceView$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0148a {
            @NotNull
            public static String a(@NotNull String title, @NotNull Resources resources, float f10) {
                a aVar;
                e.EnumC0019e enumC0019e;
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(resources, "resources");
                if (Intrinsics.a(title, a.CURRENCY_THB.getCurrency())) {
                    if (Intrinsics.a(Locale.getDefault().getLanguage(), "th")) {
                        enumC0019e = e.EnumC0019e.TH_TH;
                    } else {
                        enumC0019e = e.EnumC0019e.TH;
                    }
                    return f.n(new Object[]{Float.valueOf(f10)}, 1, enumC0019e.getValue(), "format(...)");
                }
                if (Intrinsics.a(title, a.CURRENCY_CAD.getCurrency()) && Intrinsics.a(Locale.getDefault().getLanguage(), "en")) {
                    return f.n(new Object[]{Float.valueOf(f10)}, 1, e.EnumC0019e.CA.getValue(), "format(...)");
                }
                a[] values = a.values();
                int length = values.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        aVar = values[i10];
                        if (Intrinsics.a(aVar.getCurrency(), title)) {
                            break;
                        }
                        i10++;
                    } else {
                        aVar = null;
                        break;
                    }
                }
                if (aVar == null) {
                    return String.valueOf(f10);
                }
                Locale locale = aVar.getLocale();
                if (locale != null) {
                    String string = resources.getString(aVar.getFormatRes());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String format = String.format(locale, string, Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    if (format != null) {
                        return format;
                    }
                }
                String string2 = resources.getString(aVar.getFormatRes(), Float.valueOf(f10));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{CURRENCY_KRW, CURRENCY_CAD, CURRENCY_JPY, CURRENCY_AUD, CURRENCY_CNY, CURRENCY_EUR, CURRENCY_HKD, CURRENCY_IDR, CURRENCY_MYR, CURRENCY_PHP, CURRENCY_RUB, CURRENCY_SGD, CURRENCY_TWD, CURRENCY_THB, CURRENCY_GBP, CURRENCY_USD, CURRENCY_CHF, CURRENCY_AED, CURRENCY_INR, CURRENCY_VND};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = b.a($values);
            Companion = new C0148a();
        }

        private a(String str, int i10, String str2, int i11, Locale locale) {
            this.currency = str2;
            this.formatRes = i11;
            this.locale = locale;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        @NotNull
        public final String getCurrency() {
            return this.currency;
        }

        public final int getFormatRes() {
            return this.formatRes;
        }

        public final Locale getLocale() {
            return this.locale;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Integer valueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            LayoutInflater.from(context).inflate(R.layout.view_price, (ViewGroup) this, true);
        } else {
            LayoutInflater from = LayoutInflater.from(context);
            int i10 = aw.H;
            DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
            aw awVar = (aw) v.Y(from, R.layout.view_price, this, true, null);
            Intrinsics.checkNotNullExpressionValue(awVar, "inflate(...)");
            this.f11123a = awVar;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.Y, 0, 0);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                int integer = obtainStyledAttributes.getInteger(1, 1);
                int integer2 = obtainStyledAttributes.getInteger(0, 2);
                obtainStyledAttributes.recycle();
                setTextSize(integer);
                if (integer2 != 0) {
                    if (integer2 != 1) {
                        if (integer2 != 2) {
                            if (integer2 != 5) {
                                valueOf = null;
                            } else {
                                valueOf = Integer.valueOf(R.style.Price5);
                            }
                        } else {
                            valueOf = Integer.valueOf(R.style.Price3);
                        }
                    } else {
                        valueOf = Integer.valueOf(R.style.Price2);
                    }
                } else {
                    valueOf = Integer.valueOf(R.style.Price1);
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    if (awVar != null) {
                        TextView dualPriceText = awVar.C;
                        Intrinsics.checkNotNullExpressionValue(dualPriceText, "dualPriceText");
                        i.i(dualPriceText, intValue);
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
            } catch (Throwable th2) {
                obtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f11124b = new k1();
    }

    public static final void a(@NotNull PriceView priceView, Integer num) {
        Intrinsics.checkNotNullParameter(priceView, "priceView");
        priceView.setDualPriceColor(num);
    }

    public static /* synthetic */ void d(PriceView priceView, float f10, String str, Float f11, String str2, Boolean bool, boolean z10, int i10) {
        Float f12;
        String str3;
        Boolean bool2;
        if ((i10 & 4) != 0) {
            f12 = null;
        } else {
            f12 = f11;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i10 & 64) != 0) {
            bool2 = Boolean.TRUE;
        } else {
            bool2 = bool;
        }
        priceView.c(f10, str, f12, str3, false, false, bool2, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bd, code lost:
    
        if (r10 != false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull PriceView priceView, Integer num, List<g0> list, Boolean bool) {
        int i10;
        int color;
        g0 g0Var;
        boolean z10;
        boolean z11;
        Object obj;
        Intrinsics.checkNotNullParameter(priceView, "priceView");
        Context context = priceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        k1 k1Var = priceView.f11124b;
        k1Var.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null) {
            num.intValue();
            color = num.intValue();
        } else {
            if (!Intrinsics.a(bool, Boolean.TRUE)) {
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((g0) obj).a()) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    g0Var = (g0) obj;
                } else {
                    g0Var = null;
                }
                if (g0Var != null) {
                    List<g0> list2 = list;
                    boolean z12 = list2 instanceof Collection;
                    boolean z13 = true;
                    if (!z12 || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.a(((g0) it2.next()).f35883b, a0.MULTI_BUY.getValue())) {
                                z10 = true;
                                break;
                            }
                        }
                    }
                    z10 = false;
                    if (z10) {
                        if (!z12 || !list2.isEmpty()) {
                            Iterator<T> it3 = list2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                g0 g0Var2 = (g0) it3.next();
                                if (!Intrinsics.a(g0Var2.f35883b, a0.MULTI_BUY.getValue()) && g0Var2.a()) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    z13 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                i10 = R.color.primary_black;
                color = j0.a.getColor(context, i10);
            }
            i10 = R.color.primary_red;
            color = j0.a.getColor(context, i10);
        }
        k1Var.f1577g = color;
        aw awVar = priceView.f11123a;
        if (awVar != null) {
            awVar.n0(k1Var);
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }

    public static final void g(@NotNull PriceView priceView, Float f10, String str, boolean z10, Boolean bool, Float f11, String str2, boolean z11, boolean z12) {
        float f12;
        String str3;
        Intrinsics.checkNotNullParameter(priceView, "priceView");
        if (f10 != null) {
            f12 = f10.floatValue();
        } else {
            f12 = 0.0f;
        }
        float f13 = f12;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        priceView.c(f13, str3, f11, str2, z11, z10, bool, z12);
    }

    private final void setTextSize(int i10) {
        aw awVar = this.f11123a;
        switch (i10) {
            case 0:
                if (awVar != null) {
                    TextView priceText = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText, "priceText");
                    i.i(priceText, R.style.Price1);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 1:
                if (awVar != null) {
                    TextView priceText2 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText2, "priceText");
                    i.i(priceText2, R.style.Price2);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 2:
                if (awVar != null) {
                    TextView priceText3 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText3, "priceText");
                    i.i(priceText3, R.style.Price3);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 3:
                if (awVar != null) {
                    TextView priceText4 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText4, "priceText");
                    i.i(priceText4, R.style.PriceMediaBanner);
                    if (awVar != null) {
                        awVar.F.setMaxLines(1);
                        if (awVar != null) {
                            awVar.F.setEllipsize(TextUtils.TruncateAt.END);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            case 4:
                if (awVar != null) {
                    TextView priceText5 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText5, "priceText");
                    i.i(priceText5, R.style.PriceMediaBannerSeparate);
                    if (awVar != null) {
                        awVar.F.setMaxLines(1);
                        if (awVar != null) {
                            awVar.F.setEllipsize(TextUtils.TruncateAt.END);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            case 5:
                if (awVar != null) {
                    TextView priceText6 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText6, "priceText");
                    i.i(priceText6, R.style.Price5);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 6:
                if (awVar != null) {
                    TextView priceText7 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText7, "priceText");
                    i.i(priceText7, R.style.alterationPrice);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 7:
                if (awVar != null) {
                    TextView priceText8 = awVar.F;
                    Intrinsics.checkNotNullExpressionValue(priceText8, "priceText");
                    i.i(priceText8, R.style.alterationPriceCart);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            default:
                return;
        }
    }

    public final void b() {
        c cVar = new c();
        aw awVar = this.f11123a;
        if (awVar != null) {
            ConstraintLayout constraintLayout = awVar.D;
            cVar.c(constraintLayout);
            TextView textView = awVar.F;
            cVar.d(textView.getId(), 6, constraintLayout.getId(), 6);
            cVar.d(textView.getId(), 3, constraintLayout.getId(), 3);
            TextView dualPriceText = awVar.C;
            cVar.d(dualPriceText.getId(), 6, textView.getId(), 7);
            cVar.d(dualPriceText.getId(), 4, textView.getId(), 4);
            cVar.d(dualPriceText.getId(), 5, textView.getId(), 5);
            cVar.d(awVar.E.getId(), 6, dualPriceText.getId(), 7);
            cVar.a(constraintLayout);
            Intrinsics.checkNotNullExpressionValue(dualPriceText, "dualPriceText");
            lj.b.q(dualPriceText, k.b(10));
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void c(float f10, @NotNull String currency, Float f11, String str, boolean z10, boolean z11, Boolean bool, boolean z12) {
        boolean z13;
        Intrinsics.checkNotNullParameter(currency, "currency");
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        k1 k1Var = this.f11124b;
        k1Var.getClass();
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(currency, "currency");
        boolean z14 = false;
        if (f10 <= 0.0f && !z11) {
            k1Var.f1571a = "";
            k1Var.f1573c = false;
            k1Var.f1572b = false;
            k1Var.f1576f = false;
        } else {
            if (bool != null) {
                z13 = bool.booleanValue();
            } else {
                z13 = false;
            }
            k1Var.f1573c = z13;
            a.Companion.getClass();
            k1Var.f1571a = a.C0148a.a(currency, resources, f10);
            k1Var.f1572b = true;
            k1Var.f1574d = z12;
            if (f11 != null && f11.floatValue() > 0.0f && o0.f(str)) {
                Intrinsics.c(str);
                k1Var.f1575e = f.i("<strike>", a.C0148a.a(str, resources, f11.floatValue()), "</strike>");
                z14 = true;
            }
            k1Var.f1576f = z14;
            if (z10) {
                String h = f.h(resources.getString(R.string.text_mrp), " ");
                if (k1Var.f1576f) {
                    k1Var.f1575e = f.h(h, k1Var.f1575e);
                } else {
                    k1Var.f1571a = f.h(h, k1Var.f1571a);
                }
            }
        }
        aw awVar = this.f11123a;
        if (awVar != null) {
            awVar.n0(k1Var);
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str, String str2) {
        boolean z10;
        aw awVar;
        k1 k1Var = this.f11124b;
        boolean z11 = true;
        if (str != null) {
            k1Var.getClass();
            if (str.length() != 0) {
                z10 = false;
                if (!z10) {
                    k1Var.f1571a = "";
                    k1Var.f1573c = false;
                    k1Var.f1572b = false;
                    if (str2 != null && str2.length() != 0) {
                        z11 = false;
                    }
                    if (z11) {
                        k1Var.f1576f = false;
                    }
                } else {
                    k1Var.f1573c = false;
                    k1Var.f1571a = str;
                    k1Var.f1572b = true;
                    if (o0.f(str2)) {
                        k1Var.f1575e = f.i("<strike>", str2, "</strike>");
                        k1Var.f1576f = true;
                    }
                }
                awVar = this.f11123a;
                if (awVar == null) {
                    awVar.n0(k1Var);
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
        }
        z10 = true;
        if (!z10) {
        }
        awVar = this.f11123a;
        if (awVar == null) {
        }
    }

    public final void setDualPriceColor(Integer num) {
        int i10;
        k1 k1Var = this.f11124b;
        if (num != null) {
            k1Var.getClass();
            i10 = num.intValue();
        } else {
            i10 = R.color.primary_black;
        }
        k1Var.h = i10;
        aw awVar = this.f11123a;
        if (awVar != null) {
            awVar.n0(k1Var);
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }
}
