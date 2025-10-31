package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public TypedValue f2371a;

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f2372b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f2373c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f2374d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f2375e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f2376f;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f2377i;

    /* renamed from: p, reason: collision with root package name */
    public a f2378p;

    /* loaded from: classes.dex */
    public interface a {
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2377i = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f2375e == null) {
            this.f2375e = new TypedValue();
        }
        return this.f2375e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f2376f == null) {
            this.f2376f = new TypedValue();
        }
        return this.f2376f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f2373c == null) {
            this.f2373c = new TypedValue();
        }
        return this.f2373c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f2374d == null) {
            this.f2374d = new TypedValue();
        }
        return this.f2374d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f2371a == null) {
            this.f2371a = new TypedValue();
        }
        return this.f2371a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f2372b == null) {
            this.f2372b = new TypedValue();
        }
        return this.f2372b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f2378p;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f2378p;
        if (aVar != null) {
            i.g gVar = ((i.i) aVar).f16663a;
            b0 b0Var = gVar.f16627z;
            if (b0Var != null) {
                b0Var.i();
            }
            if (gVar.E != null) {
                gVar.f16622t.getDecorView().removeCallbacks(gVar.F);
                if (gVar.E.isShowing()) {
                    try {
                        gVar.E.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                gVar.E = null;
            }
            v0.p0 p0Var = gVar.G;
            if (p0Var != null) {
                p0Var.b();
            }
            androidx.appcompat.view.menu.f fVar = gVar.Q(0).h;
            if (fVar != null) {
                fVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int measuredWidth;
        TypedValue typedValue;
        int i14;
        int i15;
        float fraction;
        TypedValue typedValue2;
        int i16;
        int i17;
        float fraction2;
        TypedValue typedValue3;
        int i18;
        int i19;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z12 = true;
        if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
            z10 = true;
        } else {
            z10 = false;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        Rect rect = this.f2377i;
        if (mode == Integer.MIN_VALUE) {
            if (z10) {
                typedValue3 = this.f2374d;
            } else {
                typedValue3 = this.f2373c;
            }
            if (typedValue3 != null && (i18 = typedValue3.type) != 0) {
                if (i18 == 5) {
                    fraction3 = typedValue3.getDimension(displayMetrics);
                } else if (i18 == 6) {
                    int i20 = displayMetrics.widthPixels;
                    fraction3 = typedValue3.getFraction(i20, i20);
                } else {
                    i19 = 0;
                    if (i19 > 0) {
                        i12 = View.MeasureSpec.makeMeasureSpec(Math.min(i19 - (rect.left + rect.right), View.MeasureSpec.getSize(i10)), 1073741824);
                        z11 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            if (z10) {
                                typedValue2 = this.f2375e;
                            } else {
                                typedValue2 = this.f2376f;
                            }
                            if (typedValue2 != null && (i16 = typedValue2.type) != 0) {
                                if (i16 == 5) {
                                    fraction2 = typedValue2.getDimension(displayMetrics);
                                } else if (i16 == 6) {
                                    int i21 = displayMetrics.heightPixels;
                                    fraction2 = typedValue2.getFraction(i21, i21);
                                } else {
                                    i17 = 0;
                                    if (i17 > 0) {
                                        i13 = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i11)), 1073741824);
                                        super.onMeasure(i12, i13);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z11 && mode == Integer.MIN_VALUE) {
                                            if (!z10) {
                                                typedValue = this.f2372b;
                                            } else {
                                                typedValue = this.f2371a;
                                            }
                                            if (typedValue != null && (i14 = typedValue.type) != 0) {
                                                if (i14 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i14 == 6) {
                                                    int i22 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i22, i22);
                                                } else {
                                                    i15 = 0;
                                                    if (i15 > 0) {
                                                        i15 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i15) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                                        if (!z12) {
                                                            super.onMeasure(makeMeasureSpec, i13);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                i15 = (int) fraction;
                                                if (i15 > 0) {
                                                }
                                                if (measuredWidth < i15) {
                                                }
                                            }
                                        }
                                        z12 = false;
                                        if (!z12) {
                                        }
                                    }
                                }
                                i17 = (int) fraction2;
                                if (i17 > 0) {
                                }
                            }
                        }
                        i13 = i11;
                        super.onMeasure(i12, i13);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z11) {
                            if (!z10) {
                            }
                            if (typedValue != null) {
                                if (i14 != 5) {
                                }
                                i15 = (int) fraction;
                                if (i15 > 0) {
                                }
                                if (measuredWidth < i15) {
                                }
                            }
                        }
                        z12 = false;
                        if (!z12) {
                        }
                    }
                }
                i19 = (int) fraction3;
                if (i19 > 0) {
                }
            }
        }
        i12 = i10;
        z11 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i13 = i11;
        super.onMeasure(i12, i13);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z11) {
        }
        z12 = false;
        if (!z12) {
        }
    }

    public void setAttachListener(a aVar) {
        this.f2378p = aVar;
    }
}
