package l6;

import androidx.annotation.NonNull;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final OutputStream f22199a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f22200b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.b f22201c;

    /* renamed from: d, reason: collision with root package name */
    public int f22202d;

    public c(@NonNull FileOutputStream fileOutputStream, @NonNull o6.b bVar) {
        this.f22199a = fileOutputStream;
        this.f22201c = bVar;
        this.f22200b = (byte[]) bVar.c(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        OutputStream outputStream = this.f22199a;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.f22200b;
            if (bArr != null) {
                this.f22201c.put(bArr);
                this.f22200b = null;
            }
        } catch (Throwable th2) {
            outputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i10 = this.f22202d;
        OutputStream outputStream = this.f22199a;
        if (i10 > 0) {
            outputStream.write(this.f22200b, 0, i10);
            this.f22202d = 0;
        }
        outputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        byte[] bArr = this.f22200b;
        int i11 = this.f22202d;
        int i12 = i11 + 1;
        this.f22202d = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f22199a.write(bArr, 0, i12);
        this.f22202d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i10, int i11) {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f22202d;
            OutputStream outputStream = this.f22199a;
            if (i15 == 0 && i13 >= this.f22200b.length) {
                outputStream.write(bArr, i14, i13);
                return;
            }
            int min = Math.min(i13, this.f22200b.length - i15);
            System.arraycopy(bArr, i14, this.f22200b, this.f22202d, min);
            int i16 = this.f22202d + min;
            this.f22202d = i16;
            i12 += min;
            byte[] bArr2 = this.f22200b;
            if (i16 == bArr2.length && i16 > 0) {
                outputStream.write(bArr2, 0, i16);
                this.f22202d = 0;
            }
        } while (i12 < i11);
    }
}
