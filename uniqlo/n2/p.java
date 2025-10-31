package n2;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.SparseArray;
import com.google.android.gms.internal.location.zzbe;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.zxing.ChecksumException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.ArrayList;
import java.util.List;
import w5.r;

/* compiled from: TimestampAdjusterProvider.java */
/* loaded from: classes.dex */
public final class p implements com.google.android.gms.common.api.internal.p {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23956a;

    public /* synthetic */ p(Object obj) {
        this.f23956a = obj;
    }

    public final void a(Path path) {
        List list = (List) this.f23956a;
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                r rVar = (r) list.get(size);
                PathMeasure pathMeasure = g6.g.f14642a;
                if (rVar != null && !rVar.f34055a) {
                    g6.g.a(path, rVar.f34058d.k() / 100.0f, rVar.f34059e.k() / 100.0f, rVar.f34060f.k() / 360.0f);
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void accept(Object obj, Object obj2) {
        ((zzbe) obj).zzr((vb.l) this.f23956a, new hb.b((TaskCompletionSource) obj2, 1), null);
    }

    public final void b(byte[] bArr, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i11 + i12;
        if (i13 == 0) {
            i14 = 1;
        } else {
            i14 = 2;
        }
        int[] iArr = new int[i15 / i14];
        for (int i16 = 0; i16 < i15; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i14] = bArr[i16 + i10] & 255;
            }
        }
        try {
            ((l2.m) this.f23956a).a(iArr, i12 / i14);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i14];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.a();
        }
    }

    public p(int i10) {
        if (i10 == 1) {
            this.f23956a = new ArrayList();
        } else if (i10 != 4) {
            this.f23956a = new SparseArray();
        } else {
            this.f23956a = new l2.m(bi.a.f6818o);
        }
    }
}
