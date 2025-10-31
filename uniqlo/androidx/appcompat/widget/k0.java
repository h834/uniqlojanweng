package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* compiled from: ForwardingListener.java */
/* loaded from: classes.dex */
public abstract class k0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f2618a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2619b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2620c;

    /* renamed from: d, reason: collision with root package name */
    public final View f2621d;

    /* renamed from: e, reason: collision with root package name */
    public a f2622e;

    /* renamed from: f, reason: collision with root package name */
    public b f2623f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2624i;

    /* renamed from: p, reason: collision with root package name */
    public int f2625p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f2626q = new int[2];

    /* compiled from: ForwardingListener.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = k0.this.f2621d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* compiled from: ForwardingListener.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k0 k0Var = k0.this;
            k0Var.a();
            View view = k0Var.f2621d;
            if (view.isEnabled() && !view.isLongClickable() && k0Var.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(obtain);
                obtain.recycle();
                k0Var.f2624i = true;
            }
        }
    }

    public k0(View view) {
        this.f2621d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2618a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2619b = tapTimeout;
        this.f2620c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b bVar = this.f2623f;
        View view = this.f2621d;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f2622e;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    public abstract n.f b();

    public abstract boolean c();

    public boolean d() {
        n.f b9 = b();
        if (b9 != null && b9.a()) {
            b9.dismiss();
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r4 != 3) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        i0 i10;
        boolean z14;
        boolean z15 = this.f2624i;
        View view2 = this.f2621d;
        if (z15) {
            n.f b9 = b();
            if (b9 != null && b9.a() && (i10 = b9.i()) != null && i10.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f2626q;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                i10.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean b10 = i10.b(obtainNoHistory, this.f2625p);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1 && actionMasked != 3) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (b10 && z14) {
                    z13 = true;
                    if (z13 && d()) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                }
            }
            z13 = false;
            if (z13) {
            }
            z11 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f2625p);
                            if (findPointerIndex >= 0) {
                                float x10 = motionEvent.getX(findPointerIndex);
                                float y10 = motionEvent.getY(findPointerIndex);
                                float f10 = this.f2618a;
                                float f11 = -f10;
                                if (x10 >= f11 && y10 >= f11 && x10 < (view2.getRight() - view2.getLeft()) + f10 && y10 < (view2.getBottom() - view2.getTop()) + f10) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    z10 = true;
                                    if (!z10 && c()) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                        view2.onTouchEvent(obtain);
                                        obtain.recycle();
                                    }
                                }
                            }
                        }
                    }
                    a();
                } else {
                    this.f2625p = motionEvent.getPointerId(0);
                    if (this.f2622e == null) {
                        this.f2622e = new a();
                    }
                    view2.postDelayed(this.f2622e, this.f2619b);
                    if (this.f2623f == null) {
                        this.f2623f = new b();
                    }
                    view2.postDelayed(this.f2623f, this.f2620c);
                }
            }
            z10 = false;
            if (!z10) {
            }
            z11 = false;
            if (z11) {
            }
        }
        this.f2624i = z11;
        if (z11 || z15) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f2624i = false;
        this.f2625p = -1;
        a aVar = this.f2622e;
        if (aVar != null) {
            this.f2621d.removeCallbacks(aVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
