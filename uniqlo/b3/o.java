package b3;

/* compiled from: ExtractorInput.java */
/* loaded from: classes.dex */
public interface o extends a2.h {
    boolean c(byte[] bArr, int i10, int i11, boolean z10);

    boolean d(byte[] bArr, int i10, int i11, boolean z10);

    long e();

    void f(int i10);

    int g(int i10);

    long getLength();

    long getPosition();

    int h(byte[] bArr, int i10, int i11);

    void i();

    void j(int i10);

    boolean k(int i10, boolean z10);

    void l(byte[] bArr, int i10, int i11);

    @Override // a2.h
    int read(byte[] bArr, int i10, int i11);

    void readFully(byte[] bArr, int i10, int i11);
}
