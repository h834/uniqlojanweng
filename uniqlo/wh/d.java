package wh;

/* compiled from: SimpleToken.java */
/* loaded from: classes2.dex */
public final class d extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f34255c;

    /* renamed from: d, reason: collision with root package name */
    public final short f34256d;

    public d(f fVar, int i10, int i11) {
        super(fVar);
        this.f34255c = (short) i10;
        this.f34256d = (short) i11;
    }

    @Override // wh.f
    public final void a(zh.a aVar, byte[] bArr) {
        aVar.c(this.f34255c, this.f34256d);
    }

    public final String toString() {
        short s10 = this.f34256d;
        return "<" + Integer.toBinaryString((1 << s10) | (((1 << s10) - 1) & this.f34255c) | (1 << s10)).substring(1) + '>';
    }
}
