package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: FastScroller.java */
/* loaded from: classes.dex */
public final class o extends RecyclerView.m implements RecyclerView.r {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final a B;

    /* renamed from: a, reason: collision with root package name */
    public final int f5768a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5769b;

    /* renamed from: c, reason: collision with root package name */
    public final StateListDrawable f5770c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f5771d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5772e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5773f;

    /* renamed from: g, reason: collision with root package name */
    public final StateListDrawable f5774g;
    public final Drawable h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5775i;

    /* renamed from: j, reason: collision with root package name */
    public final int f5776j;

    /* renamed from: k, reason: collision with root package name */
    public int f5777k;

    /* renamed from: l, reason: collision with root package name */
    public int f5778l;

    /* renamed from: m, reason: collision with root package name */
    public float f5779m;

    /* renamed from: n, reason: collision with root package name */
    public int f5780n;

    /* renamed from: o, reason: collision with root package name */
    public int f5781o;

    /* renamed from: p, reason: collision with root package name */
    public float f5782p;

    /* renamed from: s, reason: collision with root package name */
    public RecyclerView f5785s;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f5791z;

    /* renamed from: q, reason: collision with root package name */
    public int f5783q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f5784r = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5786t = false;
    public boolean u = false;

    /* renamed from: v, reason: collision with root package name */
    public int f5787v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f5788w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f5789x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    public final int[] f5790y = new int[2];

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar = o.this;
            int i10 = oVar.A;
            ValueAnimator valueAnimator = oVar.f5791z;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
            } else {
                valueAnimator.cancel();
            }
            oVar.A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
            valueAnimator.start();
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void b(RecyclerView recyclerView, int i10, int i11) {
            boolean z10;
            boolean z11;
            int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            o oVar = o.this;
            int computeVerticalScrollRange = oVar.f5785s.computeVerticalScrollRange();
            int i12 = oVar.f5784r;
            int i13 = computeVerticalScrollRange - i12;
            int i14 = oVar.f5768a;
            if (i13 > 0 && i12 >= i14) {
                z10 = true;
            } else {
                z10 = false;
            }
            oVar.f5786t = z10;
            int computeHorizontalScrollRange = oVar.f5785s.computeHorizontalScrollRange();
            int i15 = oVar.f5783q;
            if (computeHorizontalScrollRange - i15 > 0 && i15 >= i14) {
                z11 = true;
            } else {
                z11 = false;
            }
            oVar.u = z11;
            boolean z12 = oVar.f5786t;
            if (!z12 && !z11) {
                if (oVar.f5787v != 0) {
                    oVar.i(0);
                    return;
                }
                return;
            }
            if (z12) {
                float f10 = i12;
                oVar.f5778l = (int) ((((f10 / 2.0f) + computeVerticalScrollOffset) * f10) / computeVerticalScrollRange);
                oVar.f5777k = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
            }
            if (oVar.u) {
                float f11 = computeHorizontalScrollOffset;
                float f12 = i15;
                oVar.f5781o = (int) ((((f12 / 2.0f) + f11) * f12) / computeHorizontalScrollRange);
                oVar.f5780n = Math.min(i15, (i15 * i15) / computeHorizontalScrollRange);
            }
            int i16 = oVar.f5787v;
            if (i16 == 0 || i16 == 1) {
                oVar.i(1);
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5794a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f5794a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f5794a) {
                this.f5794a = false;
                return;
            }
            o oVar = o.this;
            if (((Float) oVar.f5791z.getAnimatedValue()).floatValue() == 0.0f) {
                oVar.A = 0;
                oVar.i(0);
            } else {
                oVar.A = 2;
                oVar.f5785s.invalidate();
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            o oVar = o.this;
            oVar.f5770c.setAlpha(floatValue);
            oVar.f5771d.setAlpha(floatValue);
            oVar.f5785s.invalidate();
        }
    }

    public o(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5791z = ofFloat;
        this.A = 0;
        a aVar = new a();
        this.B = aVar;
        b bVar = new b();
        this.f5770c = stateListDrawable;
        this.f5771d = drawable;
        this.f5774g = stateListDrawable2;
        this.h = drawable2;
        this.f5772e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f5773f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f5775i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f5776j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f5768a = i11;
        this.f5769b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f5785s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                RecyclerView.n nVar = recyclerView2.u;
                if (nVar != null) {
                    nVar.m("Cannot remove item decoration during a scroll  or layout");
                }
                ArrayList<RecyclerView.m> arrayList = recyclerView2.f5501x;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
                }
                recyclerView2.R();
                recyclerView2.requestLayout();
                RecyclerView recyclerView3 = this.f5785s;
                recyclerView3.f5503y.remove(this);
                if (recyclerView3.f5505z == this) {
                    recyclerView3.f5505z = null;
                }
                ArrayList arrayList2 = this.f5785s.f5491r0;
                if (arrayList2 != null) {
                    arrayList2.remove(bVar);
                }
                this.f5785s.removeCallbacks(aVar);
            }
            this.f5785s = recyclerView;
            if (recyclerView != null) {
                recyclerView.h(this);
                this.f5785s.f5503y.add(this);
                this.f5785s.i(bVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bb, code lost:
    
        if (r8 >= 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0112, code lost:
    
        if (r4 >= 0) goto L49;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i10;
        int i11;
        if (this.f5787v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean h = h(motionEvent.getX(), motionEvent.getY());
            boolean g4 = g(motionEvent.getX(), motionEvent.getY());
            if (h || g4) {
                if (g4) {
                    this.f5788w = 1;
                    this.f5782p = (int) motionEvent.getX();
                } else if (h) {
                    this.f5788w = 2;
                    this.f5779m = (int) motionEvent.getY();
                }
                i(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f5787v == 2) {
            this.f5779m = 0.0f;
            this.f5782p = 0.0f;
            i(1);
            this.f5788w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f5787v == 2) {
            j();
            int i12 = this.f5788w;
            int i13 = this.f5769b;
            if (i12 == 1) {
                float x10 = motionEvent.getX();
                int[] iArr = this.f5790y;
                iArr[0] = i13;
                int i14 = this.f5783q - i13;
                iArr[1] = i14;
                float max = Math.max(i13, Math.min(i14, x10));
                if (Math.abs(this.f5781o - max) >= 2.0f) {
                    float f10 = this.f5782p;
                    int computeHorizontalScrollRange = this.f5785s.computeHorizontalScrollRange();
                    int computeHorizontalScrollOffset = this.f5785s.computeHorizontalScrollOffset();
                    int i15 = this.f5783q;
                    int i16 = iArr[1] - iArr[0];
                    if (i16 != 0) {
                        int i17 = computeHorizontalScrollRange - i15;
                        i11 = (int) (((max - f10) / i16) * i17);
                        int i18 = computeHorizontalScrollOffset + i11;
                        if (i18 < i17) {
                        }
                    }
                    i11 = 0;
                    if (i11 != 0) {
                        this.f5785s.scrollBy(i11, 0);
                    }
                    this.f5782p = max;
                }
            }
            if (this.f5788w == 2) {
                float y10 = motionEvent.getY();
                int[] iArr2 = this.f5789x;
                iArr2[0] = i13;
                int i19 = this.f5784r - i13;
                iArr2[1] = i19;
                float max2 = Math.max(i13, Math.min(i19, y10));
                if (Math.abs(this.f5778l - max2) >= 2.0f) {
                    float f11 = this.f5779m;
                    int computeVerticalScrollRange = this.f5785s.computeVerticalScrollRange();
                    int computeVerticalScrollOffset = this.f5785s.computeVerticalScrollOffset();
                    int i20 = this.f5784r;
                    int i21 = iArr2[1] - iArr2[0];
                    if (i21 != 0) {
                        int i22 = computeVerticalScrollRange - i20;
                        i10 = (int) (((max2 - f11) / i21) * i22);
                        int i23 = computeVerticalScrollOffset + i10;
                        if (i23 < i22) {
                        }
                    }
                    i10 = 0;
                    if (i10 != 0) {
                        this.f5785s.scrollBy(0, i10);
                    }
                    this.f5779m = max2;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i10 = this.f5787v;
        if (i10 == 1) {
            boolean h = h(motionEvent.getX(), motionEvent.getY());
            boolean g4 = g(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (h || g4)) {
                if (g4) {
                    this.f5788w = 1;
                    this.f5782p = (int) motionEvent.getX();
                } else if (h) {
                    this.f5788w = 2;
                    this.f5779m = (int) motionEvent.getY();
                }
                i(2);
                return true;
            }
        } else if (i10 == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f5783q == this.f5785s.getWidth() && this.f5784r == this.f5785s.getHeight()) {
            if (this.A != 0) {
                if (this.f5786t) {
                    int i10 = this.f5783q;
                    int i11 = this.f5772e;
                    int i12 = i10 - i11;
                    int i13 = this.f5778l;
                    int i14 = this.f5777k;
                    int i15 = i13 - (i14 / 2);
                    StateListDrawable stateListDrawable = this.f5770c;
                    stateListDrawable.setBounds(0, 0, i11, i14);
                    int i16 = this.f5784r;
                    int i17 = this.f5773f;
                    Drawable drawable = this.f5771d;
                    drawable.setBounds(0, 0, i17, i16);
                    RecyclerView recyclerView2 = this.f5785s;
                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                    boolean z10 = true;
                    if (e0.e.d(recyclerView2) != 1) {
                        z10 = false;
                    }
                    if (z10) {
                        drawable.draw(canvas);
                        canvas.translate(i11, i15);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(-1.0f, 1.0f);
                        canvas.translate(-i11, -i15);
                    } else {
                        canvas.translate(i12, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i15);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i12, -i15);
                    }
                }
                if (this.u) {
                    int i18 = this.f5784r;
                    int i19 = this.f5775i;
                    int i20 = i18 - i19;
                    int i21 = this.f5781o;
                    int i22 = this.f5780n;
                    int i23 = i21 - (i22 / 2);
                    StateListDrawable stateListDrawable2 = this.f5774g;
                    stateListDrawable2.setBounds(0, 0, i22, i19);
                    int i24 = this.f5783q;
                    int i25 = this.f5776j;
                    Drawable drawable2 = this.h;
                    drawable2.setBounds(0, 0, i24, i25);
                    canvas.translate(0.0f, i20);
                    drawable2.draw(canvas);
                    canvas.translate(i23, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i23, -i20);
                    return;
                }
                return;
            }
            return;
        }
        this.f5783q = this.f5785s.getWidth();
        this.f5784r = this.f5785s.getHeight();
        i(0);
    }

    public final boolean g(float f10, float f11) {
        if (f11 >= this.f5784r - this.f5775i) {
            int i10 = this.f5781o;
            int i11 = this.f5780n;
            if (f10 >= i10 - (i11 / 2) && f10 <= (i11 / 2) + i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(float f10, float f11) {
        boolean z10;
        RecyclerView recyclerView = this.f5785s;
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        if (e0.e.d(recyclerView) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = this.f5772e;
        if (z10) {
            if (f10 > i10) {
                return false;
            }
        } else if (f10 < this.f5783q - i10) {
            return false;
        }
        int i11 = this.f5778l;
        int i12 = this.f5777k / 2;
        if (f11 < i11 - i12 || f11 > i12 + i11) {
            return false;
        }
        return true;
    }

    public final void i(int i10) {
        a aVar = this.B;
        StateListDrawable stateListDrawable = this.f5770c;
        if (i10 == 2 && this.f5787v != 2) {
            stateListDrawable.setState(C);
            this.f5785s.removeCallbacks(aVar);
        }
        if (i10 == 0) {
            this.f5785s.invalidate();
        } else {
            j();
        }
        if (this.f5787v == 2 && i10 != 2) {
            stateListDrawable.setState(D);
            this.f5785s.removeCallbacks(aVar);
            this.f5785s.postDelayed(aVar, 1200);
        } else if (i10 == 1) {
            this.f5785s.removeCallbacks(aVar);
            this.f5785s.postDelayed(aVar, 1500);
        }
        this.f5787v = i10;
    }

    public final void j() {
        int i10 = this.A;
        ValueAnimator valueAnimator = this.f5791z;
        if (i10 != 0) {
            if (i10 == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void b() {
    }
}
