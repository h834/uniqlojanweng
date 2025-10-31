package com.uniqlo.ja.catalogue.view.widget;

import an.c0;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.fastretailing.data.product.entity.ProductFlags;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.mu;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import lj.o0;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import xl.g0;

/* compiled from: FlagView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FlagView extends LinearLayout {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f11115c = 0;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final mu f11116a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final c0 f11117b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlagView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = mu.E;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        mu muVar = (mu) v.Y(from, R.layout.view_flag, this, true, null);
        Intrinsics.checkNotNullExpressionValue(muVar, "inflate(...)");
        this.f11116a = muVar;
        this.f11117b = new c0();
    }

    public static final void b(@NotNull FlagView flagView, List<g0> list, Boolean bool) {
        Intrinsics.checkNotNullParameter(flagView, "flagView");
        flagView.a(list, bool, Boolean.FALSE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        if (r5 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x016f, code lost:
    
        r9 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016d, code lost:
    
        if (r5 != null) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(List<g0> list, Boolean bool, Boolean bool2) {
        boolean z10;
        String str;
        boolean z11;
        String str2;
        int i10 = R.string.text_flag_separator;
        String str3 = null;
        c0 c0Var = this.f11117b;
        String str4 = "";
        boolean z12 = false;
        if (bool == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0Var.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (list != null && !list.isEmpty()) {
                ?? spannableStringBuilder = new SpannableStringBuilder();
                for (g0 g0Var : list) {
                    int length = spannableStringBuilder.length();
                    ProductFlags.NameWording nameWording = g0Var.h;
                    if (nameWording == null) {
                        str2 = g0Var.f35887f;
                        if (!o0.f(str2)) {
                            str2 = null;
                        }
                        if (str2 == null && (str2 = g0Var.f35884c) == null) {
                            str2 = "";
                        }
                    } else {
                        String flagWithTime = nameWording.getFlagWithTime();
                        if (flagWithTime != null) {
                            str2 = o0.e(flagWithTime, g0Var.h, context);
                        } else {
                            str2 = null;
                        }
                    }
                    spannableStringBuilder.append(str2 + context.getString(R.string.text_flag_separator) + " ");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(j0.a.getColor(context, g0Var.f35886e)), length, spannableStringBuilder.length(), 33);
                }
                if (spannableStringBuilder.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    spannableStringBuilder = 0;
                }
                if (spannableStringBuilder != 0) {
                    spannableStringBuilder.delete(r.t(spannableStringBuilder) - 1, r.t(spannableStringBuilder) + 1);
                    str3 = spannableStringBuilder;
                }
            }
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c0Var.getClass();
            Intrinsics.checkNotNullParameter(context2, "context");
            if (list != null && !list.isEmpty()) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder();
                for (g0 g0Var2 : list) {
                    if (Intrinsics.a(bool, Boolean.valueOf(g0Var2.a()))) {
                        int length2 = spannableStringBuilder2.length();
                        ProductFlags.NameWording nameWording2 = g0Var2.h;
                        if (nameWording2 == null) {
                            str = g0Var2.f35887f;
                            if (!o0.f(str)) {
                                str = null;
                            }
                            if (str == null && (str = g0Var2.f35884c) == null) {
                                str = "";
                            }
                        } else {
                            String flagWithTime2 = nameWording2.getFlagWithTime();
                            if (flagWithTime2 != null) {
                                str = o0.e(flagWithTime2, nameWording2, context2);
                            } else {
                                str = null;
                            }
                        }
                        spannableStringBuilder2.append(str + context2.getString(i10) + " ");
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(j0.a.getColor(context2, g0Var2.f35886e)), length2, spannableStringBuilder2.length(), 33);
                        i10 = R.string.text_flag_separator;
                    }
                }
                if (spannableStringBuilder2.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    spannableStringBuilder2 = 0;
                }
                if (spannableStringBuilder2 != 0) {
                    spannableStringBuilder2.delete(r.t(spannableStringBuilder2) - 1, r.t(spannableStringBuilder2) + 1);
                    str3 = spannableStringBuilder2;
                }
            }
        }
        boolean a10 = Intrinsics.a(bool2, Boolean.TRUE);
        mu muVar = this.f11116a;
        if (a10) {
            TextView flagText = muVar.C;
            Intrinsics.checkNotNullExpressionValue(flagText, "flagText");
            if (str4.length() > 0) {
                z12 = true;
            }
            s0.f(flagText, z12);
            muVar.C.setText(str4, TextView.BufferType.SPANNABLE);
            return;
        }
        TextView flagTextLayout = muVar.D;
        Intrinsics.checkNotNullExpressionValue(flagTextLayout, "flagTextLayout");
        if (str4.length() > 0) {
            z12 = true;
        }
        s0.f(flagTextLayout, z12);
        muVar.D.setText(str4, TextView.BufferType.SPANNABLE);
    }
}
