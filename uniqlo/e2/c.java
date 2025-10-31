package e2;

import java.io.InputStream;

/* compiled from: DataSourceInputStream.java */
/* loaded from: classes.dex */
public final class c extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.datasource.a f12406a;

    /* renamed from: b, reason: collision with root package name */
    public final d f12407b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12409d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12410e = false;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f12408c = new byte[1];

    public c(androidx.media3.datasource.a aVar, d dVar) {
        this.f12406a = aVar;
        this.f12407b = dVar;
    }

    public final void a() {
        if (!this.f12409d) {
            this.f12406a.a(this.f12407b);
            this.f12409d = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f12410e) {
            this.f12406a.close();
            this.f12410e = true;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f12408c;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        ac.g.i(!this.f12410e);
        a();
        int read = this.f12406a.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        return read;
    }
}
