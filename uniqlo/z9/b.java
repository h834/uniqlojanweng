package z9;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ImageView;
import com.facebook.stetho.websocket.CloseCodes;
import z9.k;

/* compiled from: CustomGestureDetector.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f38178a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f38179b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f38180c;

    /* renamed from: d, reason: collision with root package name */
    public VelocityTracker f38181d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f38182e;

    /* renamed from: f, reason: collision with root package name */
    public float f38183f;

    /* renamed from: g, reason: collision with root package name */
    public float f38184g;
    public final float h;

    /* renamed from: i, reason: collision with root package name */
    public final float f38185i;

    /* renamed from: j, reason: collision with root package name */
    public final c f38186j;

    public b(Context context, k.a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f38185i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        this.f38186j = aVar;
        this.f38180c = new ScaleGestureDetector(context, new a(this));
    }

    public final void a(MotionEvent motionEvent) {
        float x10;
        float y10;
        float x11;
        float y11;
        int i10;
        int i11;
        int i12;
        int i13;
        float x12;
        float y12;
        int i14;
        boolean z10;
        int action = motionEvent.getAction() & 255;
        int i15 = 0;
        if (action != 0) {
            int i16 = 1;
            c cVar = this.f38186j;
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 6) {
                            int action2 = (motionEvent.getAction() & 65280) >> 8;
                            if (motionEvent.getPointerId(action2) == this.f38178a) {
                                if (action2 != 0) {
                                    i16 = 0;
                                }
                                this.f38178a = motionEvent.getPointerId(i16);
                                this.f38183f = motionEvent.getX(i16);
                                this.f38184g = motionEvent.getY(i16);
                            }
                        }
                    } else {
                        this.f38178a = -1;
                        VelocityTracker velocityTracker = this.f38181d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f38181d = null;
                        }
                    }
                } else {
                    try {
                        x12 = motionEvent.getX(this.f38179b);
                    } catch (Exception unused) {
                        x12 = motionEvent.getX();
                    }
                    try {
                        y12 = motionEvent.getY(this.f38179b);
                    } catch (Exception unused2) {
                        y12 = motionEvent.getY();
                    }
                    float f10 = x12 - this.f38183f;
                    float f11 = y12 - this.f38184g;
                    if (!this.f38182e) {
                        if (Math.sqrt((f11 * f11) + (f10 * f10)) >= this.h) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.f38182e = z10;
                    }
                    if (this.f38182e) {
                        k kVar = k.this;
                        if (!kVar.f38196r.f38180c.isInProgress()) {
                            kVar.u.postTranslate(f10, f11);
                            kVar.a();
                            ViewParent parent = kVar.f38194p.getParent();
                            if (kVar.f38192f && !kVar.f38196r.f38180c.isInProgress() && !kVar.f38193i) {
                                int i17 = kVar.B;
                                if ((i17 == 2 || ((i17 == 0 && f10 >= 1.0f) || ((i17 == 1 && f10 <= -1.0f) || (((i14 = kVar.C) == 0 && f11 >= 1.0f) || (i14 == 1 && f11 <= -1.0f))))) && parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(false);
                                }
                            } else if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        this.f38183f = x12;
                        this.f38184g = y12;
                        VelocityTracker velocityTracker2 = this.f38181d;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.f38178a = -1;
                if (this.f38182e && this.f38181d != null) {
                    try {
                        x11 = motionEvent.getX(this.f38179b);
                    } catch (Exception unused3) {
                        x11 = motionEvent.getX();
                    }
                    this.f38183f = x11;
                    try {
                        y11 = motionEvent.getY(this.f38179b);
                    } catch (Exception unused4) {
                        y11 = motionEvent.getY();
                    }
                    this.f38184g = y11;
                    this.f38181d.addMovement(motionEvent);
                    this.f38181d.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE);
                    float xVelocity = this.f38181d.getXVelocity();
                    float yVelocity = this.f38181d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f38185i) {
                        k kVar2 = k.this;
                        k.f fVar = new k.f(kVar2.f38194p.getContext());
                        kVar2.A = fVar;
                        ImageView imageView = kVar2.f38194p;
                        int width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
                        int height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
                        int i18 = (int) (-xVelocity);
                        int i19 = (int) (-yVelocity);
                        RectF c10 = kVar2.c();
                        if (c10 != null) {
                            int round = Math.round(-c10.left);
                            float f12 = width;
                            if (f12 < c10.width()) {
                                i10 = Math.round(c10.width() - f12);
                                i11 = 0;
                            } else {
                                i10 = round;
                                i11 = i10;
                            }
                            int round2 = Math.round(-c10.top);
                            float f13 = height;
                            if (f13 < c10.height()) {
                                i12 = Math.round(c10.height() - f13);
                                i13 = 0;
                            } else {
                                i12 = round2;
                                i13 = i12;
                            }
                            fVar.f38215b = round;
                            fVar.f38216c = round2;
                            if (round != i10 || round2 != i12) {
                                fVar.f38214a.fling(round, round2, i18, i19, i11, i10, i13, i12, 0, 0);
                            }
                        }
                        imageView.post(kVar2.A);
                    }
                }
                VelocityTracker velocityTracker3 = this.f38181d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f38181d = null;
                }
            }
        } else {
            this.f38178a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f38181d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            try {
                x10 = motionEvent.getX(this.f38179b);
            } catch (Exception unused5) {
                x10 = motionEvent.getX();
            }
            this.f38183f = x10;
            try {
                y10 = motionEvent.getY(this.f38179b);
            } catch (Exception unused6) {
                y10 = motionEvent.getY();
            }
            this.f38184g = y10;
            this.f38182e = false;
        }
        int i20 = this.f38178a;
        if (i20 != -1) {
            i15 = i20;
        }
        this.f38179b = motionEvent.findPointerIndex(i15);
    }
}
