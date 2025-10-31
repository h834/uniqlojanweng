package c0;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import c0.d;
import mp.t;

/* compiled from: MotionHelper.java */
/* loaded from: classes.dex */
public final class c extends androidx.constraintlayout.widget.b implements d.InterfaceC0080d {

    /* renamed from: q, reason: collision with root package name */
    public boolean f7012q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f7013r;

    /* renamed from: s, reason: collision with root package name */
    public float f7014s;

    /* renamed from: t, reason: collision with root package name */
    public View[] f7015t;

    public float getProgress() {
        return this.f7014s;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f23573q);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f7012q = obtainStyledAttributes.getBoolean(index, this.f7012q);
                } else if (index == 0) {
                    this.f7013r = obtainStyledAttributes.getBoolean(index, this.f7013r);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f7014s = f10;
        int i10 = 0;
        if (this.f2864b > 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            View[] viewArr = this.f2869i;
            if (viewArr == null || viewArr.length != this.f2864b) {
                this.f2869i = new View[this.f2864b];
            }
            for (int i11 = 0; i11 < this.f2864b; i11++) {
                this.f2869i[i11] = constraintLayout.f2792a.get(this.f2863a[i11]);
            }
            this.f7015t = this.f2869i;
            while (i10 < this.f2864b) {
                View view = this.f7015t[i10];
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            boolean z10 = viewGroup.getChildAt(i10) instanceof c;
            i10++;
        }
    }

    @Override // c0.d.InterfaceC0080d
    public final void a() {
    }

    @Override // c0.d.InterfaceC0080d
    public final void b() {
    }
}
