package com.google.firebase.inappmessaging.display.internal.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mp.t;
import yf.a;
import zf.b;

/* loaded from: classes2.dex */
public class ModalLayoutLandscape extends a {

    /* renamed from: e, reason: collision with root package name */
    public View f9898e;

    /* renamed from: f, reason: collision with root package name */
    public View f9899f;

    /* renamed from: i, reason: collision with root package name */
    public View f9900i;

    /* renamed from: p, reason: collision with root package name */
    public View f9901p;

    /* renamed from: q, reason: collision with root package name */
    public int f9902q;

    /* renamed from: r, reason: collision with root package name */
    public int f9903r;

    /* renamed from: s, reason: collision with root package name */
    public int f9904s;

    /* renamed from: t, reason: collision with root package name */
    public int f9905t;

    public ModalLayoutLandscape(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        super.onLayout(z10, i10, i11, i12, i13);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int i17 = this.f9904s;
        int i18 = this.f9905t;
        int i19 = 0;
        if (i17 < i18) {
            i15 = (i18 - i17) / 2;
            i14 = 0;
        } else {
            i14 = (i17 - i18) / 2;
            i15 = 0;
        }
        t.x("Layout image");
        int i20 = i15 + paddingTop;
        int e10 = a.e(this.f9898e) + paddingLeft;
        a.f(this.f9898e, paddingLeft, i20, e10, a.d(this.f9898e) + i20);
        int i21 = e10 + this.f9902q;
        t.x("Layout getTitle");
        int i22 = paddingTop + i14;
        int d5 = a.d(this.f9899f) + i22;
        a.f(this.f9899f, i21, i22, measuredWidth, d5);
        t.x("Layout getBody");
        if (this.f9899f.getVisibility() == 8) {
            i16 = 0;
        } else {
            i16 = this.f9903r;
        }
        int i23 = d5 + i16;
        int d10 = a.d(this.f9900i) + i23;
        a.f(this.f9900i, i21, i23, measuredWidth, d10);
        t.x("Layout button");
        if (this.f9900i.getVisibility() != 8) {
            i19 = this.f9903r;
        }
        int i24 = d10 + i19;
        View view = this.f9901p;
        a.f(view, i21, i24, a.e(view) + i21, a.d(view) + i24);
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int floor;
        super.onMeasure(i10, i11);
        this.f9898e = c(R.id.image_view);
        this.f9899f = c(R.id.message_title);
        this.f9900i = c(R.id.body_scroll);
        this.f9901p = c(R.id.button);
        int visibility = this.f9898e.getVisibility();
        DisplayMetrics displayMetrics = this.f37518c;
        int i12 = 0;
        if (visibility == 8) {
            floor = 0;
        } else {
            floor = (int) Math.floor(TypedValue.applyDimension(1, 24, displayMetrics));
        }
        this.f9902q = floor;
        this.f9903r = (int) Math.floor(TypedValue.applyDimension(1, 24, displayMetrics));
        List asList = Arrays.asList(this.f9899f, this.f9900i, this.f9901p);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int b9 = b(i10);
        int a10 = a(i11) - paddingTop;
        int i13 = b9 - paddingRight;
        t.x("Measuring image");
        b.b(this.f9898e, (int) (i13 * 0.4f), a10);
        int e10 = a.e(this.f9898e);
        int i14 = i13 - (this.f9902q + e10);
        float f10 = e10;
        t.B("Max col widths (l, r)", f10, i14);
        Iterator it = asList.iterator();
        int i15 = 0;
        while (it.hasNext()) {
            if (((View) it.next()).getVisibility() != 8) {
                i15++;
            }
        }
        int max = Math.max(0, (i15 - 1) * this.f9903r);
        int i16 = a10 - max;
        t.x("Measuring getTitle");
        b.b(this.f9899f, i14, i16);
        t.x("Measuring button");
        b.b(this.f9901p, i14, i16);
        t.x("Measuring scroll view");
        b.b(this.f9900i, i14, (i16 - a.d(this.f9899f)) - a.d(this.f9901p));
        this.f9904s = a.d(this.f9898e);
        this.f9905t = max;
        Iterator it2 = asList.iterator();
        while (it2.hasNext()) {
            this.f9905t = a.d((View) it2.next()) + this.f9905t;
        }
        int max2 = Math.max(this.f9904s + paddingTop, this.f9905t + paddingTop);
        Iterator it3 = asList.iterator();
        while (it3.hasNext()) {
            i12 = Math.max(a.e((View) it3.next()), i12);
        }
        t.B("Measured columns (l, r)", f10, i12);
        int i17 = e10 + i12 + this.f9902q + paddingRight;
        t.B("Measured dims", i17, max2);
        setMeasuredDimension(i17, max2);
    }
}
