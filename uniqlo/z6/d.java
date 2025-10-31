package z6;

import androidx.annotation.NonNull;
import h7.a;
import java.nio.ByteBuffer;
import n6.v;

/* compiled from: GifDrawableBytesTranscoder.java */
/* loaded from: classes.dex */
public final class d implements e<y6.c, byte[]> {
    @Override // z6.e
    public final v<byte[]> a(@NonNull v<y6.c> vVar, @NonNull k6.g gVar) {
        a.b bVar;
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = vVar.get().f36672a.f36682a.f36684a.a().asReadOnlyBuffer();
        int i10 = h7.a.f15592a;
        if (!asReadOnlyBuffer.isReadOnly() && asReadOnlyBuffer.hasArray()) {
            bVar = new a.b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        } else {
            bVar = null;
        }
        if (bVar != null && bVar.f15595a == 0) {
            if (bVar.f15596b == bVar.f15597c.length) {
                bArr = asReadOnlyBuffer.array();
                return new v6.b(bArr);
            }
        }
        ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
        byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
        asReadOnlyBuffer2.position(0);
        asReadOnlyBuffer2.get(bArr2);
        bArr = bArr2;
        return new v6.b(bArr);
    }
}
