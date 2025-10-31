package ed;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;

/* compiled from: ShapeAppearanceModel.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: m, reason: collision with root package name */
    public static final i f12829m = new i(0.5f);

    /* renamed from: a, reason: collision with root package name */
    public final d f12830a;

    /* renamed from: b, reason: collision with root package name */
    public final d f12831b;

    /* renamed from: c, reason: collision with root package name */
    public final d f12832c;

    /* renamed from: d, reason: collision with root package name */
    public final d f12833d;

    /* renamed from: e, reason: collision with root package name */
    public final c f12834e;

    /* renamed from: f, reason: collision with root package name */
    public final c f12835f;

    /* renamed from: g, reason: collision with root package name */
    public final c f12836g;
    public final c h;

    /* renamed from: i, reason: collision with root package name */
    public final f f12837i;

    /* renamed from: j, reason: collision with root package name */
    public final f f12838j;

    /* renamed from: k, reason: collision with root package name */
    public final f f12839k;

    /* renamed from: l, reason: collision with root package name */
    public final f f12840l;

    public k(a aVar) {
        this.f12830a = aVar.f12841a;
        this.f12831b = aVar.f12842b;
        this.f12832c = aVar.f12843c;
        this.f12833d = aVar.f12844d;
        this.f12834e = aVar.f12845e;
        this.f12835f = aVar.f12846f;
        this.f12836g = aVar.f12847g;
        this.h = aVar.h;
        this.f12837i = aVar.f12848i;
        this.f12838j = aVar.f12849j;
        this.f12839k = aVar.f12850k;
        this.f12840l = aVar.f12851l;
    }

    @NonNull
    public static a a(Context context, int i10, int i11, @NonNull c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(ac.g.M);
        try {
            int i12 = obtainStyledAttributes.getInt(0, 0);
            int i13 = obtainStyledAttributes.getInt(3, i12);
            int i14 = obtainStyledAttributes.getInt(4, i12);
            int i15 = obtainStyledAttributes.getInt(2, i12);
            int i16 = obtainStyledAttributes.getInt(1, i12);
            c c10 = c(obtainStyledAttributes, 5, cVar);
            c c11 = c(obtainStyledAttributes, 8, c10);
            c c12 = c(obtainStyledAttributes, 9, c10);
            c c13 = c(obtainStyledAttributes, 7, c10);
            c c14 = c(obtainStyledAttributes, 6, c10);
            a aVar = new a();
            d a10 = h.a(i13);
            aVar.f12841a = a10;
            float b9 = a.b(a10);
            if (b9 != -1.0f) {
                aVar.e(b9);
            }
            aVar.f12845e = c11;
            d a11 = h.a(i14);
            aVar.f12842b = a11;
            float b10 = a.b(a11);
            if (b10 != -1.0f) {
                aVar.f(b10);
            }
            aVar.f12846f = c12;
            d a12 = h.a(i15);
            aVar.f12843c = a12;
            float b11 = a.b(a12);
            if (b11 != -1.0f) {
                aVar.d(b11);
            }
            aVar.f12847g = c13;
            d a13 = h.a(i16);
            aVar.f12844d = a13;
            float b12 = a.b(a13);
            if (b12 != -1.0f) {
                aVar.c(b12);
            }
            aVar.h = c14;
            return aVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static a b(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        ed.a aVar = new ed.a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.G, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    @NonNull
    public static c c(TypedArray typedArray, int i10, @NonNull c cVar) {
        TypedValue peekValue = typedArray.peekValue(i10);
        if (peekValue == null) {
            return cVar;
        }
        int i11 = peekValue.type;
        if (i11 == 5) {
            return new ed.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        if (i11 == 6) {
            return new i(peekValue.getFraction(1.0f, 1.0f));
        }
        return cVar;
    }

    public final boolean d(@NonNull RectF rectF) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f12840l.getClass().equals(f.class) && this.f12838j.getClass().equals(f.class) && this.f12837i.getClass().equals(f.class) && this.f12839k.getClass().equals(f.class)) {
            z10 = true;
        } else {
            z10 = false;
        }
        float a10 = this.f12834e.a(rectF);
        if (this.f12835f.a(rectF) == a10 && this.h.a(rectF) == a10 && this.f12836g.a(rectF) == a10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((this.f12831b instanceof j) && (this.f12830a instanceof j) && (this.f12832c instanceof j) && (this.f12833d instanceof j)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z10 && z11 && z12) {
            return true;
        }
        return false;
    }

    @NonNull
    public final k e(float f10) {
        a aVar = new a(this);
        aVar.e(f10);
        aVar.f(f10);
        aVar.d(f10);
        aVar.c(f10);
        return new k(aVar);
    }

    /* compiled from: ShapeAppearanceModel.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public d f12841a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public d f12842b;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public d f12843c;

        /* renamed from: d, reason: collision with root package name */
        @NonNull
        public d f12844d;

        /* renamed from: e, reason: collision with root package name */
        @NonNull
        public c f12845e;

        /* renamed from: f, reason: collision with root package name */
        @NonNull
        public c f12846f;

        /* renamed from: g, reason: collision with root package name */
        @NonNull
        public c f12847g;

        @NonNull
        public c h;

        /* renamed from: i, reason: collision with root package name */
        @NonNull
        public final f f12848i;

        /* renamed from: j, reason: collision with root package name */
        @NonNull
        public final f f12849j;

        /* renamed from: k, reason: collision with root package name */
        @NonNull
        public final f f12850k;

        /* renamed from: l, reason: collision with root package name */
        @NonNull
        public final f f12851l;

        public a() {
            this.f12841a = new j();
            this.f12842b = new j();
            this.f12843c = new j();
            this.f12844d = new j();
            this.f12845e = new ed.a(0.0f);
            this.f12846f = new ed.a(0.0f);
            this.f12847g = new ed.a(0.0f);
            this.h = new ed.a(0.0f);
            this.f12848i = new f();
            this.f12849j = new f();
            this.f12850k = new f();
            this.f12851l = new f();
        }

        public static float b(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f12828a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f12789a;
            }
            return -1.0f;
        }

        @NonNull
        public final k a() {
            return new k(this);
        }

        @NonNull
        public final void c(float f10) {
            this.h = new ed.a(f10);
        }

        @NonNull
        public final void d(float f10) {
            this.f12847g = new ed.a(f10);
        }

        @NonNull
        public final void e(float f10) {
            this.f12845e = new ed.a(f10);
        }

        @NonNull
        public final void f(float f10) {
            this.f12846f = new ed.a(f10);
        }

        public a(@NonNull k kVar) {
            this.f12841a = new j();
            this.f12842b = new j();
            this.f12843c = new j();
            this.f12844d = new j();
            this.f12845e = new ed.a(0.0f);
            this.f12846f = new ed.a(0.0f);
            this.f12847g = new ed.a(0.0f);
            this.h = new ed.a(0.0f);
            this.f12848i = new f();
            this.f12849j = new f();
            this.f12850k = new f();
            this.f12851l = new f();
            this.f12841a = kVar.f12830a;
            this.f12842b = kVar.f12831b;
            this.f12843c = kVar.f12832c;
            this.f12844d = kVar.f12833d;
            this.f12845e = kVar.f12834e;
            this.f12846f = kVar.f12835f;
            this.f12847g = kVar.f12836g;
            this.h = kVar.h;
            this.f12848i = kVar.f12837i;
            this.f12849j = kVar.f12838j;
            this.f12850k = kVar.f12839k;
            this.f12851l = kVar.f12840l;
        }
    }

    public k() {
        this.f12830a = new j();
        this.f12831b = new j();
        this.f12832c = new j();
        this.f12833d = new j();
        this.f12834e = new ed.a(0.0f);
        this.f12835f = new ed.a(0.0f);
        this.f12836g = new ed.a(0.0f);
        this.h = new ed.a(0.0f);
        this.f12837i = new f();
        this.f12838j = new f();
        this.f12839k = new f();
        this.f12840l = new f();
    }
}
