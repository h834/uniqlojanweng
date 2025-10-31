package g1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.Arrays;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ViewDragHelper.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: v, reason: collision with root package name */
    public static final a f14525v = new a();

    /* renamed from: a, reason: collision with root package name */
    public int f14526a;

    /* renamed from: b, reason: collision with root package name */
    public int f14527b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f14529d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f14530e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f14531f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f14532g;
    public int[] h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f14533i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f14534j;

    /* renamed from: k, reason: collision with root package name */
    public int f14535k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f14536l;

    /* renamed from: m, reason: collision with root package name */
    public final float f14537m;

    /* renamed from: n, reason: collision with root package name */
    public final float f14538n;

    /* renamed from: o, reason: collision with root package name */
    public final int f14539o;

    /* renamed from: p, reason: collision with root package name */
    public final OverScroller f14540p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0193c f14541q;

    /* renamed from: r, reason: collision with root package name */
    public View f14542r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14543s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f14544t;

    /* renamed from: c, reason: collision with root package name */
    public int f14528c = -1;
    public final b u = new b();

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.p(0);
        }
    }

    public c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0193c abstractC0193c) {
        if (viewGroup != null) {
            if (abstractC0193c != null) {
                this.f14544t = viewGroup;
                this.f14541q = abstractC0193c;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.f14539o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.f14527b = viewConfiguration.getScaledTouchSlop();
                this.f14537m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f14538n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f14540p = new OverScroller(context, f14525v);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final void a() {
        this.f14528c = -1;
        float[] fArr = this.f14529d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f14530e, 0.0f);
            Arrays.fill(this.f14531f, 0.0f);
            Arrays.fill(this.f14532g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.f14533i, 0);
            Arrays.fill(this.f14534j, 0);
            this.f14535k = 0;
        }
        VelocityTracker velocityTracker = this.f14536l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14536l = null;
        }
    }

    public final void b(@NonNull View view, int i10) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f14544t;
        if (parent == viewGroup) {
            this.f14542r = view;
            this.f14528c = i10;
            this.f14541q.e(view, i10);
            p(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
    }

    public final boolean c(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.h[i10] & i11) != i11 || (0 & i11) == 0 || (this.f14534j[i10] & i11) == i11 || (this.f14533i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f14527b;
        if (abs <= i12 && abs2 <= i12) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f14541q.getClass();
        }
        if ((this.f14533i[i10] & i11) != 0 || abs <= this.f14527b) {
            return false;
        }
        return true;
    }

    public final boolean d(View view, float f10, float f11) {
        boolean z10;
        boolean z11;
        if (view == null) {
            return false;
        }
        AbstractC0193c abstractC0193c = this.f14541q;
        if (abstractC0193c.c(view) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (abstractC0193c.d(view) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11) {
            float f12 = (f11 * f11) + (f10 * f10);
            int i10 = this.f14527b;
            if (f12 <= i10 * i10) {
                return false;
            }
            return true;
        }
        if (z10) {
            if (Math.abs(f10) <= this.f14527b) {
                return false;
            }
            return true;
        }
        if (!z11 || Math.abs(f11) <= this.f14527b) {
            return false;
        }
        return true;
    }

    public final void e(int i10) {
        float[] fArr = this.f14529d;
        if (fArr != null) {
            int i11 = this.f14535k;
            boolean z10 = true;
            int i12 = 1 << i10;
            if ((i12 & i11) == 0) {
                z10 = false;
            }
            if (z10) {
                fArr[i10] = 0.0f;
                this.f14530e[i10] = 0.0f;
                this.f14531f[i10] = 0.0f;
                this.f14532g[i10] = 0.0f;
                this.h[i10] = 0;
                this.f14533i[i10] = 0;
                this.f14534j[i10] = 0;
                this.f14535k = (~i12) & i11;
            }
        }
    }

    public final int f(int i10, int i11, int i12) {
        int abs;
        if (i10 == 0) {
            return 0;
        }
        float width = this.f14544t.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs2 = Math.abs(i11);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    public final boolean g() {
        if (this.f14526a == 2) {
            OverScroller overScroller = this.f14540p;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f14542r.getLeft();
            int top = currY - this.f14542r.getTop();
            if (left != 0) {
                View view = this.f14542r;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f14542r;
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f14541q.g(this.f14542r, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f14544t.post(this.u);
            }
        }
        if (this.f14526a != 2) {
            return false;
        }
        return true;
    }

    public final View h(int i10, int i11) {
        ViewGroup viewGroup = this.f14544t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f14541q.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f14542r.getLeft();
        int top = this.f14542r.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f14540p;
        int i16 = 0;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f14542r;
        int i17 = (int) this.f14538n;
        int i18 = (int) this.f14537m;
        int abs = Math.abs(i12);
        if (abs < i17) {
            i12 = 0;
        } else if (abs > i18) {
            if (i12 > 0) {
                i12 = i18;
            } else {
                i12 = -i18;
            }
        }
        int abs2 = Math.abs(i13);
        if (abs2 >= i17) {
            if (abs2 > i18) {
                if (i13 > 0) {
                    i13 = i18;
                } else {
                    i16 = -i18;
                }
            }
            int abs3 = Math.abs(i14);
            int abs4 = Math.abs(i15);
            int abs5 = Math.abs(i12);
            int abs6 = Math.abs(i13);
            int i19 = abs5 + abs6;
            int i20 = abs3 + abs4;
            if (i12 == 0) {
                f10 = abs5;
                f11 = i19;
            } else {
                f10 = abs3;
                f11 = i20;
            }
            float f14 = f10 / f11;
            if (i13 == 0) {
                f12 = abs6;
                f13 = i19;
            } else {
                f12 = abs4;
                f13 = i20;
            }
            float f15 = f12 / f13;
            AbstractC0193c abstractC0193c = this.f14541q;
            overScroller.startScroll(left, top, i14, i15, (int) ((f(i15, i13, abstractC0193c.d(view)) * f15) + (f(i14, i12, abstractC0193c.c(view)) * f14)));
            p(2);
            return true;
        }
        i13 = i16;
        int abs32 = Math.abs(i14);
        int abs42 = Math.abs(i15);
        int abs52 = Math.abs(i12);
        int abs62 = Math.abs(i13);
        int i192 = abs52 + abs62;
        int i202 = abs32 + abs42;
        if (i12 == 0) {
        }
        float f142 = f10 / f11;
        if (i13 == 0) {
        }
        float f152 = f12 / f13;
        AbstractC0193c abstractC0193c2 = this.f14541q;
        overScroller.startScroll(left, top, i14, i15, (int) ((f(i15, i13, abstractC0193c2.d(view)) * f152) + (f(i14, i12, abstractC0193c2.c(view)) * f142)));
        p(2);
        return true;
    }

    public final boolean j(int i10) {
        boolean z10;
        if ((this.f14535k & (1 << i10)) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f14536l == null) {
            this.f14536l = VelocityTracker.obtain();
        }
        this.f14536l.addMovement(motionEvent);
        int i11 = 0;
        AbstractC0193c abstractC0193c = this.f14541q;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f14526a == 1 && pointerId == this.f14528c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i11 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i11);
                                            if (pointerId2 != this.f14528c) {
                                                View h = h((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                                                View view = this.f14542r;
                                                if (h == view && t(view, pointerId2)) {
                                                    i10 = this.f14528c;
                                                    break;
                                                }
                                            }
                                            i11++;
                                        } else {
                                            i10 = -1;
                                            break;
                                        }
                                    }
                                    if (i10 == -1) {
                                        l();
                                    }
                                }
                                e(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x10 = motionEvent.getX(actionIndex);
                        float y10 = motionEvent.getY(actionIndex);
                        n(x10, y10, pointerId3);
                        if (this.f14526a == 0) {
                            t(h((int) x10, (int) y10), pointerId3);
                            if ((this.h[pointerId3] & 0) != 0) {
                                abstractC0193c.getClass();
                                return;
                            }
                            return;
                        }
                        int i12 = (int) x10;
                        int i13 = (int) y10;
                        View view2 = this.f14542r;
                        if (view2 != null && i12 >= view2.getLeft() && i12 < view2.getRight() && i13 >= view2.getTop() && i13 < view2.getBottom()) {
                            i11 = 1;
                        }
                        if (i11 != 0) {
                            t(this.f14542r, pointerId3);
                            return;
                        }
                        return;
                    }
                    if (this.f14526a == 1) {
                        this.f14543s = true;
                        abstractC0193c.h(this.f14542r, 0.0f, 0.0f);
                        this.f14543s = false;
                        if (this.f14526a == 1) {
                            p(0);
                        }
                    }
                    a();
                    return;
                }
                if (this.f14526a == 1) {
                    if (j(this.f14528c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f14528c);
                        float x11 = motionEvent.getX(findPointerIndex);
                        float y11 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f14531f;
                        int i14 = this.f14528c;
                        int i15 = (int) (x11 - fArr[i14]);
                        int i16 = (int) (y11 - this.f14532g[i14]);
                        int left = this.f14542r.getLeft() + i15;
                        int top = this.f14542r.getTop() + i16;
                        int left2 = this.f14542r.getLeft();
                        int top2 = this.f14542r.getTop();
                        if (i15 != 0) {
                            left = abstractC0193c.a(this.f14542r, left);
                            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                            this.f14542r.offsetLeftAndRight(left - left2);
                        }
                        if (i16 != 0) {
                            top = abstractC0193c.b(this.f14542r, top);
                            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                            this.f14542r.offsetTopAndBottom(top - top2);
                        }
                        if (i15 != 0 || i16 != 0) {
                            abstractC0193c.g(this.f14542r, left, top);
                        }
                        o(motionEvent);
                        return;
                    }
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                while (i11 < pointerCount2) {
                    int pointerId4 = motionEvent.getPointerId(i11);
                    if (j(pointerId4)) {
                        float x12 = motionEvent.getX(i11);
                        float y12 = motionEvent.getY(i11);
                        float f10 = x12 - this.f14529d[pointerId4];
                        float f11 = y12 - this.f14530e[pointerId4];
                        m(f10, f11, pointerId4);
                        if (this.f14526a != 1) {
                            View h10 = h((int) x12, (int) y12);
                            if (d(h10, f10, f11) && t(h10, pointerId4)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i11++;
                }
                o(motionEvent);
                return;
            }
            if (this.f14526a == 1) {
                l();
            }
            a();
            return;
        }
        float x13 = motionEvent.getX();
        float y13 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View h11 = h((int) x13, (int) y13);
        n(x13, y13, pointerId5);
        t(h11, pointerId5);
        if ((this.h[pointerId5] & 0) != 0) {
            abstractC0193c.getClass();
        }
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f14536l;
        float f10 = this.f14537m;
        velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, f10);
        float xVelocity = this.f14536l.getXVelocity(this.f14528c);
        float abs = Math.abs(xVelocity);
        float f11 = this.f14538n;
        float f12 = 0.0f;
        if (abs < f11) {
            xVelocity = 0.0f;
        } else if (abs > f10) {
            if (xVelocity > 0.0f) {
                xVelocity = f10;
            } else {
                xVelocity = -f10;
            }
        }
        float yVelocity = this.f14536l.getYVelocity(this.f14528c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f11) {
            if (abs2 > f10) {
                if (yVelocity <= 0.0f) {
                    f10 = -f10;
                }
                f12 = f10;
            } else {
                f12 = yVelocity;
            }
        }
        this.f14543s = true;
        this.f14541q.h(this.f14542r, xVelocity, f12);
        this.f14543s = false;
        if (this.f14526a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void m(float f10, float f11, int i10) {
        boolean c10 = c(f10, f11, i10, 1);
        boolean z10 = c10;
        if (c(f11, f10, i10, 4)) {
            z10 = (c10 ? 1 : 0) | 4;
        }
        boolean z11 = z10;
        if (c(f10, f11, i10, 2)) {
            z11 = (z10 ? 1 : 0) | 2;
        }
        ?? r02 = z11;
        if (c(f11, f10, i10, 8)) {
            r02 = (z11 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f14533i;
            iArr[i10] = iArr[i10] | r02;
            this.f14541q.getClass();
        }
    }

    public final void n(float f10, float f11, int i10) {
        float[] fArr = this.f14529d;
        int i11 = 0;
        if (fArr == null || fArr.length <= i10) {
            int i12 = i10 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f14530e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f14531f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f14532g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f14533i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f14534j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f14529d = fArr2;
            this.f14530e = fArr3;
            this.f14531f = fArr4;
            this.f14532g = fArr5;
            this.h = iArr;
            this.f14533i = iArr2;
            this.f14534j = iArr3;
        }
        float[] fArr9 = this.f14529d;
        this.f14531f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f14530e;
        this.f14532g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.h;
        int i13 = (int) f10;
        int i14 = (int) f11;
        ViewGroup viewGroup = this.f14544t;
        int left = viewGroup.getLeft();
        int i15 = this.f14539o;
        if (i13 < left + i15) {
            i11 = 1;
        }
        if (i14 < viewGroup.getTop() + i15) {
            i11 |= 4;
        }
        if (i13 > viewGroup.getRight() - i15) {
            i11 |= 2;
        }
        if (i14 > viewGroup.getBottom() - i15) {
            i11 |= 8;
        }
        iArr7[i10] = i11;
        this.f14535k |= 1 << i10;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (j(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f14531f[pointerId] = x10;
                this.f14532g[pointerId] = y10;
            }
        }
    }

    public final void p(int i10) {
        this.f14544t.removeCallbacks(this.u);
        if (this.f14526a != i10) {
            this.f14526a = i10;
            this.f14541q.f(i10);
            if (this.f14526a == 0) {
                this.f14542r = null;
            }
        }
    }

    public final boolean q(int i10, int i11) {
        if (this.f14543s) {
            return i(i10, i11, (int) this.f14536l.getXVelocity(this.f14528c), (int) this.f14536l.getYVelocity(this.f14528c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d2, code lost:
    
        if (r13 != r12) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(@NonNull MotionEvent motionEvent) {
        boolean z10;
        View h;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f14536l == null) {
            this.f14536l = VelocityTracker.obtain();
        }
        this.f14536l.addMovement(motionEvent);
        AbstractC0193c abstractC0193c = this.f14541q;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                e(motionEvent.getPointerId(actionIndex));
                            }
                        } else {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x10 = motionEvent.getX(actionIndex);
                            float y10 = motionEvent.getY(actionIndex);
                            n(x10, y10, pointerId);
                            int i10 = this.f14526a;
                            if (i10 == 0) {
                                if ((this.h[pointerId] & 0) != 0) {
                                    abstractC0193c.getClass();
                                }
                            } else if (i10 == 2 && (h = h((int) x10, (int) y10)) == this.f14542r) {
                                t(h, pointerId);
                            }
                        }
                    }
                } else if (this.f14529d != null && this.f14530e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i11 = 0; i11 < pointerCount; i11++) {
                        int pointerId2 = motionEvent.getPointerId(i11);
                        if (j(pointerId2)) {
                            float x11 = motionEvent.getX(i11);
                            float y11 = motionEvent.getY(i11);
                            float f10 = x11 - this.f14529d[pointerId2];
                            float f11 = y11 - this.f14530e[pointerId2];
                            View h10 = h((int) x11, (int) y11);
                            if (h10 != null && d(h10, f10, f11)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                int left = h10.getLeft();
                                int a10 = abstractC0193c.a(h10, ((int) f10) + left);
                                int top = h10.getTop();
                                int b9 = abstractC0193c.b(h10, ((int) f11) + top);
                                int c10 = abstractC0193c.c(h10);
                                int d5 = abstractC0193c.d(h10);
                                if (c10 != 0) {
                                    if (c10 > 0) {
                                    }
                                }
                                if (d5 == 0) {
                                    break;
                                }
                                if (d5 > 0 && b9 == top) {
                                    break;
                                }
                            }
                            m(f10, f11, pointerId2);
                            if (this.f14526a == 1) {
                                break;
                            }
                            if (z10 && t(h10, pointerId2)) {
                                break;
                            }
                        }
                    }
                    o(motionEvent);
                }
            }
            a();
        } else {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            n(x12, y12, pointerId3);
            View h11 = h((int) x12, (int) y12);
            if (h11 == this.f14542r && this.f14526a == 2) {
                t(h11, pointerId3);
            }
            if ((this.h[pointerId3] & 0) != 0) {
                abstractC0193c.getClass();
            }
        }
        if (this.f14526a == 1) {
            return true;
        }
        return false;
    }

    public final boolean s(@NonNull View view, int i10, int i11) {
        this.f14542r = view;
        this.f14528c = -1;
        boolean i12 = i(i10, i11, 0, 0);
        if (!i12 && this.f14526a == 0 && this.f14542r != null) {
            this.f14542r = null;
        }
        return i12;
    }

    public final boolean t(View view, int i10) {
        if (view == this.f14542r && this.f14528c == i10) {
            return true;
        }
        if (view != null && this.f14541q.i(view, i10)) {
            this.f14528c = i10;
            b(view, i10);
            return true;
        }
        return false;
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: g1.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0193c {
        public int a(@NonNull View view, int i10) {
            return 0;
        }

        public abstract int b(@NonNull View view, int i10);

        public int c(@NonNull View view) {
            return 0;
        }

        public int d(@NonNull View view) {
            return 0;
        }

        public abstract void g(@NonNull View view, int i10, int i11);

        public abstract void h(@NonNull View view, float f10, float f11);

        public abstract boolean i(@NonNull View view, int i10);

        public void f(int i10) {
        }

        public void e(@NonNull View view, int i10) {
        }
    }
}
