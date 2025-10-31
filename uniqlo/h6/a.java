package h6;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* compiled from: Keyframe.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final u5.c f15572a;

    /* renamed from: b, reason: collision with root package name */
    public final T f15573b;

    /* renamed from: c, reason: collision with root package name */
    public T f15574c;

    /* renamed from: d, reason: collision with root package name */
    public final Interpolator f15575d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15576e;

    /* renamed from: f, reason: collision with root package name */
    public Float f15577f;

    /* renamed from: g, reason: collision with root package name */
    public float f15578g;
    public float h;

    /* renamed from: i, reason: collision with root package name */
    public int f15579i;

    /* renamed from: j, reason: collision with root package name */
    public int f15580j;

    /* renamed from: k, reason: collision with root package name */
    public float f15581k;

    /* renamed from: l, reason: collision with root package name */
    public float f15582l;

    /* renamed from: m, reason: collision with root package name */
    public PointF f15583m;

    /* renamed from: n, reason: collision with root package name */
    public PointF f15584n;

    public a(u5.c cVar, T t7, T t10, Interpolator interpolator, float f10, Float f11) {
        this.f15578g = -3987645.8f;
        this.h = -3987645.8f;
        this.f15579i = 784923401;
        this.f15580j = 784923401;
        this.f15581k = Float.MIN_VALUE;
        this.f15582l = Float.MIN_VALUE;
        this.f15583m = null;
        this.f15584n = null;
        this.f15572a = cVar;
        this.f15573b = t7;
        this.f15574c = t10;
        this.f15575d = interpolator;
        this.f15576e = f10;
        this.f15577f = f11;
    }

    public final float a() {
        u5.c cVar = this.f15572a;
        if (cVar == null) {
            return 1.0f;
        }
        if (this.f15582l == Float.MIN_VALUE) {
            if (this.f15577f == null) {
                this.f15582l = 1.0f;
            } else {
                this.f15582l = ((this.f15577f.floatValue() - this.f15576e) / (cVar.f32060l - cVar.f32059k)) + b();
            }
        }
        return this.f15582l;
    }

    public final float b() {
        u5.c cVar = this.f15572a;
        if (cVar == null) {
            return 0.0f;
        }
        if (this.f15581k == Float.MIN_VALUE) {
            float f10 = cVar.f32059k;
            this.f15581k = (this.f15576e - f10) / (cVar.f32060l - f10);
        }
        return this.f15581k;
    }

    public final boolean c() {
        if (this.f15575d == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f15573b + ", endValue=" + this.f15574c + ", startFrame=" + this.f15576e + ", endFrame=" + this.f15577f + ", interpolator=" + this.f15575d + '}';
    }

    public a(T t7) {
        this.f15578g = -3987645.8f;
        this.h = -3987645.8f;
        this.f15579i = 784923401;
        this.f15580j = 784923401;
        this.f15581k = Float.MIN_VALUE;
        this.f15582l = Float.MIN_VALUE;
        this.f15583m = null;
        this.f15584n = null;
        this.f15572a = null;
        this.f15573b = t7;
        this.f15574c = t7;
        this.f15575d = null;
        this.f15576e = Float.MIN_VALUE;
        this.f15577f = Float.valueOf(Float.MAX_VALUE);
    }
}
