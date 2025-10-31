package com.uniqlo.ja.catalogue.view.widget;

import an.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.RecommendationItemWidget;
import com.uniqlo.sg.catalogue.R;
import gp.e;
import gp.i;
import h1.g;
import h1.v;
import ij.nt;
import ij.pt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import os.b;
import xk.j;
import xl.p;
import xl.v0;

/* compiled from: RecommendationItemWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RecommendationItemWidget extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final nt f11130a;

    /* renamed from: b, reason: collision with root package name */
    public v0 f11131b;

    /* renamed from: c, reason: collision with root package name */
    public j f11132c;

    /* compiled from: RecommendationItemWidget.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<pt> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final j f11133d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final p f11134e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f11135f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f11136g;

        public a(j viewModel, p item, boolean z10, String imageRatioValue) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(imageRatioValue, "imageRatioValue");
            this.f11133d = viewModel;
            this.f11134e = item;
            this.f11135f = z10;
            this.f11136g = imageRatioValue;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.recommendation_item_widget;
        }

        @Override // gp.i
        public final Object o(@NotNull i<?> newItem) {
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return ((a) newItem).f11134e.h;
        }

        @Override // gp.i
        public final boolean r(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f11134e, ((a) other).f11134e)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof a;
        }

        @Override // hp.a
        public final void w(pt ptVar, int i10) {
            boolean z10;
            final pt viewBinding = ptVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.p0(this.f11134e);
            j jVar = this.f11133d;
            viewBinding.q0(jVar);
            viewBinding.n0(this.f11136g);
            viewBinding.o0(Boolean.valueOf(this.f11135f));
            View view = viewBinding.f15082e;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float d5 = lj.i.d(context);
            view.getLayoutParams().width = b.a((d5 - ((0.016f * d5) * 4)) / 2.5f);
            viewBinding.H();
            if (jVar.u.x() == l.V2) {
                z10 = true;
            } else {
                z10 = false;
            }
            FavoriteCheckBox favoriteCheckBox = viewBinding.D;
            if (z10) {
                favoriteCheckBox.setChecked(false);
            }
            favoriteCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ep.j
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    boolean z12;
                    RecommendationItemWidget.a this$0 = RecommendationItemWidget.a.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    pt viewBinding2 = viewBinding;
                    Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                    if (this$0.f11133d.u.x() == an.l.V2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        viewBinding2.D.setChecked(false);
                    }
                }
            });
        }

        @Override // hp.a, gp.i
        @NotNull
        /* renamed from: x */
        public final hp.b<pt> n(@NotNull View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            hp.b<pt> n10 = super.n(itemView);
            n10.o(false);
            Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
            return n10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationItemWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = nt.J;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        nt ntVar = (nt) v.Y(from, R.layout.product_recommendation_item, this, true, null);
        Intrinsics.checkNotNullExpressionValue(ntVar, "inflate(...)");
        this.f11130a = ntVar;
    }

    public final void setItemRecommendationViewModel(@NotNull j itemRecommendationViewModel) {
        Intrinsics.checkNotNullParameter(itemRecommendationViewModel, "itemRecommendationViewModel");
        this.f11132c = itemRecommendationViewModel;
        if (itemRecommendationViewModel != null) {
            nt ntVar = this.f11130a;
            ntVar.o0(itemRecommendationViewModel);
            ntVar.D.setAdapter(new e());
            return;
        }
        Intrinsics.k("recommendationViewModel");
        throw null;
    }
}
