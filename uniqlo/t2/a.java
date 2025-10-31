package t2;

import android.net.Uri;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import d2.y;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import yb.c1;
import yb.s5;

/* compiled from: BundledExtractorsAdapter.java */
/* loaded from: classes.dex */
public final class a implements androidx.media3.exoplayer.source.l, c1 {

    /* renamed from: a, reason: collision with root package name */
    public Object f31404a;

    /* renamed from: b, reason: collision with root package name */
    public Object f31405b;

    /* renamed from: c, reason: collision with root package name */
    public Object f31406c;

    public /* synthetic */ a(s5 s5Var, String str, ArrayList arrayList) {
        this.f31404a = str;
        this.f31405b = arrayList;
        this.f31406c = s5Var;
    }

    public final long a() {
        Object obj = this.f31406c;
        if (((b3.o) obj) != null) {
            return ((b3.o) obj).getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0040, code lost:
    
        if (r6.f6500d != r11) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0062, code lost:
    
        if (r6.f6500d != r11) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(androidx.media3.datasource.a aVar, Uri uri, Map map, long j10, long j11, b3.p pVar) {
        b3.i iVar = new b3.i(aVar, j10, j11);
        this.f31406c = iVar;
        if (((b3.n) this.f31405b) != null) {
            return;
        }
        b3.n[] b9 = ((b3.q) this.f31404a).b(uri, map);
        boolean z10 = true;
        if (b9.length == 1) {
            this.f31405b = b9[0];
        } else {
            int length = b9.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                b3.n nVar = b9[i10];
                try {
                } catch (EOFException unused) {
                    if (((b3.n) this.f31405b) == null) {
                    }
                } catch (Throwable th2) {
                    if (((b3.n) this.f31405b) == null && iVar.f6500d != j10) {
                        z10 = false;
                    }
                    ac.g.i(z10);
                    iVar.f6502f = 0;
                    throw th2;
                }
                if (nVar.g(iVar)) {
                    this.f31405b = nVar;
                    iVar.f6502f = 0;
                    break;
                } else {
                    if (((b3.n) this.f31405b) == null) {
                    }
                    boolean z11 = true;
                    ac.g.i(z11);
                    iVar.f6502f = 0;
                    i10++;
                }
            }
            if (((b3.n) this.f31405b) == null) {
                StringBuilder sb2 = new StringBuilder("None of the available extractors (");
                int i11 = y.f11361a;
                StringBuilder sb3 = new StringBuilder();
                for (int i12 = 0; i12 < b9.length; i12++) {
                    sb3.append(b9[i12].getClass().getSimpleName());
                    if (i12 < b9.length - 1) {
                        sb3.append(", ");
                    }
                }
                sb2.append(sb3.toString());
                sb2.append(") could read the stream.");
                String sb4 = sb2.toString();
                uri.getClass();
                throw new UnrecognizedInputFormatException(sb4);
            }
        }
        ((b3.n) this.f31405b).c(pVar);
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f31406c).v(true, i10, th2, bArr, (String) this.f31404a, (List) this.f31405b);
    }
}
