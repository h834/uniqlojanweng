package b6;

import android.graphics.Paint;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeStroke.java */
/* loaded from: classes.dex */
public final class p implements b6.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6646a;

    /* renamed from: b, reason: collision with root package name */
    public final a6.b f6647b;

    /* renamed from: c, reason: collision with root package name */
    public final List<a6.b> f6648c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.a f6649d;

    /* renamed from: e, reason: collision with root package name */
    public final a6.d f6650e;

    /* renamed from: f, reason: collision with root package name */
    public final a6.b f6651f;

    /* renamed from: g, reason: collision with root package name */
    public final b f6652g;
    public final c h;

    /* renamed from: i, reason: collision with root package name */
    public final float f6653i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f6654j;

    /* compiled from: ShapeStroke.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6655a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f6656b;

        static {
            int[] iArr = new int[c.values().length];
            f6656b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6656b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6656b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f6655a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6655a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6655a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: ShapeStroke.java */
    /* loaded from: classes.dex */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i10 = a.f6655a[ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* compiled from: ShapeStroke.java */
    /* loaded from: classes.dex */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i10 = a.f6656b[ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return Paint.Join.ROUND;
                }
                return Paint.Join.MITER;
            }
            return Paint.Join.BEVEL;
        }
    }

    public p(String str, a6.b bVar, ArrayList arrayList, a6.a aVar, a6.d dVar, a6.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f6646a = str;
        this.f6647b = bVar;
        this.f6648c = arrayList;
        this.f6649d = aVar;
        this.f6650e = dVar;
        this.f6651f = bVar2;
        this.f6652g = bVar3;
        this.h = cVar;
        this.f6653i = f10;
        this.f6654j = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.q(iVar, bVar, this);
    }
}
