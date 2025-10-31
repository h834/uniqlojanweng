package androidx.constraintlayout.widget;

import a0.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import mp.t;

/* loaded from: classes.dex */
public class Barrier extends b {

    /* renamed from: q, reason: collision with root package name */
    public int f2788q;

    /* renamed from: r, reason: collision with root package name */
    public int f2789r;

    /* renamed from: s, reason: collision with root package name */
    public a0.b f2790s;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f2790s.f5v0;
    }

    public int getMargin() {
        return this.f2790s.f6w0;
    }

    public int getType() {
        return this.f2788q;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f2790s = new a0.b();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f23555c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 26) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f2790s.f5v0 = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.f2790s.f6w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2866d = this.f2790s;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(g gVar, boolean z10) {
        int i10 = this.f2788q;
        this.f2789r = i10;
        if (z10) {
            if (i10 == 5) {
                this.f2789r = 1;
            } else if (i10 == 6) {
                this.f2789r = 0;
            }
        } else if (i10 == 5) {
            this.f2789r = 0;
        } else if (i10 == 6) {
            this.f2789r = 1;
        }
        if (gVar instanceof a0.b) {
            ((a0.b) gVar).f4u0 = this.f2789r;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f2790s.f5v0 = z10;
    }

    public void setDpMargin(int i10) {
        this.f2790s.f6w0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f2790s.f6w0 = i10;
    }

    public void setType(int i10) {
        this.f2788q = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
