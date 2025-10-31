package u2;

import androidx.media3.exoplayer.source.p;
import b3.f0;
import u2.f;

/* compiled from: BaseMediaChunkOutput.java */
/* loaded from: classes.dex */
public final class c implements f.a {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f31973a;

    /* renamed from: b, reason: collision with root package name */
    public final p[] f31974b;

    public c(int[] iArr, p[] pVarArr) {
        this.f31973a = iArr;
        this.f31974b = pVarArr;
    }

    public final f0 a(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = this.f31973a;
            if (i11 < iArr.length) {
                if (i10 == iArr[i11]) {
                    return this.f31974b[i11];
                }
                i11++;
            } else {
                d2.k.c("BaseMediaChunkOutput", "Unmatched track of type: " + i10);
                return new b3.m();
            }
        }
    }
}
