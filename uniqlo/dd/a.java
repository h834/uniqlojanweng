package dd;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;

/* compiled from: ShadowRenderer.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f11929i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f11930j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f11931k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f11932l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Paint f11933a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Paint f11934b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Paint f11935c;

    /* renamed from: d, reason: collision with root package name */
    public int f11936d;

    /* renamed from: e, reason: collision with root package name */
    public int f11937e;

    /* renamed from: f, reason: collision with root package name */
    public int f11938f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f11939g = new Path();
    public final Paint h;

    public a() {
        Paint paint = new Paint();
        this.h = paint;
        this.f11933a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f11934b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f11935c = new Paint(paint2);
    }

    public final void a(int i10) {
        this.f11936d = m0.a.c(i10, 68);
        this.f11937e = m0.a.c(i10, 20);
        this.f11938f = m0.a.c(i10, 0);
        this.f11933a.setColor(this.f11936d);
    }
}
