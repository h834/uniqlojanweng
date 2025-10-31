package o1;

import java.nio.ByteBuffer;

/* compiled from: Table.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f25535a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f25536b;

    /* renamed from: c, reason: collision with root package name */
    public int f25537c;

    /* renamed from: d, reason: collision with root package name */
    public int f25538d;

    public c() {
        if (d.f25539b == null) {
            d.f25539b = new d();
        }
    }

    public final int a(int i10) {
        if (i10 < this.f25538d) {
            return this.f25536b.getShort(this.f25537c + i10);
        }
        return 0;
    }

    public final void b(int i10, ByteBuffer byteBuffer) {
        this.f25536b = byteBuffer;
        if (byteBuffer != null) {
            this.f25535a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f25537c = i11;
            this.f25538d = this.f25536b.getShort(i11);
            return;
        }
        this.f25535a = 0;
        this.f25537c = 0;
        this.f25538d = 0;
    }
}
