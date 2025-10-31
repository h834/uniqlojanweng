package androidx.constraintlayout.helper.widget;

import a0.g;
import a0.i;
import a0.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import d0.e;
import mp.t;

/* loaded from: classes.dex */
public class Flow extends e {

    /* renamed from: s, reason: collision with root package name */
    public i f2787s;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // d0.e, androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f2787s = new i();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f23555c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f2787s.X0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    i iVar = this.f2787s;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    iVar.f113u0 = dimensionPixelSize;
                    iVar.f114v0 = dimensionPixelSize;
                    iVar.f115w0 = dimensionPixelSize;
                    iVar.f116x0 = dimensionPixelSize;
                } else if (index == 18) {
                    i iVar2 = this.f2787s;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    iVar2.f115w0 = dimensionPixelSize2;
                    iVar2.f117y0 = dimensionPixelSize2;
                    iVar2.f118z0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f2787s.f116x0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f2787s.f117y0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f2787s.f113u0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f2787s.f118z0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f2787s.f114v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f2787s.V0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f2787s.F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f2787s.G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f2787s.H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f2787s.J0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f2787s.I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f2787s.K0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f2787s.L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f2787s.N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f2787s.P0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f2787s.O0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f2787s.Q0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f2787s.M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f2787s.T0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f2787s.U0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f2787s.R0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f2787s.S0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f2787s.W0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2866d = this.f2787s;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(g gVar, boolean z10) {
        i iVar = this.f2787s;
        int i10 = iVar.f115w0;
        if (i10 > 0 || iVar.f116x0 > 0) {
            if (z10) {
                iVar.f117y0 = iVar.f116x0;
                iVar.f118z0 = i10;
            } else {
                iVar.f117y0 = i10;
                iVar.f118z0 = iVar.f116x0;
            }
        }
    }

    @Override // d0.e
    public final void l(n nVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (nVar != null) {
            nVar.S(mode, size, mode2, size2);
            setMeasuredDimension(nVar.B0, nVar.C0);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    public final void onMeasure(int i10, int i11) {
        l(this.f2787s, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f2787s.N0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f2787s.H0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f2787s.O0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f2787s.I0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f2787s.T0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f2787s.L0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f2787s.R0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f2787s.F0 = i10;
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f2787s.P0 = f10;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f2787s.J0 = i10;
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f2787s.Q0 = f10;
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f2787s.K0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f2787s.W0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f2787s.X0 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        i iVar = this.f2787s;
        iVar.f113u0 = i10;
        iVar.f114v0 = i10;
        iVar.f115w0 = i10;
        iVar.f116x0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f2787s.f114v0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f2787s.f117y0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f2787s.f118z0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f2787s.f113u0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f2787s.U0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f2787s.M0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f2787s.S0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f2787s.G0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f2787s.V0 = i10;
        requestLayout();
    }
}
