package z0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.NonNull;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: AutoScrollHelper.java */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: y, reason: collision with root package name */
    public static final int f37816y = ViewConfiguration.getTapTimeout();

    /* renamed from: a, reason: collision with root package name */
    public final C0540a f37817a;

    /* renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f37818b;

    /* renamed from: c, reason: collision with root package name */
    public final View f37819c;

    /* renamed from: d, reason: collision with root package name */
    public b f37820d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f37821e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f37822f;

    /* renamed from: i, reason: collision with root package name */
    public int f37823i;

    /* renamed from: p, reason: collision with root package name */
    public int f37824p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f37825q;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f37826r;

    /* renamed from: s, reason: collision with root package name */
    public final float[] f37827s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f37828t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f37829v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f37830w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f37831x;

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: z0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0540a {

        /* renamed from: a, reason: collision with root package name */
        public int f37832a;

        /* renamed from: b, reason: collision with root package name */
        public int f37833b;

        /* renamed from: c, reason: collision with root package name */
        public float f37834c;

        /* renamed from: d, reason: collision with root package name */
        public float f37835d;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public int f37839i;

        /* renamed from: e, reason: collision with root package name */
        public long f37836e = Long.MIN_VALUE;

        /* renamed from: g, reason: collision with root package name */
        public long f37838g = -1;

        /* renamed from: f, reason: collision with root package name */
        public long f37837f = 0;

        public final float a(long j10) {
            long j11 = this.f37836e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f37838g;
            if (j12 >= 0 && j10 >= j12) {
                float f10 = this.h;
                return (a.b(((float) (j10 - j12)) / this.f37839i, 0.0f, 1.0f) * f10) + (1.0f - f10);
            }
            return a.b(((float) (j10 - j11)) / this.f37832a, 0.0f, 1.0f) * 0.5f;
        }
    }

    /* compiled from: AutoScrollHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            a aVar = a.this;
            if (!aVar.f37830w) {
                return;
            }
            boolean z11 = aVar.u;
            C0540a c0540a = aVar.f37817a;
            if (z11) {
                aVar.u = false;
                c0540a.getClass();
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                c0540a.f37836e = currentAnimationTimeMillis;
                c0540a.f37838g = -1L;
                c0540a.f37837f = currentAnimationTimeMillis;
                c0540a.h = 0.5f;
            }
            if (c0540a.f37838g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0540a.f37838g + c0540a.f37839i) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && aVar.e()) {
                boolean z12 = aVar.f37829v;
                View view = aVar.f37819c;
                if (z12) {
                    aVar.f37829v = false;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                }
                if (c0540a.f37837f != 0) {
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a10 = c0540a.a(currentAnimationTimeMillis2);
                    long j10 = currentAnimationTimeMillis2 - c0540a.f37837f;
                    c0540a.f37837f = currentAnimationTimeMillis2;
                    g.b(((f) aVar).f37841z, (int) (((float) j10) * ((a10 * 4.0f) + ((-4.0f) * a10 * a10)) * c0540a.f37835d));
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.m(view, this);
                    return;
                }
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            aVar.f37830w = false;
        }
    }

    public a(@NonNull View view) {
        C0540a c0540a = new C0540a();
        this.f37817a = c0540a;
        this.f37818b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f37821e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f37822f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f37825q = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f37826r = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f37827s = fArr5;
        this.f37819c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f37823i = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f37824p = f37816y;
        c0540a.f37832a = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        c0540a.f37833b = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        if (f10 < f11) {
            return f11;
        }
        return f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f10, float f11, float f12, int i10) {
        float f13;
        float interpolation;
        float b9 = b(this.f37821e[i10] * f11, 0.0f, this.f37822f[i10]);
        float c10 = c(f11 - f10, b9) - c(f10, b9);
        AccelerateInterpolator accelerateInterpolator = this.f37818b;
        if (c10 < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c10);
        } else if (c10 > 0.0f) {
            interpolation = accelerateInterpolator.getInterpolation(c10);
        } else {
            f13 = 0.0f;
            if (f13 != 0.0f) {
                return 0.0f;
            }
            float f14 = this.f37825q[i10];
            float f15 = this.f37826r[i10];
            float f16 = this.f37827s[i10];
            float f17 = f14 * f12;
            if (f13 > 0.0f) {
                return b(f13 * f17, f15, f16);
            }
            return -b((-f13) * f17, f15, f16);
        }
        f13 = b(interpolation, -1.0f, 1.0f);
        if (f13 != 0.0f) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f37823i;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        } else if (f10 < f11) {
            if (f10 >= 0.0f) {
                return 1.0f - (f10 / f11);
            }
            if (this.f37830w && i10 == 1) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i10 = 0;
        if (this.u) {
            this.f37830w = false;
            return;
        }
        C0540a c0540a = this.f37817a;
        c0540a.getClass();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (currentAnimationTimeMillis - c0540a.f37836e);
        int i12 = c0540a.f37833b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        c0540a.f37839i = i10;
        c0540a.h = c0540a.a(currentAnimationTimeMillis);
        c0540a.f37838g = currentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        boolean z10;
        C0540a c0540a = this.f37817a;
        float f10 = c0540a.f37835d;
        int abs = (int) (f10 / Math.abs(f10));
        float f11 = c0540a.f37834c;
        if (abs == 0) {
            return false;
        }
        ListView listView = ((f) this).f37841z;
        int count = listView.getCount();
        if (count != 0) {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i10 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                z10 = true;
                if (z10) {
                    return false;
                }
                return true;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        if (!this.f37831x) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            d();
            return false;
        }
        this.f37829v = true;
        this.f37828t = false;
        float x10 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f37819c;
        float a10 = a(x10, width, view2.getWidth(), 0);
        float a11 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        C0540a c0540a = this.f37817a;
        c0540a.f37834c = a10;
        c0540a.f37835d = a11;
        if (!this.f37830w && e()) {
            if (this.f37820d == null) {
                this.f37820d = new b();
            }
            this.f37830w = true;
            this.u = true;
            if (!this.f37828t && (i10 = this.f37824p) > 0) {
                b bVar = this.f37820d;
                long j10 = i10;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.n(view2, bVar, j10);
            } else {
                this.f37820d.run();
            }
            this.f37828t = true;
        }
        return false;
    }
}
