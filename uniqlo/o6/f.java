package o6;

/* compiled from: ByteArrayAdapter.java */
/* loaded from: classes.dex */
public final class f implements a<byte[]> {
    @Override // o6.a
    public final String a() {
        return "ByteArrayPool";
    }

    @Override // o6.a
    public final int b() {
        return 1;
    }

    @Override // o6.a
    public final int c(byte[] bArr) {
        return bArr.length;
    }

    @Override // o6.a
    public final byte[] newArray(int i10) {
        return new byte[i10];
    }
}
