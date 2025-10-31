package com.google.firebase.inappmessaging.display.internal.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.activity.b;
import com.uniqlo.sg.catalogue.R;
import mp.t;
import yf.a;

/* loaded from: classes2.dex */
public class CardLayoutPortrait extends a {

    /* renamed from: e, reason: collision with root package name */
    public View f9891e;

    /* renamed from: f, reason: collision with root package name */
    public View f9892f;

    /* renamed from: i, reason: collision with root package name */
    public View f9893i;

    /* renamed from: p, reason: collision with root package name */
    public View f9894p;

    public CardLayoutPortrait(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int size = getVisibleChildren().size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            View view = getVisibleChildren().get(i15);
            int measuredHeight = view.getMeasuredHeight() + i14;
            int measuredWidth = view.getMeasuredWidth() + 0;
            t.x("Layout child " + i15);
            t.B("\t(top, bottom)", (float) i14, (float) measuredHeight);
            t.B("\t(left, right)", (float) 0, (float) measuredWidth);
            view.layout(0, i14, measuredWidth, measuredHeight);
            t.B(b.c("Child ", i15, " wants to be "), view.getMeasuredWidth(), view.getMeasuredHeight());
            i14 += view.getMeasuredHeight();
        }
    }

    @Override // yf.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f9891e = c(R.id.image_view);
        this.f9892f = c(R.id.message_title);
        this.f9893i = c(R.id.body_scroll);
        this.f9894p = c(R.id.action_bar);
        int b9 = b(i10);
        int a10 = a(i11);
        int round = Math.round(((int) (a10 * 0.8d)) / 4) * 4;
        t.x("Measuring image");
        zf.b.a(this.f9891e, b9, a10, 1073741824, Integer.MIN_VALUE);
        if (a.d(this.f9891e) > round) {
            t.x("Image exceeded maximum height, remeasuring image");
            zf.b.a(this.f9891e, b9, round, Integer.MIN_VALUE, 1073741824);
        }
        int e10 = a.e(this.f9891e);
        t.x("Measuring title");
        zf.b.a(this.f9892f, e10, a10, 1073741824, Integer.MIN_VALUE);
        t.x("Measuring action bar");
        zf.b.a(this.f9894p, e10, a10, 1073741824, Integer.MIN_VALUE);
        t.x("Measuring scroll view");
        zf.b.a(this.f9893i, e10, ((a10 - a.d(this.f9891e)) - a.d(this.f9892f)) - a.d(this.f9894p), 1073741824, Integer.MIN_VALUE);
        int size = getVisibleChildren().size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            i12 += a.d(getVisibleChildren().get(i13));
        }
        setMeasuredDimension(e10, i12);
    }
}
