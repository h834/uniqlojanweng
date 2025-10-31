package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import yc.j;

/* loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout implements gd.g {

    /* renamed from: a, reason: collision with root package name */
    public TextView f9470a;

    /* renamed from: b, reason: collision with root package name */
    public Button f9471b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f9472c;

    /* renamed from: d, reason: collision with root package name */
    public int f9473d;

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9472c = j.d(context, R.attr.motionEasingEmphasizedInterpolator, ec.a.f12768b);
    }

    public final boolean a(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f9470a.getPaddingTop() == i11 && this.f9470a.getPaddingBottom() == i12) {
            return z10;
        }
        TextView textView = this.f9470a;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.e.g(textView)) {
            e0.e.k(textView, e0.e.f(textView), i11, e0.e.e(textView), i12);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i11, textView.getPaddingRight(), i12);
        return true;
    }

    public Button getActionView() {
        return this.f9471b;
    }

    public TextView getMessageView() {
        return this.f9470a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f9470a = (TextView) findViewById(R.id.snackbar_text);
        this.f9471b = (Button) findViewById(R.id.snackbar_action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (a(1, r0, r0 - r2) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r1 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        super.onMeasure(r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (a(0, r0, r0) != false) goto L26;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        super.onMeasure(i10, i11);
        boolean z11 = true;
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f9470a.getLayout();
        if (layout != null && layout.getLineCount() > 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || this.f9473d <= 0 || this.f9471b.getMeasuredWidth() <= this.f9473d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f9473d = i10;
    }
}
