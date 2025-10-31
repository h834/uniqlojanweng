package androidx.media3.ui;

import ac.g;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.d1;
import androidx.media3.ui.c;
import androidx.media3.ui.e;
import com.uniqlo.sg.catalogue.R;
import d2.y;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import mp.t;

/* compiled from: DefaultTimeBar.java */
/* loaded from: classes.dex */
public final class b extends View implements e {

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f5304a0 = 0;
    public final int A;
    public final int B;
    public final StringBuilder C;
    public final Formatter D;
    public final d1 E;
    public final CopyOnWriteArraySet<e.a> F;
    public final Point G;
    public final float H;
    public int I;
    public long J;
    public int K;
    public Rect L;
    public final ValueAnimator M;
    public float N;
    public boolean O;
    public boolean P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public int U;
    public long[] V;
    public boolean[] W;

    /* renamed from: a, reason: collision with root package name */
    public final Rect f5305a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f5306b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f5307c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f5308d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f5309e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f5310f;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f5311i;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f5312p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f5313q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f5314r;

    /* renamed from: s, reason: collision with root package name */
    public final Drawable f5315s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5316t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f5317v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5318w;

    /* renamed from: x, reason: collision with root package name */
    public final int f5319x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5320y;

    /* renamed from: z, reason: collision with root package name */
    public final int f5321z;

