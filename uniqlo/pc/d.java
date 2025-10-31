package pc;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;

/* compiled from: CircularRevealWidget.java */
/* loaded from: classes2.dex */
public interface d {

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes2.dex */
    public static class a implements TypeEvaluator<C0371d> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f27368b = new a();

        /* renamed from: a, reason: collision with root package name */
        public final C0371d f27369a = new C0371d();

        @Override // android.animation.TypeEvaluator
        @NonNull
        public final C0371d evaluate(float f10, @NonNull C0371d c0371d, @NonNull C0371d c0371d2) {
            C0371d c0371d3 = c0371d;
            C0371d c0371d4 = c0371d2;
            float f11 = c0371d3.f27372a;
            float f12 = 1.0f - f10;
            float f13 = (c0371d4.f27372a * f10) + (f11 * f12);
            float f14 = c0371d3.f27373b;
            float f15 = (c0371d4.f27373b * f10) + (f14 * f12);
            float f16 = c0371d3.f27374c;
            float f17 = (f10 * c0371d4.f27374c) + (f12 * f16);
            C0371d c0371d5 = this.f27369a;
            c0371d5.f27372a = f13;
            c0371d5.f27373b = f15;
            c0371d5.f27374c = f17;
            return c0371d5;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes2.dex */
    public static class b extends Property<d, C0371d> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f27370a = new b();

        public b() {
            super(C0371d.class, "circularReveal");
        }

        @Override // android.util.Property
        public final C0371d get(@NonNull d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(@NonNull d dVar, C0371d c0371d) {
            dVar.setRevealInfo(c0371d);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes2.dex */
    public static class c extends Property<d, Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f27371a = new c();

        public c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        @NonNull
        public final Integer get(@NonNull d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(@NonNull d dVar, @NonNull Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: pc.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0371d {

        /* renamed from: a, reason: collision with root package name */
        public float f27372a;

        /* renamed from: b, reason: collision with root package name */
        public float f27373b;

        /* renamed from: c, reason: collision with root package name */
        public float f27374c;

        public C0371d() {
        }

        public C0371d(float f10, float f11, float f12) {
            this.f27372a = f10;
            this.f27373b = f11;
            this.f27374c = f12;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    C0371d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(C0371d c0371d);
}
