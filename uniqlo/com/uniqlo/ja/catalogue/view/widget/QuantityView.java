package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.o;
import h1.v;
import ij.qw;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuantityView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class QuantityView extends LinearLayout {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11125e = 0;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public o<Integer> f11126a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public o<Integer> f11127b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public o<Integer> f11128c;

    /* renamed from: d, reason: collision with root package name */
    public Function1<? super Integer, Unit> f11129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuantityView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11126a = new o<>();
        this.f11127b = new o<>(0);
        this.f11128c = new o<>(0);
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = qw.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        qw qwVar = (qw) v.Y(from, R.layout.view_quantity, this, true, null);
        Intrinsics.checkNotNullExpressionValue(qwVar, "inflate(...)");
        qwVar.n0(this);
    }

    @NotNull
    public final o<Integer> getMaxLimit() {
        return this.f11127b;
    }

    @NotNull
    public final o<Integer> getMinLimit() {
        return this.f11128c;
    }

    @NotNull
    public final o<Integer> getValue() {
        return this.f11126a;
    }

    public final void setMaxLimit(@NotNull o<Integer> oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.f11127b = oVar;
    }

    public final void setMinLimit(@NotNull o<Integer> oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.f11128c = oVar;
    }

    public final void setValue(@NotNull o<Integer> oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.f11126a = oVar;
    }
}
