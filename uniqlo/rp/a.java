package rp;

import aj.t;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.m;
import com.google.protobuf.n0;
import com.google.protobuf.v0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;
import mp.c0;
import mp.r;

/* compiled from: ProtoInputStream.java */
/* loaded from: classes2.dex */
public final class a extends InputStream implements r, c0 {

    /* renamed from: a, reason: collision with root package name */
    public n0 f30027a;

    /* renamed from: b, reason: collision with root package name */
    public final v0<?> f30028b;

    /* renamed from: c, reason: collision with root package name */
    public ByteArrayInputStream f30029c;

    public a(n0 n0Var, v0<?> v0Var) {
        this.f30027a = n0Var;
        this.f30028b = v0Var;
    }

    @Override // mp.r
    public final int a(OutputStream outputStream) {
        n0 n0Var = this.f30027a;
        if (n0Var != null) {
            int f10 = n0Var.f();
            this.f30027a.writeTo(outputStream);
            this.f30027a = null;
            return f10;
        }
        ByteArrayInputStream byteArrayInputStream = this.f30029c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        m mVar = b.f30030a;
        t.t(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j10 = 0;
        while (true) {
            int read = byteArrayInputStream.read(bArr);
            if (read == -1) {
                int i10 = (int) j10;
                this.f30029c = null;
                return i10;
            }
            outputStream.write(bArr, 0, read);
            j10 += read;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        n0 n0Var = this.f30027a;
        if (n0Var != null) {
            return n0Var.f();
        }
        ByteArrayInputStream byteArrayInputStream = this.f30029c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f30027a != null) {
            this.f30029c = new ByteArrayInputStream(this.f30027a.p());
            this.f30027a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f30029c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        n0 n0Var = this.f30027a;
        if (n0Var != null) {
            int f10 = n0Var.f();
            if (f10 == 0) {
                this.f30027a = null;
                this.f30029c = null;
                return -1;
            }
            if (i11 >= f10) {
                Logger logger = CodedOutputStream.f10316c;
                CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, i10, f10);
                this.f30027a.j(bVar);
                if (bVar.Y0() == 0) {
                    this.f30027a = null;
                    this.f30029c = null;
                    return f10;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            this.f30029c = new ByteArrayInputStream(this.f30027a.p());
            this.f30027a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f30029c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i10, i11);
        }
        return -1;
    }
}
