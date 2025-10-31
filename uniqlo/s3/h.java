package s3;

import d2.q;
import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: PsshAtomUtil.java */
/* loaded from: classes.dex */
public final class h {

    /* compiled from: PsshAtomUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final UUID f30386a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30387b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f30388c;

        public a(UUID uuid, int i10, byte[] bArr) {
            this.f30386a = uuid;
            this.f30387b = i10;
            this.f30388c = bArr;
        }
    }

    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int i10;
        int i11;
        if (bArr != null) {
            i10 = bArr.length;
        } else {
            i10 = 0;
        }
        int i12 = i10 + 32;
        if (uuidArr != null) {
            i12 += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i12);
        allocate.putInt(i12);
        allocate.putInt(1886614376);
        if (uuidArr != null) {
            i11 = 16777216;
        } else {
            i11 = 0;
        }
        allocate.putInt(i11);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static a b(byte[] bArr) {
        q qVar = new q(bArr);
        if (qVar.f11345c < 32) {
            return null;
        }
        qVar.G(0);
        if (qVar.f() != (qVar.f11345c - qVar.f11344b) + 4 || qVar.f() != 1886614376) {
            return null;
        }
        int f10 = (qVar.f() >> 24) & 255;
        if (f10 > 1) {
            androidx.activity.b.n("Unsupported pssh version: ", f10, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(qVar.o(), qVar.o());
        if (f10 == 1) {
            qVar.H(qVar.y() * 16);
        }
        int y10 = qVar.y();
        if (y10 != qVar.f11345c - qVar.f11344b) {
            return null;
        }
        byte[] bArr2 = new byte[y10];
        qVar.d(bArr2, 0, y10);
        return new a(uuid, f10, bArr2);
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        a b9 = b(bArr);
        if (b9 == null) {
            return null;
        }
        UUID uuid2 = b9.f30386a;
        if (!uuid.equals(uuid2)) {
            d2.k.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
            return null;
        }
        return b9.f30388c;
    }
}