    public b(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        this.f5305a = new Rect();
        this.f5306b = new Rect();
        this.f5307c = new Rect();
        this.f5308d = new Rect();
        Paint paint = new Paint();
        this.f5309e = paint;
        Paint paint2 = new Paint();
        this.f5310f = paint2;
        Paint paint3 = new Paint();
        this.f5311i = paint3;
        Paint paint4 = new Paint();
        this.f5312p = paint4;
        Paint paint5 = new Paint();
        this.f5313q = paint5;
        Paint paint6 = new Paint();
        this.f5314r = paint6;
        paint6.setAntiAlias(true);
        this.F = new CopyOnWriteArraySet<>();
        this.G = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.H = f10;
        this.B = c(-50, f10);
        int c10 = c(4, f10);
        int c11 = c(26, f10);
        int c12 = c(4, f10);
        int c13 = c(12, f10);
        int c14 = c(0, f10);
        int c15 = c(16, f10);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, t.f23586x, 0, R.style.ExoStyledControls_TimeBar);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(10);
                this.f5315s = drawable;
                if (drawable != null) {
                    int i10 = y.f11361a;
                    if (i10 >= 23) {
                        int layoutDirection = getLayoutDirection();
                        if (i10 >= 23) {
                            drawable.setLayoutDirection(layoutDirection);
                        }
                    }
                    c11 = Math.max(drawable.getMinimumHeight(), c11);
                }
                this.f5316t = obtainStyledAttributes.getDimensionPixelSize(3, c10);
                this.u = obtainStyledAttributes.getDimensionPixelSize(12, c11);
                this.f5317v = obtainStyledAttributes.getInt(2, 0);
                this.f5318w = obtainStyledAttributes.getDimensionPixelSize(1, c12);
                this.f5319x = obtainStyledAttributes.getDimensionPixelSize(11, c13);
                this.f5320y = obtainStyledAttributes.getDimensionPixelSize(8, c14);
                this.f5321z = obtainStyledAttributes.getDimensionPixelSize(9, c15);
                int i11 = obtainStyledAttributes.getInt(6, -1);
                int i12 = obtainStyledAttributes.getInt(7, -1);
                int i13 = obtainStyledAttributes.getInt(4, -855638017);
                int i14 = obtainStyledAttributes.getInt(13, 872415231);
                int i15 = obtainStyledAttributes.getInt(0, -1291845888);
                int i16 = obtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i11);
                paint6.setColor(i12);
                paint2.setColor(i13);
                paint3.setColor(i14);
                paint4.setColor(i15);
                paint5.setColor(i16);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f5316t = c10;
            this.u = c11;
            this.f5317v = 0;
            this.f5318w = c12;
            this.f5319x = c13;
            this.f5320y = c14;
            this.f5321z = c15;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f5315s = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.C = sb2;
        this.D = new Formatter(sb2, Locale.getDefault());
        this.E = new d1(this, 5);
        Drawable drawable2 = this.f5315s;
        if (drawable2 != null) {
            this.A = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.A = (Math.max(this.f5320y, Math.max(this.f5319x, this.f5321z)) + 1) / 2;
        }
        this.N = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.M = valueAnimator;
        valueAnimator.addUpdateListener(new f4.b(this, 0));
        this.R = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.I = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int c(int i10, float f10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private long getPositionIncrement() {
        long j10 = this.J;
        if (j10 == -9223372036854775807L) {
            long j11 = this.R;
            if (j11 == -9223372036854775807L) {
                return 0L;
            }
            return j11 / this.I;
        }
        return j10;
    }

    private String getProgressText() {
        return y.z(this.C, this.D, this.S);
    }

    private long getScrubberPosition() {
        if (this.f5306b.width() > 0 && this.R != -9223372036854775807L) {
            return (this.f5308d.width() * this.R) / r0.width();
        }
        return 0L;
    }

    @Override // androidx.media3.ui.e
    public final void a(long[] jArr, boolean[] zArr, int i10) {
        boolean z10;
        if (i10 != 0 && (jArr == null || zArr == null)) {
            z10 = false;
        } else {
            z10 = true;
        }
        g.c(z10);
        this.U = i10;
        this.V = jArr;
        this.W = zArr;
        g();
    }

    @Override // androidx.media3.ui.e
    public final void b(c.b bVar) {
        this.F.add(bVar);
    }

    public final boolean d(long j10) {
        long j11;
        long j12 = this.R;
        if (j12 <= 0) {
            return false;
        }
        if (this.P) {
            j11 = this.Q;
        } else {
            j11 = this.S;
        }
        long j13 = j11;
        long i10 = y.i(j13 + j10, 0L, j12);
        if (i10 == j13) {
            return false;
        }
        if (!this.P) {
            e(i10);
        } else {
            h(i10);
        }
        g();
        return true;
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5315s;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void e(long j10) {
        this.Q = j10;
        this.P = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<e.a> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().N(j10);
        }
    }

    public final void f(boolean z10) {
        removeCallbacks(this.E);
        this.P = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<e.a> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().Q(this.Q, z10);
        }
    }

    public final void g() {
        long j10;
        Rect rect = this.f5307c;
        Rect rect2 = this.f5306b;
        rect.set(rect2);
        Rect rect3 = this.f5308d;
        rect3.set(rect2);
        if (this.P) {
            j10 = this.Q;
        } else {
            j10 = this.S;
        }
        if (this.R > 0) {
            rect.right = Math.min(rect2.left + ((int) ((rect2.width() * this.T) / this.R)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((rect2.width() * j10) / this.R)), rect2.right);
        } else {
            int i10 = rect2.left;
            rect.right = i10;
            rect3.right = i10;
        }
        invalidate(this.f5305a);
    }

    @Override // androidx.media3.ui.e
    public long getPreferredUpdateDelay() {
        int width = (int) (this.f5306b.width() / this.H);
        if (width != 0) {
            long j10 = this.R;
            if (j10 != 0 && j10 != -9223372036854775807L) {
                return j10 / width;
            }
        }
        return Long.MAX_VALUE;
    }

    public final void h(long j10) {
        if (this.Q == j10) {
            return;
        }
        this.Q = j10;
        Iterator<e.a> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().G(j10);
        }
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5315s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        int i10;
        canvas.save();
        Rect rect = this.f5306b;
        int height = rect.height();
        int centerY = rect.centerY() - (height / 2);
        int i11 = height + centerY;
        long j10 = this.R;
        Paint paint2 = this.f5311i;
        Rect rect2 = this.f5308d;
        if (j10 <= 0) {
            canvas.drawRect(rect.left, centerY, rect.right, i11, paint2);
        } else {
            Rect rect3 = this.f5307c;
            int i12 = rect3.left;
            int i13 = rect3.right;
            int max = Math.max(Math.max(rect.left, i13), rect2.right);
            int i14 = rect.right;
            if (max < i14) {
                canvas.drawRect(max, centerY, i14, i11, paint2);
            }
            int max2 = Math.max(i12, rect2.right);
            if (i13 > max2) {
                canvas.drawRect(max2, centerY, i13, i11, this.f5310f);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, centerY, rect2.right, i11, this.f5309e);
            }
            if (this.U != 0) {
                long[] jArr = this.V;
                jArr.getClass();
                boolean[] zArr = this.W;
                zArr.getClass();
                int i15 = this.f5318w;
                int i16 = i15 / 2;
                int i17 = 0;
                int i18 = 0;
                while (i18 < this.U) {
                    int min = Math.min(rect.width() - i15, Math.max(i17, ((int) ((rect.width() * y.i(jArr[i18], 0L, this.R)) / this.R)) - i16)) + rect.left;
                    if (zArr[i18]) {
                        paint = this.f5313q;
                    } else {
                        paint = this.f5312p;
                    }
                    canvas.drawRect(min, centerY, min + i15, i11, paint);
                    i18++;
                    i17 = i17;
                    i15 = i15;
                }
            }
        }
        if (this.R > 0) {
            int h = y.h(rect2.right, rect2.left, rect.right);
            int centerY2 = rect2.centerY();
            Drawable drawable = this.f5315s;
            if (drawable == null) {
                if (!this.P && !isFocused()) {
                    if (isEnabled()) {
                        i10 = this.f5319x;
                    } else {
                        i10 = this.f5320y;
                    }
                } else {
                    i10 = this.f5321z;
                }
                canvas.drawCircle(h, centerY2, (int) ((i10 * this.N) / 2.0f), this.f5314r);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.N)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.N)) / 2;
                drawable.setBounds(h - intrinsicWidth, centerY2 - intrinsicHeight, h + intrinsicWidth, centerY2 + intrinsicHeight);
                drawable.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.P && !z10) {
            f(false);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.R <= 0) {
            return;
        }
        if (y.f11361a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (d(positionIncrement)) {
                            d1 d1Var = this.E;
                            removeCallbacks(d1Var);
                            postDelayed(d1Var, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (d(positionIncrement)) {
                        }
                        break;
                }
            }
            if (this.P) {
                f(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        Rect rect;
        int i17 = i12 - i10;
        int i18 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i17 - getPaddingRight();
        if (this.O) {
            i14 = 0;
        } else {
            i14 = this.A;
        }
        int i19 = this.f5317v;
        int i20 = this.f5316t;
        int i21 = this.u;
        if (i19 == 1) {
            i15 = (i18 - getPaddingBottom()) - i21;
            i16 = ((i18 - getPaddingBottom()) - i20) - Math.max(i14 - (i20 / 2), 0);
        } else {
            i15 = (i18 - i21) / 2;
            i16 = (i18 - i20) / 2;
        }
        Rect rect2 = this.f5305a;
        rect2.set(paddingLeft, i15, paddingRight, i21 + i15);
        this.f5306b.set(rect2.left + i14, i16, rect2.right - i14, i20 + i16);
        if (y.f11361a >= 29 && ((rect = this.L) == null || rect.width() != i17 || this.L.height() != i18)) {
            Rect rect3 = new Rect(0, 0, i17, i18);
            this.L = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        g();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int i12 = this.u;
        if (mode == 0) {
            size = i12;
        } else if (mode != 1073741824) {
            size = Math.min(i12, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        Drawable drawable = this.f5315s;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        boolean z10;
        Drawable drawable = this.f5315s;
        if (drawable != null) {
            if (y.f11361a >= 23 && drawable.setLayoutDirection(i10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r3 != 3) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = false;
        if (isEnabled() && this.R > 0) {
            Point point = this.G;
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
            int i10 = point.x;
            int i11 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.f5308d;
            Rect rect2 = this.f5306b;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.P) {
                            if (i11 < this.B) {
                                int i12 = this.K;
                                rect.right = y.h(((i10 - i12) / 3) + i12, rect2.left, rect2.right);
                            } else {
                                this.K = i10;
                                rect.right = y.h(i10, rect2.left, rect2.right);
                            }
                            h(getScrubberPosition());
                            g();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.P) {
                    if (motionEvent.getAction() == 3) {
                        z10 = true;
                    }
                    f(z10);
                    return true;
                }
            } else {
                int i13 = i10;
                if (this.f5305a.contains(i13, i11)) {
                    rect.right = y.h(i13, rect2.left, rect2.right);
                    e(getScrubberPosition());
                    g();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.R <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (d(-getPositionIncrement())) {
                f(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (d(getPositionIncrement())) {
                f(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i10) {
        this.f5312p.setColor(i10);
        invalidate(this.f5305a);
    }

    public void setBufferedColor(int i10) {
        this.f5310f.setColor(i10);
        invalidate(this.f5305a);
    }

    @Override // androidx.media3.ui.e
    public void setBufferedPosition(long j10) {
        if (this.T == j10) {
            return;
        }
        this.T = j10;
        g();
    }

    @Override // androidx.media3.ui.e
    public void setDuration(long j10) {
        if (this.R == j10) {
            return;
        }
        this.R = j10;
        if (this.P && j10 == -9223372036854775807L) {
            f(true);
        }
        g();
    }

    @Override // android.view.View, androidx.media3.ui.e
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (this.P && !z10) {
            f(true);
        }
    }

    public void setKeyCountIncrement(int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.c(z10);
        this.I = i10;
        this.J = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        boolean z10;
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.c(z10);
        this.I = -1;
        this.J = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.f5313q.setColor(i10);
        invalidate(this.f5305a);
    }

    public void setPlayedColor(int i10) {
        this.f5309e.setColor(i10);
        invalidate(this.f5305a);
    }

    @Override // androidx.media3.ui.e
    public void setPosition(long j10) {
        if (this.S == j10) {
            return;
        }
        this.S = j10;
        setContentDescription(getProgressText());
        g();
    }

    public void setScrubberColor(int i10) {
        this.f5314r.setColor(i10);
        invalidate(this.f5305a);
    }

    public void setUnplayedColor(int i10) {
        this.f5311i.setColor(i10);
        invalidate(this.f5305a);
    }
}
