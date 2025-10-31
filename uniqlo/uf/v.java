package uf;

import android.R;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.stetho.websocket.CloseCodes;

/* compiled from: SwipeDismissTouchListener.java */
/* loaded from: classes2.dex */
public class v implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final int f32552a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32553b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32554c;

    /* renamed from: d, reason: collision with root package name */
    public final long f32555d;

    /* renamed from: e, reason: collision with root package name */
    public final View f32556e;

    /* renamed from: f, reason: collision with root package name */
    public final a f32557f;

    /* renamed from: i, reason: collision with root package name */
    public int f32558i = 1;

    /* renamed from: p, reason: collision with root package name */
    public float f32559p;

    /* renamed from: q, reason: collision with root package name */
    public float f32560q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f32561r;

    /* renamed from: s, reason: collision with root package name */
    public int f32562s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f32563t;
    public VelocityTracker u;

    /* renamed from: v, reason: collision with root package name */
    public float f32564v;

    /* compiled from: SwipeDismissTouchListener.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    public v(View view, h hVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f32552a = viewConfiguration.getScaledTouchSlop();
        this.f32553b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f32554c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f32555d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f32556e = view;
        this.f32563t = null;
        this.f32557f = hVar;
    }

    public final void a(float f10, float f11, r rVar) {
        float b9 = b();
        float f12 = f10 - b9;
        float alpha = this.f32556e.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.f32555d);
        ofFloat.addUpdateListener(new s(this, b9, f12, alpha, f11 - alpha));
        if (rVar != null) {
            ofFloat.addListener(rVar);
        }
        ofFloat.start();
    }

    public float b() {
        return this.f32556e.getTranslationX();
    }

    public void c(float f10) {
        this.f32556e.setTranslationX(f10);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        motionEvent.offsetLocation(this.f32564v, 0.0f);
        int i11 = this.f32558i;
        View view2 = this.f32556e;
        if (i11 < 2) {
            this.f32558i = view2.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            boolean z14 = true;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3 && this.u != null) {
                        a(0.0f, 1.0f, null);
                        this.u.recycle();
                        this.u = null;
                        this.f32564v = 0.0f;
                        this.f32559p = 0.0f;
                        this.f32560q = 0.0f;
                        this.f32561r = false;
                    }
                } else {
                    VelocityTracker velocityTracker = this.u;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                        float rawX = motionEvent.getRawX() - this.f32559p;
                        float rawY = motionEvent.getRawY() - this.f32560q;
                        float abs = Math.abs(rawX);
                        int i12 = this.f32552a;
                        if (abs > i12 && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                            this.f32561r = true;
                            if (rawX <= 0.0f) {
                                i12 = -i12;
                            }
                            this.f32562s = i12;
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            MotionEvent obtain = MotionEvent.obtain(motionEvent);
                            obtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                            view2.onTouchEvent(obtain);
                            obtain.recycle();
                        }
                        if (this.f32561r) {
                            this.f32564v = rawX;
                            c(rawX - this.f32562s);
                            view2.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX) * 2.0f) / this.f32558i))));
                            return true;
                        }
                    }
                }
            } else if (this.u != null) {
                float rawX2 = motionEvent.getRawX() - this.f32559p;
                this.u.addMovement(motionEvent);
                this.u.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE);
                float xVelocity = this.u.getXVelocity();
                float abs2 = Math.abs(xVelocity);
                float abs3 = Math.abs(this.u.getYVelocity());
                if (Math.abs(rawX2) > this.f32558i / 2 && this.f32561r) {
                    if (rawX2 > 0.0f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if (this.f32553b <= abs2 && abs2 <= this.f32554c && abs3 < abs2 && abs3 < abs2 && this.f32561r) {
                    if (xVelocity < 0.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (rawX2 < 0.0f) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11 == z12) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (this.u.getXVelocity() <= 0.0f) {
                        z14 = false;
                    }
                    boolean z15 = z14;
                    z14 = z13;
                    z10 = z15;
                } else {
                    z10 = false;
                    z14 = false;
                }
                if (z14) {
                    if (z10) {
                        i10 = this.f32558i;
                    } else {
                        i10 = -this.f32558i;
                    }
                    a(i10, 0.0f, new r(this));
                } else if (this.f32561r) {
                    a(0.0f, 1.0f, null);
                }
                VelocityTracker velocityTracker2 = this.u;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                this.u = null;
                this.f32564v = 0.0f;
                this.f32559p = 0.0f;
                this.f32560q = 0.0f;
                this.f32561r = false;
            }
            return false;
        }
        this.f32559p = motionEvent.getRawX();
        this.f32560q = motionEvent.getRawY();
        this.f32557f.getClass();
        VelocityTracker obtain2 = VelocityTracker.obtain();
        this.u = obtain2;
        obtain2.addMovement(motionEvent);
        return false;
    }
}
