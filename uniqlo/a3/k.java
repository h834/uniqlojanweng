package a3;

import a3.d;
import a3.j;
import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: TouchTracker.java */
/* loaded from: classes.dex */
public final class k extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* renamed from: c, reason: collision with root package name */
    public final a f244c;

    /* renamed from: e, reason: collision with root package name */
    public final GestureDetector f246e;

    /* renamed from: a, reason: collision with root package name */
    public final PointF f242a = new PointF();

    /* renamed from: b, reason: collision with root package name */
    public final PointF f243b = new PointF();

    /* renamed from: d, reason: collision with root package name */
    public final float f245d = 25.0f;

    /* renamed from: f, reason: collision with root package name */
    public volatile float f247f = 3.1415927f;

    /* compiled from: TouchTracker.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public k(Context context, j.a aVar) {
        this.f244c = aVar;
        this.f246e = new GestureDetector(context, this);
    }

    @Override // a3.d.a
    public final void a(float f10, float[] fArr) {
        this.f247f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f242a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f242a.x) / this.f245d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f242a;
        float f12 = (y10 - pointF.y) / this.f245d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d5 = this.f247f;
        float cos = (float) Math.cos(d5);
        float sin = (float) Math.sin(d5);
        PointF pointF2 = this.f243b;
        pointF2.x -= (cos * x10) - (sin * f12);
        float f13 = (cos * f12) + (sin * x10) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        a aVar = this.f244c;
        PointF pointF3 = this.f243b;
        j.a aVar2 = (j.a) aVar;
        synchronized (aVar2) {
            float f14 = pointF3.y;
            aVar2.f237i = f14;
            Matrix.setRotateM(aVar2.f235e, 0, -f14, (float) Math.cos(aVar2.f238p), (float) Math.sin(aVar2.f238p), 0.0f);
            Matrix.setRotateM(aVar2.f236f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return j.this.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f246e.onTouchEvent(motionEvent);
    }
}
