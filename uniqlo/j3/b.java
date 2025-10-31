package j3;

import androidx.fragment.app.x;
import androidx.media3.common.m;
import d2.q;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: EventMessageDecoder.java */
/* loaded from: classes.dex */
public final class b extends x {
    public static a g(q qVar) {
        String p10 = qVar.p();
        p10.getClass();
        String p11 = qVar.p();
        p11.getClass();
        return new a(p10, p11, qVar.o(), qVar.o(), Arrays.copyOfRange(qVar.f11343a, qVar.f11344b, qVar.f11345c));
    }

    @Override // androidx.fragment.app.x
    public final m c(h3.b bVar, ByteBuffer byteBuffer) {
        return new m(g(new q(byteBuffer.array(), byteBuffer.limit())));
    }
}
