package zh;

import java.util.ArrayList;
import java.util.List;

/* compiled from: DecoderResult.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f38391a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38392b;

    /* renamed from: c, reason: collision with root package name */
    public final List<byte[]> f38393c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38394d;

    /* renamed from: e, reason: collision with root package name */
    public Object f38395e;

    /* renamed from: f, reason: collision with root package name */
    public final int f38396f;

    /* renamed from: g, reason: collision with root package name */
    public final int f38397g;

    public e(byte[] bArr, String str, ArrayList arrayList, String str2) {
        this(bArr, str, arrayList, str2, -1, -1);
    }

    public e(byte[] bArr, String str, ArrayList arrayList, String str2, int i10, int i11) {
        this.f38391a = bArr;
        if (bArr != null) {
            int length = bArr.length;
        }
        this.f38392b = str;
        this.f38393c = arrayList;
        this.f38394d = str2;
        this.f38396f = i11;
        this.f38397g = i10;
    }
}
