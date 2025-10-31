package a2;

/* compiled from: MediaPeriodId.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f156a;

    /* renamed from: b, reason: collision with root package name */
    public final int f157b;

    /* renamed from: c, reason: collision with root package name */
    public final int f158c;

    /* renamed from: d, reason: collision with root package name */
    public final long f159d;

    /* renamed from: e, reason: collision with root package name */
    public final int f160e;

    public m(long j10, Object obj) {
        this(obj, -1, -1, j10, -1);
    }

    public final boolean a() {
        if (this.f157b != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f156a.equals(mVar.f156a) && this.f157b == mVar.f157b && this.f158c == mVar.f158c && this.f159d == mVar.f159d && this.f160e == mVar.f160e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f156a.hashCode() + 527) * 31) + this.f157b) * 31) + this.f158c) * 31) + ((int) this.f159d)) * 31) + this.f160e;
    }

    public m(m mVar) {
        this.f156a = mVar.f156a;
        this.f157b = mVar.f157b;
        this.f158c = mVar.f158c;
        this.f159d = mVar.f159d;
        this.f160e = mVar.f160e;
    }

    public m(Object obj, int i10, int i11, long j10, int i12) {
        this.f156a = obj;
        this.f157b = i10;
        this.f158c = i11;
        this.f159d = j10;
        this.f160e = i12;
    }
}
