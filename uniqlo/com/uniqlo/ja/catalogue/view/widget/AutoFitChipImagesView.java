package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l0.f;
import lj.k;
import lj.m0;
import lj.s0;
import lj.z;
import org.jetbrains.annotations.NotNull;
import os.b;
import zr.b0;
import zr.p;

/* compiled from: AutoFitChipImagesView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AutoFitChipImagesView extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public List<String> f11102a;

    /* renamed from: b, reason: collision with root package name */
    public m0 f11103b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11104c;

    /* renamed from: d, reason: collision with root package name */
    public int f11105d;

    /* renamed from: e, reason: collision with root package name */
    public int f11106e;

    /* renamed from: f, reason: collision with root package name */
    public int f11107f;

    /* renamed from: i, reason: collision with root package name */
    public int f11108i;

    /* renamed from: p, reason: collision with root package name */
    public int f11109p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoFitChipImagesView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11102a = b0.f39229a;
        this.f11104c = true;
        if (isInEditMode()) {
            addView(a(0, 16, 6, context, ""));
            addView(a(1, 16, 6, context, ""));
            addView(a(2, 16, 6, context, ""));
        }
    }

    private final List<String> get_chipList() {
        List<String> list = this.f11102a;
        if (list == null) {
            return b0.f39229a;
        }
        return list;
    }

    public final ImageView a(int i10, int i11, int i12, Context context, String str) {
        ImageView imageView = new ImageView(context);
        imageView.setId(i10 + 1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b.a(k.b(Integer.valueOf(i11))), b.a(k.b(Integer.valueOf(i11))));
        if (i10 > 0) {
            layoutParams.addRule(17, i10);
        } else {
            layoutParams.addRule(16);
        }
        imageView.setLayoutParams(layoutParams);
        lj.b.o(imageView, k.b(Integer.valueOf(i12)));
        if (imageView.isInEditMode()) {
            lj.b.f(imageView, Integer.valueOf(R.drawable.bg_back_in_stock));
        } else {
            m0 m0Var = this.f11103b;
            if (m0Var != null) {
                z.d(imageView, str, null, m0Var, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4058);
            } else {
                Intrinsics.k("requestSize");
                throw null;
            }
        }
        imageView.setPadding(1, 1, 1, 1);
        imageView.setBackgroundResource(R.color.border_interactive_outline);
        return imageView;
    }

    public final List<String> getChipList() {
        return this.f11102a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0115, code lost:
    
        r7.f11104c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0117, code lost:
    
        return;
     */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth;
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f11104c) {
            if (getMeasuredWidth() == 0) {
                measuredWidth = i12 - i10;
            } else {
                measuredWidth = getMeasuredWidth();
            }
            this.f11105d = measuredWidth;
            if (measuredWidth < k.b(125)) {
                this.f11103b = m0.CERTONA_SMALL;
                this.f11106e = 10;
                this.f11107f = 4;
                this.f11108i = 10;
                this.f11109p = R.drawable.ic_plus_small;
            } else {
                this.f11103b = m0.CERTONA_BIG;
                this.f11106e = 16;
                this.f11107f = 6;
                this.f11108i = 16;
                this.f11109p = R.drawable.ic_plus_big;
            }
            int i14 = this.f11106e + this.f11107f;
            Integer valueOf = Integer.valueOf(this.f11105d);
            DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(metrics, "getDisplayMetrics(...)");
            Intrinsics.checkNotNullParameter(valueOf, "<this>");
            Intrinsics.checkNotNullParameter(metrics, "metrics");
            int floatValue = (int) (valueOf.floatValue() / metrics.density);
            Iterator<T> it = get_chipList().iterator();
            int i15 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i16 = i15 + 1;
                if (i15 >= 0) {
                    String str = (String) next;
                    if (floatValue < i14 * 2) {
                        if (i15 != p.d(get_chipList())) {
                            if (floatValue < this.f11108i) {
                                removeViewAt(i15 - 1);
                            }
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            ImageView imageView = new ImageView(context);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b.a(k.b(Integer.valueOf(this.f11108i))), b.a(k.b(Integer.valueOf(this.f11108i))));
                            layoutParams.addRule(21);
                            imageView.setLayoutParams(layoutParams);
                            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            Resources resources = context.getResources();
                            int i17 = this.f11109p;
                            ThreadLocal<TypedValue> threadLocal = f.f22010a;
                            imageView.setImageDrawable(f.a.a(resources, i17, null));
                            s0.i(imageView);
                            addView(imageView);
                        }
                    } else {
                        floatValue -= i14;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        addView(a(i15, this.f11106e, this.f11107f, context2, str));
                        i15 = i16;
                    }
                } else {
                    p.h();
                    throw null;
                }
            }
        }
    }

    public final void setChipList(List<String> list) {
        this.f11102a = list;
    }
}
