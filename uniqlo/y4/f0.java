package y4;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ViewUtils.java */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f36566a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f36567b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f36568c;

    /* compiled from: ViewUtils.java */
    /* loaded from: classes.dex */
    public class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(f0.f36566a.c(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            f0.b(view, f10.floatValue());
        }
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes.dex */
    public class b extends Property<View, Rect> {
        public b() {
            super(Rect.class, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            return e0.f.a(view);
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.f.c(view, rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f36566a = new k0();
        } else {
            f36566a = new j0();
        }
        f36567b = new a();
        f36568c = new b();
    }

    public static void a(@NonNull View view, int i10, int i11, int i12, int i13) {
        f36566a.h(view, i10, i11, i12, i13);
    }

    public static void b(@NonNull View view, float f10) {
        f36566a.d(view, f10);
    }

    public static void c(@NonNull View view, int i10) {
        f36566a.b(view, i10);
    }
}
