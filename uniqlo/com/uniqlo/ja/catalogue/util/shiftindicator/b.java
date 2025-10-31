package com.uniqlo.ja.catalogue.util.shiftindicator;

import ac.g;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.uniqlo.ja.catalogue.util.shiftindicator.a;
import com.uniqlo.sg.catalogue.R;
import en.d;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DotsIndicator.kt */
/* loaded from: classes2.dex */
public class b extends com.uniqlo.ja.catalogue.util.shiftindicator.a {

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f10845q;

    /* renamed from: r, reason: collision with root package name */
    public float f10846r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10847s;

    /* renamed from: t, reason: collision with root package name */
    public float f10848t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final ArgbEvaluator f10849v;

    /* compiled from: DotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class a extends d {
        public a() {
        }

        @Override // en.d
        public final int a() {
            return b.this.f10828a.size();
        }

        @Override // en.d
        public final void c(float f10, int i10, int i11) {
            b.this.h(f10, i10, i11);
        }

        @Override // en.d
        public final void d(int i10) {
            b bVar = b.this;
            if (bVar.f10828a.size() > i10) {
                ImageView imageView = bVar.f10828a.get(i10);
                Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
                com.uniqlo.ja.catalogue.util.shiftindicator.a.g(imageView, (int) bVar.getDotsSize());
                bVar.c(i10);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    public final void a(final int i10) {
        int dotsColor;
        int dotsColor2;
        boolean z10 = false;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.dot_layout, (ViewGroup) this, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.dot);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int dotsSize = (int) getDotsSize();
        layoutParams2.height = dotsSize;
        layoutParams2.width = dotsSize;
        layoutParams2.setMargins(0, (int) getDotsSpacing(), 0, (int) getDotsSpacing());
        en.a aVar = new en.a();
        aVar.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            if (i10 == 0) {
                dotsColor2 = this.u;
            } else {
                dotsColor2 = getDotsColor();
            }
            aVar.setColor(dotsColor2);
        } else {
            a.InterfaceC0136a pager = getPager();
            if (pager != null && pager.a() == i10) {
                z10 = true;
            }
            if (z10) {
                dotsColor = this.u;
            } else {
                dotsColor = getDotsColor();
            }
            aVar.setColor(dotsColor);
        }
        imageView.setBackgroundDrawable(aVar);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: en.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11;
                a.InterfaceC0136a pager2;
                com.uniqlo.ja.catalogue.util.shiftindicator.b this$0 = com.uniqlo.ja.catalogue.util.shiftindicator.b.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.getDotsClickable()) {
                    a.InterfaceC0136a pager3 = this$0.getPager();
                    if (pager3 != null) {
                        i11 = pager3.getCount();
                    } else {
                        i11 = 0;
                    }
                    int i12 = i10;
                    if (i12 < i11 && (pager2 = this$0.getPager()) != null) {
                        pager2.b(i12);
                    }
                }
            }
        });
        int i11 = (int) (this.f10848t * 0.8f);
        Intrinsics.checkNotNullParameter(inflate, "<this>");
        inflate.setPadding(i11, inflate.getPaddingTop(), i11, inflate.getPaddingBottom());
        int i12 = (int) (this.f10848t * 2);
        Intrinsics.checkNotNullParameter(inflate, "<this>");
        inflate.setPadding(inflate.getPaddingLeft(), i12, inflate.getPaddingRight(), i12);
        imageView.setElevation(this.f10848t);
        this.f10828a.add(imageView);
        LinearLayout linearLayout = this.f10845q;
        if (linearLayout != null) {
            linearLayout.addView(inflate);
        } else {
            Intrinsics.k("linearLayout");
            throw null;
        }
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    @NotNull
    public final d b() {
        return new a();
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    public void c(int i10) {
        en.a aVar;
        int i11;
        ImageView imageView = this.f10828a.get(i10);
        Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
        ImageView imageView2 = imageView;
        Drawable background = imageView2.getBackground();
        if (background instanceof en.a) {
            aVar = (en.a) background;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            a.InterfaceC0136a pager = getPager();
            if (pager != null) {
                i11 = pager.a();
            } else {
                i11 = 0;
            }
            if (i10 != i11 && (!this.f10847s || i10 >= i11)) {
                aVar.setColor(getDotsColor());
            } else {
                aVar.setColor(this.u);
            }
            imageView2.setBackgroundDrawable(aVar);
        }
        imageView2.invalidate();
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    public final void f() {
        LinearLayout linearLayout = this.f10845q;
        if (linearLayout != null) {
            linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
            this.f10828a.remove(r0.size() - 1);
            return;
        }
        Intrinsics.k("linearLayout");
        throw null;
    }

    @NotNull
    public final ArgbEvaluator getArgbEvaluator() {
        return this.f10849v;
    }

    public final float getDotsWidthFactor() {
        return this.f10846r;
    }

    public final boolean getProgressMode() {
        return this.f10847s;
    }

    public final int getSelectedDotColor() {
        return this.u;
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    @NotNull
    public a.b getType() {
        return a.b.DEFAULT;
    }

    public void h(float f10, int i10, int i11) {
        ArrayList<ImageView> arrayList = this.f10828a;
        ImageView imageView = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
        ImageView imageView2 = imageView;
        boolean z10 = true;
        float f11 = 1;
        com.uniqlo.ja.catalogue.util.shiftindicator.a.g(imageView2, (int) androidx.activity.b.a(f11, f10, (this.f10846r - f11) * getDotsSize(), getDotsSize()));
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        int i12 = 0;
        if (i11 < 0 || i11 >= arrayList.size()) {
            z10 = false;
        }
        if (z10) {
            ImageView imageView3 = arrayList.get(i11);
            Intrinsics.checkNotNullExpressionValue(imageView3, "get(...)");
            ImageView imageView4 = imageView3;
            com.uniqlo.ja.catalogue.util.shiftindicator.a.g(imageView4, (int) (((this.f10846r - f11) * getDotsSize() * f10) + getDotsSize()));
            Drawable background = imageView2.getBackground();
            Intrinsics.d(background, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
            en.a aVar = (en.a) background;
            Drawable background2 = imageView4.getBackground();
            Intrinsics.d(background2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
            en.a aVar2 = (en.a) background2;
            if (this.u != getDotsColor()) {
                ArgbEvaluator argbEvaluator = this.f10849v;
                Object evaluate = argbEvaluator.evaluate(f10, Integer.valueOf(this.u), Integer.valueOf(getDotsColor()));
                Intrinsics.d(evaluate, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) evaluate).intValue();
                Object evaluate2 = argbEvaluator.evaluate(f10, Integer.valueOf(getDotsColor()), Integer.valueOf(this.u));
                Intrinsics.d(evaluate2, "null cannot be cast to non-null type kotlin.Int");
                aVar2.setColor(((Integer) evaluate2).intValue());
                if (this.f10847s) {
                    a.InterfaceC0136a pager = getPager();
                    if (pager != null) {
                        i12 = pager.a();
                    }
                    if (i10 <= i12) {
                        intValue = this.u;
                    }
                }
                aVar.setColor(intValue);
            }
        }
        invalidate();
    }

    public final void setDotsWidthFactor(float f10) {
        this.f10846r = f10;
    }

    public final void setProgressMode(boolean z10) {
        this.f10847s = z10;
    }

    public final void setSelectedDotColor(int i10) {
        this.u = i10;
        e();
    }

    public final void setSelectedPointColor(int i10) {
        setSelectedDotColor(i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10849v = new ArgbEvaluator();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f10845q = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.f10845q;
        if (linearLayout2 != null) {
            addView(linearLayout2, -2, -2);
            this.f10846r = 2.5f;
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.W);
                Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
                setSelectedDotColor(obtainStyledAttributes.getColor(8, -16711681));
                float f10 = obtainStyledAttributes.getFloat(6, 2.5f);
                this.f10846r = f10;
                if (f10 < 1.0f) {
                    this.f10846r = 2.5f;
                }
                this.f10847s = obtainStyledAttributes.getBoolean(7, false);
                this.f10848t = obtainStyledAttributes.getDimension(3, 0.0f);
                obtainStyledAttributes.recycle();
            }
            if (isInEditMode()) {
                for (int i11 = 0; i11 < 5; i11++) {
                    a(i11);
                }
                d();
                return;
            }
            return;
        }
        Intrinsics.k("linearLayout");
        throw null;
    }
}
