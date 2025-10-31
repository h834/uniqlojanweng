package i3;

import androidx.fragment.app.x;
import androidx.media3.common.m;
import d2.p;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import wd.d;

/* compiled from: AppInfoTableDecoder.java */
/* loaded from: classes.dex */
public final class b extends x {
    @Override // androidx.fragment.app.x
    public final m c(h3.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 116) {
            return null;
        }
        p pVar = new p(byteBuffer.array(), byteBuffer.limit());
        pVar.m(12);
        int d5 = (pVar.d() + pVar.g(12)) - 4;
        pVar.m(44);
        pVar.n(pVar.g(12));
        pVar.m(16);
        ArrayList arrayList = new ArrayList();
        while (pVar.d() < d5) {
            pVar.m(48);
            int g4 = pVar.g(8);
            pVar.m(4);
            int d10 = pVar.d() + pVar.g(12);
            String str = null;
            String str2 = null;
            while (pVar.d() < d10) {
                int g10 = pVar.g(8);
                int g11 = pVar.g(8);
                int d11 = pVar.d() + g11;
                if (g10 == 2) {
                    int g12 = pVar.g(16);
                    pVar.m(8);
                    if (g12 != 3) {
                    }
                    while (pVar.d() < d11) {
                        int g13 = pVar.g(8);
                        Charset charset = d.f34168a;
                        byte[] bArr = new byte[g13];
                        pVar.i(bArr, g13);
                        str = new String(bArr, charset);
                        int g14 = pVar.g(8);
                        for (int i10 = 0; i10 < g14; i10++) {
                            pVar.n(pVar.g(8));
                        }
                    }
                } else if (g10 == 21) {
                    Charset charset2 = d.f34168a;
                    byte[] bArr2 = new byte[g11];
                    pVar.i(bArr2, g11);
                    str2 = new String(bArr2, charset2);
                }
                pVar.k(d11 * 8);
            }
            pVar.k(d10 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new a(g4, str.concat(str2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new m(arrayList);
    }
}
