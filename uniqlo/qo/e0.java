package qo;

import am.e;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import ij.w2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterColorCell.kt */
/* loaded from: classes2.dex */
public final class e0 extends hp.a<w2> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final e.a f28652d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final h1.n f28653e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final dm.y f28654f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f28655g;

    public e0(@NotNull e.a item, @NotNull h1.n isSelected, @NotNull dm.y viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28652d = item;
        this.f28653e = isSelected;
        this.f28654f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_color_checkbox;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof e0) {
            if (Intrinsics.a(this.f28652d, ((e0) other).f28652d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof e0) && Intrinsics.a(this.f28652d.f1241a, ((e0) other).f28652d.f1241a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(w2 w2Var, int i10) {
        boolean z10;
        boolean z11;
        Context context;
        int i11;
        boolean z12;
        String concat;
        w2 viewBinding = w2Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        e.a aVar = this.f28652d;
        String str = aVar.f1241a;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z13 = true;
        if (lowerCase.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            String valueOf = String.valueOf(lowerCase.charAt(0));
            Intrinsics.d(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb2.append((Object) upperCase);
            String substring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb2.append(substring);
            lowerCase = sb2.toString();
        }
        String filterCode = lowerCase;
        String textColorHex = aVar.f1242b;
        String str2 = aVar.f1243c;
        String name = aVar.f1244d;
        String code = aVar.f1245e;
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(textColorHex, "textColorHex");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        viewBinding.o0(new e.a(filterCode, textColorHex, str2, name, code));
        viewBinding.n0(this.f28653e);
        String str3 = aVar.f1243c;
        Intrinsics.c(str3);
        if (str3.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        View view = viewBinding.f15082e;
        View view2 = viewBinding.C;
        if (z11) {
            if (kotlin.text.n.p(str3, "#")) {
                concat = str3;
            } else {
                concat = "#".concat(str3);
            }
            if (concat.length() == 4) {
                String obj = kotlin.text.r.H(concat, 0, 1).toString();
                ArrayList arrayList = new ArrayList(obj.length());
                for (int i12 = 0; i12 < obj.length(); i12++) {
                    char charAt = obj.charAt(i12);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(charAt);
                    sb3.append(charAt);
                    arrayList.add(sb3.toString());
                }
                concat = zr.z.z(arrayList, "", "#", null, null, 60);
            }
            view2.setBackgroundColor(Color.parseColor(concat));
        } else {
            view2.setBackgroundColor(view.getContext().getColor(R.color.zxing_transparent));
        }
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase2 = str3.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (!Intrinsics.a(upperCase2, "#FFFFFF")) {
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase3 = str3.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            if (!Intrinsics.a(upperCase3, "#FFF")) {
                if (str3.length() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    z13 = false;
                }
            }
        }
        if (z13) {
            view2.setBackground(j0.a.getDrawable(view.getContext(), R.drawable.white_checkbox_border));
        }
        List e10 = zr.p.e("WHITE", "GRAY", "PINK", "ORANGE", "BEIGE", "YELLOW", "OTHER");
        String upperCase4 = aVar.f1241a.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        if (e10.contains(upperCase4)) {
            context = view.getContext();
            i11 = R.color.primary_black;
        } else {
            context = view.getContext();
            i11 = R.color.primary_white;
        }
        viewBinding.F.setColorFilter(context.getColor(i11));
        view.setOnClickListener(new aj.e(3, this, viewBinding));
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<w2> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<w2> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }
}
