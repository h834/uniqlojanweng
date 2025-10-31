package yi;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* compiled from: SmartTabIndicationInterpolator.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f37540a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final C0535a f37541b = new C0535a();

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* loaded from: classes2.dex */
    public static class b extends a {

        /* renamed from: c, reason: collision with root package name */
        public final AccelerateInterpolator f37542c = new AccelerateInterpolator(3.0f);

        /* renamed from: d, reason: collision with root package name */
        public final DecelerateInterpolator f37543d = new DecelerateInterpolator(3.0f);

        @Override // yi.a
        public final float a(float f10) {
            return this.f37542c.getInterpolation(f10);
        }

        @Override // yi.a
        public final float b(float f10) {
            return this.f37543d.getInterpolation(f10);
        }

        @Override // yi.a
        public final float c(float f10) {
            return 1.0f / (b(f10) + (1.0f - a(f10)));
        }
    }

    public abstract float a(float f10);

    public abstract float b(float f10);

    public float c(float f10) {
        return 1.0f;
    }

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: yi.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0535a extends a {
        @Override // yi.a
        public final float a(float f10) {
            return f10;
        }

        @Override // yi.a
        public final float b(float f10) {
            return f10;
        }
    }
}
