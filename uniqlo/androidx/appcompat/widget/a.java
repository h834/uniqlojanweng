package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: AbsActionBarView.java */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final C0025a f2491a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2492b;

    /* renamed from: c, reason: collision with root package name */
    public ActionMenuView f2493c;

    /* renamed from: d, reason: collision with root package name */
    public c f2494d;

    /* renamed from: e, reason: collision with root package name */
    public int f2495e;

    /* renamed from: f, reason: collision with root package name */
    public v0.p0 f2496f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2497i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2498p;

    /* compiled from: AbsActionBarView.java */
    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0025a implements v0.q0 {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2499a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f2500b;

        public C0025a() {
        }

        @Override // v0.q0
        public final void a(View view) {
            this.f2499a = true;
        }

        @Override // v0.q0
        public final void b() {
            a.super.setVisibility(0);
            this.f2499a = false;
        }

        @Override // v0.q0
        public final void c() {
            if (this.f2499a) {
                return;
            }
            a aVar = a.this;
            aVar.f2496f = null;
            a.super.setVisibility(this.f2500b);
        }
    }

    public a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int c(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - 0);
    }

    public static int d(int i10, int i11, int i12, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = ((i12 - measuredHeight) / 2) + i11;
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        if (z10) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public final v0.p0 e(int i10, long j10) {
        v0.p0 p0Var = this.f2496f;
        if (p0Var != null) {
            p0Var.b();
        }
        C0025a c0025a = this.f2491a;
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            v0.p0 a10 = v0.e0.a(this);
            a10.a(1.0f);
            a10.c(j10);
            a.this.f2496f = a10;
            c0025a.f2500b = i10;
            a10.d(c0025a);
            return a10;
        }
        v0.p0 a11 = v0.e0.a(this);
        a11.a(0.0f);
        a11.c(j10);
        a.this.f2496f = a11;
        c0025a.f2500b = i10;
        a11.d(c0025a);
        return a11;
    }

    public int getAnimatedVisibility() {
        if (this.f2496f != null) {
            return this.f2491a.f2500b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f2495e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i10;
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, mp.t.A, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f2494d;
        if (cVar != null) {
            Configuration configuration2 = cVar.f2166b.getResources().getConfiguration();
            int i11 = configuration2.screenWidthDp;
            int i12 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp <= 600 && i11 <= 600 && ((i11 <= 960 || i12 <= 720) && (i11 <= 720 || i12 <= 960))) {
                if (i11 < 500 && ((i11 <= 640 || i12 <= 480) && (i11 <= 480 || i12 <= 640))) {
                    if (i11 >= 360) {
                        i10 = 3;
                    } else {
                        i10 = 2;
                    }
                } else {
                    i10 = 4;
                }
            } else {
                i10 = 5;
            }
            cVar.f2532x = i10;
            androidx.appcompat.view.menu.f fVar = cVar.f2167c;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2498p = false;
        }
        if (!this.f2498p) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f2498p = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2498p = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2497i = false;
        }
        if (!this.f2497i) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f2497i = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2497i = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f2495e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            v0.p0 p0Var = this.f2496f;
            if (p0Var != null) {
                p0Var.b();
            }
            super.setVisibility(i10);
        }
    }

    public a(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2491a = new C0025a();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f2492b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f2492b = context;
        }
    }
}
