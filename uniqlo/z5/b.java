package z5;

/* compiled from: DocumentData.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f38048a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38049b;

    /* renamed from: c, reason: collision with root package name */
    public final float f38050c;

    /* renamed from: d, reason: collision with root package name */
    public final a f38051d;

    /* renamed from: e, reason: collision with root package name */
    public final int f38052e;

    /* renamed from: f, reason: collision with root package name */
    public final float f38053f;

    /* renamed from: g, reason: collision with root package name */
    public final float f38054g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f38055i;

    /* renamed from: j, reason: collision with root package name */
    public final float f38056j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f38057k;

    /* compiled from: DocumentData.java */
    /* loaded from: classes.dex */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10) {
        this.f38048a = str;
        this.f38049b = str2;
        this.f38050c = f10;
        this.f38051d = aVar;
        this.f38052e = i10;
        this.f38053f = f11;
        this.f38054g = f12;
        this.h = i11;
        this.f38055i = i12;
        this.f38056j = f13;
        this.f38057k = z10;
    }

    public final int hashCode() {
        int ordinal = ((this.f38051d.ordinal() + (((int) (a0.a.d(this.f38049b, this.f38048a.hashCode() * 31, 31) + this.f38050c)) * 31)) * 31) + this.f38052e;
        long floatToRawIntBits = Float.floatToRawIntBits(this.f38053f);
        return (((ordinal * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.h;
    }
}
