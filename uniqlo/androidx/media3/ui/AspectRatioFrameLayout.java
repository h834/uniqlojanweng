package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import mp.t;

/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f5247d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final b f5248a;

    /* renamed from: b, reason: collision with root package name */
    public float f5249b;

    /* renamed from: c, reason: collision with root package name */
    public int f5250c;

    /* loaded from: classes.dex */
    public interface a {
    }

    /* loaded from: classes.dex */
    public final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5251a;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5251a = false;
            int i10 = AspectRatioFrameLayout.f5247d;
            AspectRatioFrameLayout.this.getClass();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5250c = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, t.f23584w, 0, 0);
            try {
                this.f5250c = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f5248a = new b();
    }

    public int getResizeMode() {
        return this.f5250c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f5249b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = (this.f5249b / (f12 / f13)) - 1.0f;
        float abs = Math.abs(f14);
        b bVar = this.f5248a;
        if (abs <= 0.01f) {
            if (!bVar.f5251a) {
                bVar.f5251a = true;
                AspectRatioFrameLayout.this.post(bVar);
                return;
            }
            return;
        }
        int i12 = this.f5250c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 4) {
                        if (f14 > 0.0f) {
                            f10 = this.f5249b;
                        } else {
                            f11 = this.f5249b;
                        }
                    }
                } else {
                    f10 = this.f5249b;
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f5249b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f14 > 0.0f) {
            f11 = this.f5249b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f5249b;
            measuredWidth = (int) (f13 * f10);
        }
        if (!bVar.f5251a) {
            bVar.f5251a = true;
            AspectRatioFrameLayout.this.post(bVar);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.f5249b != f10) {
            this.f5249b = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.f5250c != i10) {
            this.f5250c = i10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(a aVar) {
    }
}
