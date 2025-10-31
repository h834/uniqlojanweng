package e4;

import androidx.media3.common.ParserException;
import b3.o;
import d2.k;
import d2.q;

/* compiled from: WavHeaderReader.java */
/* loaded from: classes.dex */
public final class c {

    /* compiled from: WavHeaderReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12475a;

        /* renamed from: b, reason: collision with root package name */
        public final long f12476b;

        public a(int i10, long j10) {
            this.f12475a = i10;
            this.f12476b = j10;
        }

        public static a a(o oVar, q qVar) {
            oVar.l(qVar.f11343a, 0, 8);
            qVar.G(0);
            return new a(qVar.f(), qVar.l());
        }
    }

    public static boolean a(o oVar) {
        q qVar = new q(8);
        int i10 = a.a(oVar, qVar).f12475a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        oVar.l(qVar.f11343a, 0, 4);
        qVar.G(0);
        int f10 = qVar.f();
        if (f10 != 1463899717) {
            k.c("WavHeaderReader", "Unsupported form type: " + f10);
            return false;
        }
        return true;
    }

    public static a b(int i10, o oVar, q qVar) {
        a a10 = a.a(oVar, qVar);
        while (a10.f12475a != i10) {
            StringBuilder sb2 = new StringBuilder("Ignoring unknown WAV chunk: ");
            int i11 = a10.f12475a;
            sb2.append(i11);
            k.f("WavHeaderReader", sb2.toString());
            long j10 = a10.f12476b + 8;
            if (j10 <= 2147483647L) {
                oVar.j((int) j10);
                a10 = a.a(oVar, qVar);
            } else {
                throw ParserException.c("Chunk is too large (~2GB+) to skip; id: " + i11);
            }
        }
        return a10;
    }
}
