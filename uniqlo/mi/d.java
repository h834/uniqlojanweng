package mi;

/* compiled from: Codeword.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f23212a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23214c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23215d;

    /* renamed from: e, reason: collision with root package name */
    public int f23216e = -1;

    public d(int i10, int i11, int i12, int i13) {
        this.f23212a = i10;
        this.f23213b = i11;
        this.f23214c = i12;
        this.f23215d = i13;
    }

    public final boolean a() {
        int i10 = this.f23216e;
        if (i10 != -1) {
            if (this.f23214c == (i10 % 3) * 3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f23216e + "|" + this.f23215d;
    }
}
