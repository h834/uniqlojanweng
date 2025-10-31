package com.uniqlo.ja.catalogue.util.shiftindicator;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.uniqlo.ja.catalogue.util.shiftindicator.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeDotsIndicator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HomeDotsIndicator extends b {

    /* renamed from: w, reason: collision with root package name */
    public int f10818w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDotsIndicator(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10818w = -1;
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.b, com.uniqlo.ja.catalogue.util.shiftindicator.a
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
            if (i10 != i11 && (!getProgressMode() || i10 >= i11)) {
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
                aVar.setColor(getContext().getColor(R.color.transparent));
            } else {
                aVar.setColor(getSelectedDotColor());
            }
            imageView2.setBackgroundDrawable(aVar);
        }
        imageView2.invalidate();
    }

    @Override // com.uniqlo.ja.catalogue.util.shiftindicator.b
    public final void h(float f10, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i12 = 0;
        if (i10 == 0 && i11 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i13 = this.f10818w;
        ArrayList<ImageView> arrayList = this.f10828a;
        if (i13 != 0 && i10 == arrayList.size() - 2 && i11 == arrayList.size() - 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 && !z11) {
            this.f10818w = i10;
            ImageView imageView = arrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
            ImageView imageView2 = imageView;
            float f11 = 1;
            a.g(imageView2, (int) androidx.activity.b.a(f11, f10, (getDotsWidthFactor() - f11) * getDotsSize(), getDotsSize()));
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
                a.g(imageView4, (int) (((getDotsWidthFactor() - f11) * getDotsSize() * f10) + getDotsSize()));
                Drawable background = imageView2.getBackground();
                Intrinsics.d(background, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
                en.a aVar = (en.a) background;
                Drawable background2 = imageView4.getBackground();
                Intrinsics.d(background2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.util.shiftindicator.DotsGradientDrawable");
                en.a aVar2 = (en.a) background2;
                if (getSelectedDotColor() != getDotsColor()) {
                    Object evaluate = getArgbEvaluator().evaluate(f10, Integer.valueOf(getSelectedDotColor()), Integer.valueOf(getDotsColor()));
                    Intrinsics.d(evaluate, "null cannot be cast to non-null type kotlin.Int");
                    int intValue = ((Integer) evaluate).intValue();
                    Object evaluate2 = getArgbEvaluator().evaluate(f10, Integer.valueOf(getDotsColor()), Integer.valueOf(getSelectedDotColor()));
                    Intrinsics.d(evaluate2, "null cannot be cast to non-null type kotlin.Int");
                    int intValue2 = ((Integer) evaluate2).intValue();
                    if (i11 != arrayList.size() - 1) {
                        aVar2.setColor(intValue2);
                    }
                    if (getProgressMode()) {
                        a.InterfaceC0136a pager = getPager();
                        if (pager != null) {
                            i12 = pager.a();
                        }
                        if (i10 <= i12) {
                            intValue = getSelectedDotColor();
                        }
                    }
                    aVar.setColor(intValue);
                }
            }
            invalidate();
            return;
        }
        this.f10818w = i10;
    }
}
