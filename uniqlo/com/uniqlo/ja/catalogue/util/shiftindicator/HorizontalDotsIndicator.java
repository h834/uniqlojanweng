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
import en.c;
import en.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HorizontalDotsIndicator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HorizontalDotsIndicator extends com.uniqlo.ja.catalogue.util.shiftindicator.a {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f10819x = 0;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f10820q;

    /* renamed from: r, reason: collision with root package name */
    public float f10821r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10822s;

    /* renamed from: t, reason: collision with root package name */
    public float f10823t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f10824v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final ArgbEvaluator f10825w;

    /* compiled from: HorizontalDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class a extends d {
        public a() {
        }

        @Override // en.d
        public final int a() {
            return HorizontalDotsIndicator.this.f10828a.size();
        }

        @Override // en.d
        public final void c(float f10, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            int i12;
            int i13;
            int i14 = 1;
            if (i10 == 0 && i11 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            HorizontalDotsIndicator horizontalDotsIndicator = HorizontalDotsIndicator.this;
            int i15 = horizontalDotsIndicator.u;
            ArrayList<ImageView> arrayList = horizontalDotsIndicator.f10828a;
            if (i15 != 0 && i10 == arrayList.size() - 2 && i11 == arrayList.size() - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z10 && !z11) {
                ImageView imageView = arrayList.get(i10);
                Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
                ImageView imageView2 = imageView;
                float f11 = 1;
                int a10 = (int) androidx.activity.b.a(f11, f10, (horizontalDotsIndicator.f10821r - f11) * horizontalDotsIndicator.getDotsSize(), horizontalDotsIndicator.getDotsSize());
                Intrinsics.checkNotNullParameter(imageView2, "<this>");
                imageView2.getLayoutParams().width = a10;
                imageView2.requestLayout();
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (i11 >= 0 && i11 < arrayList.size()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    ImageView imageView3 = arrayList.get(i11);
                    Intrinsics.checkNotNullExpressionValue(imageView3, "get(...)");
                    ImageView imageView4 = imageView3;
                    int dotsSize = (int) (((horizontalDotsIndicator.f10821r - f11) * horizontalDotsIndicator.getDotsSize() * f10) + horizontalDotsIndicator.getDotsSize());
                    Intrinsics.checkNotNullParameter(imageView4, "<this>");
                    imageView4.getLayoutParams().width = dotsSize;
                    imageView4.requestLayout();
                    Drawable background = imageView2.getBackground();
                    Intrinsics.d(background, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
                    en.a aVar = (en.a) background;
                    Drawable background2 = imageView4.getBackground();
                    Intrinsics.d(background2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
                    en.a aVar2 = (en.a) background2;
                    if (horizontalDotsIndicator.getSelectedDotColor() != horizontalDotsIndicator.getDotsColor()) {
                        ArgbEvaluator argbEvaluator = horizontalDotsIndicator.f10825w;
                        Object evaluate = argbEvaluator.evaluate(f10, Integer.valueOf(horizontalDotsIndicator.getSelectedDotColor()), Integer.valueOf(horizontalDotsIndicator.getDotsColor()));
                        Intrinsics.d(evaluate, "null cannot be cast to non-null type kotlin.Int");
                        int intValue = ((Integer) evaluate).intValue();
                        Object evaluate2 = argbEvaluator.evaluate(f10, Integer.valueOf(horizontalDotsIndicator.getDotsColor()), Integer.valueOf(horizontalDotsIndicator.getSelectedDotColor()));
                        Intrinsics.d(evaluate2, "null cannot be cast to non-null type kotlin.Int");
                        aVar2.setColor(((Integer) evaluate2).intValue());
                        if (horizontalDotsIndicator.f10822s) {
                            a.InterfaceC0136a pager = horizontalDotsIndicator.getPager();
                            if (pager != null) {
                                i13 = pager.a();
                            } else {
                                i13 = 0;
                            }
                            if (i10 <= i13) {
                                aVar.setColor(horizontalDotsIndicator.getSelectedDotColor());
                            }
                        }
                        aVar.setColor(intValue);
                    }
                }
                horizontalDotsIndicator.u = i10;
                if (arrayList.size() >= 10) {
                    if (f10 == 0.0f) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        int size = arrayList.size() - 1;
                        for (int i16 = 1; i16 < size; i16++) {
                            arrayList.get(i16).setVisibility(0);
                        }
                        if (i10 > 4) {
                            int i17 = i10 - 4;
                            if (arrayList.size() - i10 <= 5) {
                                i12 = (i10 + 6) - arrayList.size();
                            } else {
                                i12 = 0;
                            }
                            int i18 = i17 - i12;
                            if (1 <= i18) {
                                while (true) {
                                    arrayList.get(i14).setVisibility(8);
                                    if (i14 == i18) {
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                        int i19 = i10 + 5;
                        int i20 = i10 < 4 ? i10 - 4 : 0;
                        int size2 = arrayList.size();
                        for (int i21 = i19 - i20; i21 < size2; i21++) {
                            arrayList.get(i21).setVisibility(8);
                        }
                    }
                }
                horizontalDotsIndicator.invalidate();
                return;
            }
            horizontalDotsIndicator.u = i10;
        }

        @Override // en.d
        public final void d(int i10) {
            HorizontalDotsIndicator horizontalDotsIndicator = HorizontalDotsIndicator.this;
            ImageView imageView = horizontalDotsIndicator.f10828a.get(i10);
            Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
            ImageView imageView2 = imageView;
            int dotsSize = (int) horizontalDotsIndicator.getDotsSize();
            Intrinsics.checkNotNullParameter(imageView2, "<this>");
            imageView2.getLayoutParams().width = dotsSize;
            imageView2.requestLayout();
            horizontalDotsIndicator.c(i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalDotsIndicator(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = -1;
        this.f10825w = new ArgbEvaluator();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f10820q = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = this.f10820q;
        if (linearLayout2 != null) {
            addView(linearLayout2, -2, -2);
            this.f10821r = 2.5f;
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.W);
                Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
                setSelectedDotColor(obtainStyledAttributes.getColor(8, -16711681));
                float f10 = obtainStyledAttributes.getFloat(6, 2.5f);
                this.f10821r = f10;
                if (f10 < 1.0f) {
                    this.f10821r = 1.0f;
                }
                this.f10822s = obtainStyledAttributes.getBoolean(7, false);
                this.f10823t = obtainStyledAttributes.getDimension(3, 0.0f);
                obtainStyledAttributes.recycle();
            }
            if (isInEditMode()) {
                for (int i10 = 0; i10 < 5; i10++) {
                    a(i10);
                }
                d();
                return;
            }
            return;
        }
        Intrinsics.k("linearLayout");
        throw null;
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    public final void a(int i10) {
        int i11;
        int dotsColor;
        int dotsColor2;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.dot_layout, (ViewGroup) this, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.dot);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        inflate.setLayoutDirection(0);
        int dotsSize = (int) getDotsSize();
        layoutParams2.height = dotsSize;
        layoutParams2.width = dotsSize;
        layoutParams2.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        en.a aVar = new en.a();
        aVar.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            if (i10 == 0) {
                dotsColor2 = this.f10824v;
            } else {
                dotsColor2 = getDotsColor();
            }
            aVar.setColor(dotsColor2);
        } else {
            a.InterfaceC0136a pager = getPager();
            if (pager != null) {
                i11 = pager.a();
            } else {
                i11 = 0;
            }
            if (i11 == i10) {
                dotsColor = this.f10824v;
            } else {
                dotsColor = getDotsColor();
            }
            aVar.setColor(dotsColor);
        }
        imageView.setBackgroundDrawable(aVar);
        inflate.setOnClickListener(new c(this, i10, 0));
        int i12 = (int) (this.f10823t * 0.8f);
        Intrinsics.checkNotNullParameter(inflate, "<this>");
        inflate.setPadding(i12, inflate.getPaddingTop(), i12, inflate.getPaddingBottom());
        int i13 = (int) (this.f10823t * 2);
        Intrinsics.checkNotNullParameter(inflate, "<this>");
        inflate.setPadding(inflate.getPaddingLeft(), i13, inflate.getPaddingRight(), i13);
        imageView.setElevation(this.f10823t);
        this.f10828a.add(imageView);
        LinearLayout linearLayout = this.f10820q;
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
    public final void c(int i10) {
        en.a aVar;
        int i11;
        int i12;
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
            if (i10 != i11 && (!this.f10822s || i10 >= i11)) {
                if (i10 != 0) {
                    a.InterfaceC0136a pager2 = getPager();
                    if (pager2 != null) {
                        i12 = pager2.getCount();
                    } else {
                        i12 = 1;
                    }
                    if (i10 != i12 - 1) {
                        aVar.setColor(getDotsColor());
                    }
                }
                imageView2.setVisibility(8);
            } else {
                aVar.setColor(this.f10824v);
            }
        }
        imageView2.setBackgroundDrawable(aVar);
        imageView2.invalidate();
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    public final void f() {
        LinearLayout linearLayout = this.f10820q;
        if (linearLayout != null) {
            linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
            this.f10828a.remove(r0.size() - 1);
            return;
        }
        Intrinsics.k("linearLayout");
        throw null;
    }

    public final int getSelectedDotColor() {
        return this.f10824v;
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a
    @NotNull
    public a.b getType() {
        return a.b.DEFAULT;
    }

    public final void setSelectedDotColor(int i10) {
        this.f10824v = i10;
        e();
    }

    public final void setSelectedPointColor(int i10) {
        setSelectedDotColor(i10);
    }
}
