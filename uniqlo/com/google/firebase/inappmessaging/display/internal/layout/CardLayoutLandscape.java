package com.google.firebase.inappmessaging.display.internal.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mp.t;
import yf.a;
import zf.b;

/* loaded from: classes2.dex */
public class CardLayoutLandscape extends a {

    /* renamed from: e, reason: collision with root package name */
    public View f9887e;

    /* renamed from: f, reason: collision with root package name */
    public View f9888f;

    /* renamed from: i, reason: collision with root package name */
    public View f9889i;

    /* renamed from: p, reason: collision with root package name */
    public View f9890p;

    public CardLayoutLandscape(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        t.x("Layout image");
        int e10 = a.e(this.f9887e);
        a.f(this.f9887e, 0, 0, e10, a.d(this.f9887e));
        t.x("Layout title");
        int d5 = a.d(this.f9888f);
        a.f(this.f9888f, e10, 0, measuredWidth, d5);
        t.x("Layout scroll");
        a.f(this.f9889i, e10, d5, measuredWidth, a.d(this.f9889i) + d5);
        t.x("Layout action bar");
        a.f(this.f9890p, e10, measuredHeight - a.d(this.f9890p), measuredWidth, measuredHeight);
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f9887e = c(R.id.image_view);
        this.f9888f = c(R.id.message_title);
        this.f9889i = c(R.id.body_scroll);
        View c10 = c(R.id.action_bar);
        this.f9890p = c10;
        int i12 = 0;
        List asList = Arrays.asList(this.f9888f, this.f9889i, c10);
        int b9 = b(i10);
        int a10 = a(i11);
        int round = Math.round(((int) (b9 * 0.6d)) / 4) * 4;
        t.x("Measuring image");
        b.a(this.f9887e, b9, a10, Integer.MIN_VALUE, 1073741824);
        if (a.e(this.f9887e) > round) {
            t.x("Image exceeded maximum width, remeasuring image");
            b.a(this.f9887e, round, a10, 1073741824, Integer.MIN_VALUE);
        }
        int d5 = a.d(this.f9887e);
        int e10 = a.e(this.f9887e);
        int i13 = b9 - e10;
        float f10 = e10;
        t.B("Max col widths (l, r)", f10, i13);
        t.x("Measuring title");
        b.b(this.f9888f, i13, d5);
        t.x("Measuring action bar");
        b.b(this.f9890p, i13, d5);
        t.x("Measuring scroll view");
        b.a(this.f9889i, i13, (d5 - a.d(this.f9888f)) - a.d(this.f9890p), Integer.MIN_VALUE, 1073741824);
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            i12 = Math.max(a.e((View) it.next()), i12);
        }
        t.B("Measured columns (l, r)", f10, i12);
        int i14 = e10 + i12;
        t.B("Measured dims", i14, d5);
        setMeasuredDimension(i14, d5);
    }
}
