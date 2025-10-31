package fc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: HeaderBehavior.java */
/* loaded from: classes2.dex */
public abstract class f<V extends View> extends h<V> {

    /* renamed from: c, reason: collision with root package name */
    public a f13737c;

    /* renamed from: d, reason: collision with root package name */
    public OverScroller f13738d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13739e;

    /* renamed from: f, reason: collision with root package name */
    public int f13740f;

    /* renamed from: i, reason: collision with root package name */
    public int f13741i;

    /* renamed from: p, reason: collision with root package name */
    public int f13742p;

    /* renamed from: q, reason: collision with root package name */
    public VelocityTracker f13743q;

    /* compiled from: HeaderBehavior.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final CoordinatorLayout f13744a;

        /* renamed from: b, reason: collision with root package name */
        public final V f13745b;

        public a(CoordinatorLayout coordinatorLayout, V v4) {
            this.f13744a = coordinatorLayout;
            this.f13745b = v4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar;
            OverScroller overScroller;
            V v4 = this.f13745b;
            if (v4 != null && (overScroller = (fVar = f.this).f13738d) != null) {
                boolean computeScrollOffset = overScroller.computeScrollOffset();
                CoordinatorLayout coordinatorLayout = this.f13744a;
                if (computeScrollOffset) {
                    fVar.F(coordinatorLayout, v4, fVar.f13738d.getCurrY());
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.m(v4, this);
                    return;
                }
                fVar.D(v4, coordinatorLayout);
            }
        }
    }

    public f() {
        this.f13740f = -1;
        this.f13742p = -1;
    }

    public int A(@NonNull V v4) {
        return -v4.getHeight();
    }

    public int B(@NonNull V v4) {
        return v4.getHeight();
    }

    public int C() {
        return x();
    }

    public int E(CoordinatorLayout coordinatorLayout, V v4, int i10, int i11, int i12) {
        int j10;
        int x10 = x();
        if (i11 != 0 && x10 >= i11 && x10 <= i12 && x10 != (j10 = fe.b.j(i10, i11, i12))) {
            i iVar = this.f13751a;
            if (iVar != null) {
                iVar.b(j10);
            } else {
                this.f13752b = j10;
            }
            return x10 - j10;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        E(coordinatorLayout, view, i10, Integer.MIN_VALUE, a.e.API_PRIORITY_OTHER);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        int findPointerIndex;
        if (this.f13742p < 0) {
            this.f13742p = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f13739e) {
            int i10 = this.f13740f;
            if (i10 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y10 - this.f13741i) > this.f13742p) {
                this.f13741i = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f13740f = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (z(v4) && coordinatorLayout.p(v4, x10, y11)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f13739e = z10;
            if (z10) {
                this.f13741i = y11;
                this.f13740f = motionEvent.getPointerId(0);
                if (this.f13743q == null) {
                    this.f13743q = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f13738d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f13738d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f13743q;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        if (motionEvent.getActionIndex() == 0) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        this.f13740f = motionEvent.getPointerId(i10);
                        this.f13741i = (int) (motionEvent.getY(i10) + 0.5f);
                    }
                }
            } else {
                int findPointerIndex = motionEvent.findPointerIndex(this.f13740f);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y10 = (int) motionEvent.getY(findPointerIndex);
                int i11 = this.f13741i - y10;
                this.f13741i = y10;
                E(coordinatorLayout, v4, C() - i11, A(v4), 0);
            }
            z10 = false;
            velocityTracker2 = this.f13743q;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (!this.f13739e && !z10) {
                return false;
            }
        }
        VelocityTracker velocityTracker3 = this.f13743q;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f13743q.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE);
            float yVelocity = this.f13743q.getYVelocity(this.f13740f);
            int i12 = -B(v4);
            a aVar = this.f13737c;
            if (aVar != null) {
                v4.removeCallbacks(aVar);
                this.f13737c = null;
            }
            if (this.f13738d == null) {
                this.f13738d = new OverScroller(v4.getContext());
            }
            this.f13738d.fling(0, x(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.f13738d.computeScrollOffset()) {
                a aVar2 = new a(coordinatorLayout, v4);
                this.f13737c = aVar2;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.m(v4, aVar2);
            } else {
                D(v4, coordinatorLayout);
            }
            z10 = true;
            this.f13739e = false;
            this.f13740f = -1;
            velocityTracker = this.f13743q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f13743q = null;
            }
            velocityTracker2 = this.f13743q;
            if (velocityTracker2 != null) {
            }
            return !this.f13739e ? true : true;
        }
        z10 = false;
        this.f13739e = false;
        this.f13740f = -1;
        velocityTracker = this.f13743q;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f13743q;
        if (velocityTracker2 != null) {
        }
        if (!this.f13739e) {
        }
    }

    public boolean z(V v4) {
        return false;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13740f = -1;
        this.f13742p = -1;
    }

    public void D(View view, CoordinatorLayout coordinatorLayout) {
    }
}
