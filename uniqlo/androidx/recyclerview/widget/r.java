package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LinearSmoothScroller.java */
/* loaded from: classes.dex */
public class r extends RecyclerView.z {

    /* renamed from: k, reason: collision with root package name */
    public PointF f5822k;

    /* renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f5823l;

    /* renamed from: n, reason: collision with root package name */
    public float f5825n;

    /* renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f5820i = new LinearInterpolator();

    /* renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f5821j = new DecelerateInterpolator();

    /* renamed from: m, reason: collision with root package name */
    public boolean f5824m = false;

    /* renamed from: o, reason: collision with root package name */
    public int f5826o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f5827p = 0;

    public r(Context context) {
        this.f5823l = context.getResources().getDisplayMetrics();
    }

    public static int e(int i10, int i11, int i12, int i13, int i14) {
        if (i14 != -1) {
            if (i14 != 0) {
                if (i14 == 1) {
                    return i13 - i11;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i15 = i12 - i10;
            if (i15 > 0) {
                return i15;
            }
            int i16 = i13 - i11;
            if (i16 < 0) {
                return i16;
            }
            return 0;
        }
        return i12 - i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // androidx.recyclerview.widget.RecyclerView.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(View view, RecyclerView.z.a aVar) {
        int i10;
        PointF pointF;
        int i11;
        PointF pointF2 = this.f5822k;
        int i12 = -1;
        if (pointF2 != null) {
            float f10 = pointF2.x;
            if (f10 != 0.0f) {
                if (f10 > 0.0f) {
                    i10 = 1;
                } else {
                    i10 = -1;
                }
                int f11 = f(view, i10);
                pointF = this.f5822k;
                if (pointF != null) {
                    float f12 = pointF.y;
                    if (f12 != 0.0f) {
                        if (f12 > 0.0f) {
                            i12 = 1;
                        }
                        int g4 = g(view, i12);
                        i11 = i((int) Math.sqrt((g4 * g4) + (f11 * f11)));
                        if (i11 > 0) {
                            DecelerateInterpolator decelerateInterpolator = this.f5821j;
                            aVar.f5608a = -f11;
                            aVar.f5609b = -g4;
                            aVar.f5610c = i11;
                            aVar.f5612e = decelerateInterpolator;
                            aVar.f5613f = true;
                            return;
                        }
                        return;
                    }
                }
                i12 = 0;
                int g42 = g(view, i12);
                i11 = i((int) Math.sqrt((g42 * g42) + (f11 * f11)));
                if (i11 > 0) {
                }
            }
        }
        i10 = 0;
        int f112 = f(view, i10);
        pointF = this.f5822k;
        if (pointF != null) {
        }
        i12 = 0;
        int g422 = g(view, i12);
        i11 = i((int) Math.sqrt((g422 * g422) + (f112 * f112)));
        if (i11 > 0) {
        }
    }

    public int f(View view, int i10) {
        RecyclerView.n nVar = this.f5603c;
        if (nVar != null && nVar.o()) {
            RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
            return e((view.getLeft() - RecyclerView.n.N(view)) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin, RecyclerView.n.Q(view) + view.getRight() + ((ViewGroup.MarginLayoutParams) oVar).rightMargin, nVar.getPaddingLeft(), nVar.f5574v - nVar.getPaddingRight(), i10);
        }
        return 0;
    }

    public int g(View view, int i10) {
        RecyclerView.n nVar = this.f5603c;
        if (nVar != null && nVar.p()) {
            RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
            return e((view.getTop() - RecyclerView.n.S(view)) - ((ViewGroup.MarginLayoutParams) oVar).topMargin, RecyclerView.n.F(view) + view.getBottom() + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin, nVar.getPaddingTop(), nVar.f5575w - nVar.getPaddingBottom(), i10);
        }
        return 0;
    }

    public float h(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public final int i(int i10) {
        return (int) Math.ceil(j(i10) / 0.3356d);
    }

    public int j(int i10) {
        float abs = Math.abs(i10);
        if (!this.f5824m) {
            this.f5825n = h(this.f5823l);
            this.f5824m = true;
        }
        return (int) Math.ceil(abs * this.f5825n);
    }
}
